@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryDlclose
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryDlerror
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryDlopen
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryDlsym
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.cinterop.sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(filename.rawAddress.toCPointer<ByteVar>(), flag)?.toLong() ?: 0L)

public actual fun dlerror(): MutPtr =
    MutPtr(sharedlibraryDynamiclibraryDlDynamicLibraryDlerror()?.toLong() ?: 0L)

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(handle.rawAddress.toCPointer<ByteVar>(), symbol.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun dlclose(handle: MutPtr): CInt =
    sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(handle.rawAddress.toCPointer<ByteVar>())

public actual fun setLastError(error: ULong) {
    sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error)
}

public actual fun loadLibraryW(name: ConstPtr): MutPtr =
    MutPtr(sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getModuleHandleExW(dwFlags: UInt, name: ConstPtr, handle: MutPtr): Int =
    sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(dwFlags, name.rawAddress.toCPointer<ByteVar>(), handle.rawAddress.toCPointer<ByteVar>())

public actual fun getProcAddress(handle: MutPtr, name: ConstPtr): MutPtr =
    MutPtr(sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(handle.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun freeLibrary(handle: MutPtr) {
    sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(handle.rawAddress.toCPointer<ByteVar>())
}

public actual fun setErrorMode(uMode: CUint): CUint =
    sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode)
