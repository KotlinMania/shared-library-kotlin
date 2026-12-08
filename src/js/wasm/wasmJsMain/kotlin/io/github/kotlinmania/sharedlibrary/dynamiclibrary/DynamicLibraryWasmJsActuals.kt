@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_sharedlibrary !== 'undefined') return globalThis.__km_napi_sharedlibrary !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_sharedlibrary = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_sharedlibrary = null; return false; } try { globalThis.__km_napi_sharedlibrary = req('@kotlinmania/sharedlibrary-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['sharedlibrary_native.node', 'build/node-ffi/sharedlibrary_native.node', 'build/node-ffi/release/sharedlibrary_native.node', 'build/node-ffi/debug/sharedlibrary_native.node', 'src/js/node-sharedlibrary/build/Release/sharedlibrary_native.node', 'src/js/node-sharedlibrary/build/Debug/sharedlibrary_native.node', 'src/js/node-sharedlibrary/dist/build/Release/sharedlibrary_native.node', 'src/js/node-sharedlibrary/dist/build/Debug/sharedlibrary_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_sharedlibrary = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_sharedlibrary = null; return false; }")
private external fun initDynamiclibraryDlDynamicLibraryNapiAddon(): Boolean

private val dynamiclibraryDlDynamicLibraryNapiAvailable: Boolean = initDynamiclibraryDlDynamicLibraryNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(p0, p1)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlopen(p0: String, p1: Int): String

@JsFun("() => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryDlerror()")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlerror(): String

@JsFun("(p0, p1) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(p0, p1)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlsym(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(p0)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlclose(p0: String): Int

@JsFun("(p0) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(p0)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(p0: String)

@JsFun("(p0) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(p0)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(p0: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(p0, p1, p2)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(p0: Int, p1: String, p2: String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(p0, p1)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(p0)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(p0: String)

@JsFun("(p0) => globalThis.__km_napi_sharedlibrary.sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(p0)")
private external fun wasmSharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(p0: Int): Int

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) MutPtr(wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlopen(filename.rawAddress.toString(), flag).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun dlerror(): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) MutPtr(wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlerror().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) MutPtr(wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlsym(handle.rawAddress.toString(), symbol.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun dlclose(handle: MutPtr): CInt =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) wasmSharedlibraryDynamiclibraryDlDynamicLibraryDlclose(handle.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun setLastError(error: ULong) {
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) {
        wasmSharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun loadLibraryW(name: ConstPtr): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) MutPtr(wasmSharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(name.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun getModuleHandleExW(dwFlags: UInt, name: ConstPtr, handle: MutPtr): Int =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) wasmSharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(dwFlags.toInt(), name.rawAddress.toString(), handle.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun getProcAddress(handle: MutPtr, name: ConstPtr): MutPtr =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) MutPtr(wasmSharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(handle.rawAddress.toString(), name.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun freeLibrary(handle: MutPtr) {
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) {
        wasmSharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(handle.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun setErrorMode(uMode: CUint): CUint =
    if (dynamiclibraryDlDynamicLibraryNapiAvailable) wasmSharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode.toInt()).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")
