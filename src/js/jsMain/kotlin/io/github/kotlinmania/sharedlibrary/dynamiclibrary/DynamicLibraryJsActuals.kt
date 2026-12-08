@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val dynamiclibraryDlDynamicLibraryNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_sharedlibrary !== 'undefined') return globalThis.__km_napi_sharedlibrary; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/sharedlibrary-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_sharedlibrary = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['sharedlibrary_native.node', 'build/node-ffi/sharedlibrary_native.node', 'build/node-ffi/release/sharedlibrary_native.node', 'build/node-ffi/debug/sharedlibrary_native.node', 'src/js/node-sharedlibrary/build/Release/sharedlibrary_native.node', 'src/js/node-sharedlibrary/build/Debug/sharedlibrary_native.node', 'src/js/node-sharedlibrary/dist/build/Release/sharedlibrary_native.node', 'src/js/node-sharedlibrary/dist/build/Debug/sharedlibrary_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_sharedlibrary = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_sharedlibrary = null; return null; })()")

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) MutPtr((dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(filename.rawAddress.toString(), flag) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun dlerror(): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) MutPtr((dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryDlerror() as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) MutPtr((dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(handle.rawAddress.toString(), symbol.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun dlclose(handle: MutPtr): CInt =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) (dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(handle.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun setLastError(error: ULong) {
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) {
        dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun loadLibraryW(name: ConstPtr): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) MutPtr((dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(name.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun getModuleHandleExW(dwFlags: UInt, name: ConstPtr, handle: MutPtr): Int =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) (dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(dwFlags.toInt(), name.rawAddress.toString(), handle.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun getProcAddress(handle: MutPtr, name: ConstPtr): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) MutPtr((dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(handle.rawAddress.toString(), name.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun freeLibrary(handle: MutPtr) {
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) {
        dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(handle.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun setErrorMode(uMode: CUint): CUint =
    if (dynamiclibraryDlDynamicLibraryNapiAddon != null) (dynamiclibraryDlDynamicLibraryNapiAddon.sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode.toInt()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")
