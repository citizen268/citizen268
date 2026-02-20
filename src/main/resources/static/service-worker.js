const CACHE_NAME = 'precache-v1';

const PRECACHE_URLS = [
    '/',
    '/index.html',
    '/offline.html',
    '/styles/style.css',
    '/styles/second-page.css',
    '/styles/my-audio.css',
    '/scripts/second-page.js',
    '/scripts/my-audio.js',

    '/img/mus-note.jpg'
];

self.addEventListener('install', event => {
    event.waitUntil((async () => {
        const cache = await caches.open(CACHE_NAME);

        function OFFLINE_HTML() {

        }

        for (const url of PRECACHE_URLS) {
            try {
                const res = await fetch(url, { credentials: 'include', cache: 'no-store' });
                if (res && res.ok) { await cache.put(url, res.clone()); continue; }
                if (url === '/offline.html') await cache.put('/offline.html', new Response(OFFLINE_HTML, { headers: {'Content-Type':'text/html'} }));
            } catch (e) {
                if (url === '/offline.html') await cache.put('/offline.html', new Response(OFFLINE_HTML, { headers: {'Content-Type':'text/html'} }));
            }
        }
        await self.skipWaiting();
    })());
});

self.addEventListener('activate', event => {
    event.waitUntil((async () => {
        // опционально: удалить старые кеши
        const keys = await caches.keys();
        await Promise.all(keys.map(k => k !== CACHE_NAME ? caches.delete(k) : Promise.resolve()));
        await self.clients.claim();
    })());
});

self.addEventListener('fetch', event => {
    const req = event.request;

    // Network-first для навигаций (страниц). При ошибке — отдаём offline.html из кеша.
    if (req.mode === 'navigate') {
        event.respondWith((async () => {
            try {
                const netRes = await fetch(req);
                if (netRes && netRes.ok) {
                    const cache = await caches.open(CACHE_NAME);
                    cache.put(req.url, netRes.clone()).catch(()=>{});
                }
                return netRes;
            } catch (err) {
                const cached = await caches.match('/offline.html');
                return cached || new Response('Offline', { status: 503, headers: {'Content-Type':'text/plain'} });
            }
        })());
        return;
    }

    // Для остальных запросов — сначала кеш, затем сеть
    event.respondWith(
        caches.match(req).then(cached => cached || fetch(req).catch(()=> new Response(null, { status: 503 })))
    );
});