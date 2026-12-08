@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object DynamiclibraryDlDynamicLibraryJniBridge {
    init {
        System.loadLibrary("sharedlibrary_jni")
    }

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(filename: Long, flag: Int): Long

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryDlerror(): Long

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(handle: Long, symbol: Long): Long

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(handle: Long): Int

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error: Long)

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(name: Long): Long

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(dwFlags: Int, name: Long, handle: Long): Int

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(handle: Long, name: Long): Long

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(handle: Long)

    @JvmStatic
    external fun sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode: Int): Int
}

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(filename.rawAddress, flag))

public actual fun dlerror(): MutPtr =
    MutPtr(DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryDlerror())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(handle.rawAddress, symbol.rawAddress))

public actual fun dlclose(handle: MutPtr): CInt =
    DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(handle.rawAddress)

public actual fun setLastError(error: ULong) {
    DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(error.toLong())
}

public actual fun loadLibraryW(name: ConstPtr): MutPtr =
    MutPtr(DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(name.rawAddress))

public actual fun getModuleHandleExW(dwFlags: UInt, name: ConstPtr, handle: MutPtr): Int =
    DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(dwFlags.toInt(), name.rawAddress, handle.rawAddress)

public actual fun getProcAddress(handle: MutPtr, name: ConstPtr): MutPtr =
    MutPtr(DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(handle.rawAddress, name.rawAddress))

public actual fun freeLibrary(handle: MutPtr) {
    DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(handle.rawAddress)
}

public actual fun setErrorMode(uMode: CUint): CUint =
    DynamiclibraryDlDynamicLibraryJniBridge.sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uMode.toInt()).toUInt()
