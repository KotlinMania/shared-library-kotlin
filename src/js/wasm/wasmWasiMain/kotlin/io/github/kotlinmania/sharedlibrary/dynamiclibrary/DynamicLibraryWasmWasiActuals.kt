@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module sharedlibrary.
public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryDlopen")

public actual fun dlerror(): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryDlerror")

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryDlsym")

public actual fun dlclose(handle: MutPtr): CInt =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryDlclose")

@kotlin.wasm.WasmImport("sharedlibrary", "sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError")
private external fun wasiSharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error: Long): Unit

public actual fun setLastError(error: ULong): Unit =
    wasiSharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error.toLong())

public actual fun loadLibraryW(name: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW")

public actual fun getModuleHandleExW(dwFlags: UInt, name: ConstPtr, handle: MutPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW")

public actual fun getProcAddress(handle: MutPtr, name: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress")

public actual fun freeLibrary(handle: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary")
}

@kotlin.wasm.WasmImport("sharedlibrary", "sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode")
private external fun wasiSharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode: Int): Int

public actual fun setErrorMode(uMode: CUint): CUint =
    wasiSharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode.toInt()).toUInt()
