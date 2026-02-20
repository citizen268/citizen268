document.addEventListener('DOMContentLoaded', () => {
    const audioElement = document.querySelector('.my-audio');
    const bars = document.querySelectorAll('.bar');

    if (!audioElement || bars.length === 0) {
        console.error('Нужны элементы: .my-audio и .bar');
    }

    const context = new (window.AudioContext || window.webkitAudioContext)();
    let source = null;
    try {
        source = context.createMediaElementSource(audioElement);
    } catch (e) {
        console.warn('createMediaElementSource failed (возможно уже создан):', e);
    }
    const analyser = context.createAnalyser();
    analyser.fftSize = 256;
    if (source) source.connect(analyser);
    analyser.connect(context.destination);

    const bufferLength = analyser.frequencyBinCount;
    const dataArray = new Uint8Array(bufferLength);

    let rafId = null;

    function updateBars() {
        analyser.getByteFrequencyData(dataArray);
        const len = Math.min(bars.length, dataArray.length);
        for (let i = 0; i < len; i++) {
            const barHeight = dataArray[i];
            bars[i].style.height = (barHeight + 50) + 'px'; // исправлено
        }
    }

    function render() {
        updateBars();
        rafId = requestAnimationFrame(render);
    }

    function startRendering() {
        if (rafId === null) render();
    }

    function stopRendering() {
        if (rafId !== null) {
            cancelAnimationFrame(rafId);
            rafId = null;
        }
    }

// При старте трека нужно возобновить AudioContext (требование браузера)
    audioElement.addEventListener('play', () => {
        if (context.state === 'suspended') context.resume().catch(()=>{});
        startRendering();
    });
    audioElement.addEventListener('pause', stopRendering);
    audioElement.addEventListener('ended', stopRendering);
});