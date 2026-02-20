document.addEventListener('DOMContentLoaded', () => {
    const audio = document.querySelector('.my-audio');
    if (!audio) {
        console.error('Элемент .my-audio не найден');
        return;
    }

    // Инициализируем список треков один раз (исправление: items должен быть определён до использования)
    const sourceEls = Array.from(audio.querySelectorAll('source'));
    if (sourceEls.length === 0) return console.error('Нет <source> внутри .my-audio');

    const items = sourceEls.map(s => s.getAttribute('src'));
    let current = 0;

    function setTrack(i, play = true) {
        if (i < 0 || i >= items.length) return;
        current = i;
        audio.src = items[i];
        audio.load();
        if (play) audio.play().catch(err => console.warn('play rejected', err));
        // если у вас есть визуальный плейлист (li), пометьте активный элемент здесь
        // document.querySelectorAll('#playlist li').forEach((li, idx) => li.classList.toggle('active', idx === i));
    }

    audio.addEventListener('error', (e) => {
        console.warn('audio error', e);
        if (current + 1 < items.length) setTrack(current + 1, true);
    });

    audio.addEventListener('ended', () => {
        const next = current + 1;
        if (next < items.length) setTrack(next, true);
        else setTrack(0, false); // либо остановить, либо зациклить
    });

    window.myAudioAPI = {
        play: () => audio.play().catch(err => console.warn('play rejected', err)),
        pause: () => audio.pause(),
        "toggle": () => (audio.paused ? audio.play().catch(() => {}) : audio.pause()),
        "setTime": sec => {
            if (typeof sec === 'number' && !isNaN(sec) && audio.duration) {
                audio.currentTime = Math.min(Math.max(0, sec), audio.duration);
            }
        },
        "setVolume": v => {
            const vol = Math.min(1, Math.max(0, Number(v)));
            audio.volume = vol;
            audio.muted = vol === 0;
        },
        "mute": val => { audio.muted = typeof val === 'boolean' ? val : !audio.muted; }
    };

    setTrack(0, false);
});