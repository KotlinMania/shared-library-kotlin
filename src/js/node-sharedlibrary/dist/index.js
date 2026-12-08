    const candidates = [
        './build/Release/sharedlibrary_native.node',
'./build/Debug/sharedlibrary_native.node',
    ];
    let loaded = null;
    let lastErr = null;
    for (const candidate of candidates) {
        try {
            loaded = require(candidate);
            break;
        } catch (err) {
            lastErr = err;
        }
    }
    if (!loaded) {
        throw new Error('Could not load sharedlibrary_native addon: ' + (lastErr ? lastErr.message : 'not found'));
    }
    module.exports = loaded;
