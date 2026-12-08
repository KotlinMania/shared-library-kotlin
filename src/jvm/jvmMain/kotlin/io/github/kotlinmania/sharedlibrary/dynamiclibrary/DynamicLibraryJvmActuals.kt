@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object DynamiclibraryDlDynamicLibraryJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "sharedlibrary_jni.dll"
                "macos" -> "libsharedlibrary_jni.dylib"
                else -> "libsharedlibrary_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) continue
            val candidate = java.io.File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val resourcePath = "io/github/kotlinmania/sharedlibrary/native/$hostPlatform-$hostArch/$libFileName"
        val stream = DynamiclibraryDlDynamicLibraryJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted = java.nio.file.Files.createTempFile("sharedlibrary_jni-", suffix).toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
        }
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
