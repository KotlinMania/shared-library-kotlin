// port-lint: source dynamic_library.rs
package io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl

import io.github.kotlinmania.rustlang.alloc.ffi.cstr.CString
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr

public fun open(filename: OsStr?): Result<MutPtr, String> =
    checkForErrorsIn({ when (filename) {
        null -> openInternal()
        else -> {
            val filename1 = filename
            openExternal(filename1)
        }
    } })

public val LAZY: CInt = 1

public fun openExternal(filename: OsStr): MutPtr {
    val s = CString.new(filename.asBytes().toMutableList()).unwrap()
    return (dlopen(constPtrFromRustCast(s.asPtr()), LAZY)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
}

public fun openInternal(): MutPtr = (dlopen(MutPtr(0L), LAZY)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

public fun <T> checkForErrorsIn(f: () -> T): Result<T, String> =
    run {
        // dlerror isn't thread safe, so we need to lock around this entire
        // sequence
        val result = f()
        val lastError = (dlerror()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val ret =
            if (((ConstPtr(0L)).rawAddress.toULong() == (lastError).rawAddress.toULong())) {
                Result.Ok<T, String>(result)
            } else {
                val s = CStr.fromPtr(lastError).toBytes()
                Result.Err<T, String>(String.fromUtf8(s).unwrap().toString())
            }
        ret
    }

public fun symbol(handle: MutPtr, symbol: ConstPtr): MutPtr = (dlsym(handle, symbol)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

public fun close(handle: MutPtr) {
    dlclose(MutPtr(handle.rawAddress, handle.rawMeta))
}

public expect fun dlopen(filename: ConstPtr, flag: CInt): MutPtr

public expect fun dlerror(): MutPtr

public expect fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr

public expect fun dlclose(handle: MutPtr): CInt

public expect fun setLastError(error: ULong)

public expect fun loadLibraryW(name: ConstPtr): MutPtr

public expect fun getModuleHandleExW(dwFlags: UInt, name: ConstPtr, handle: MutPtr): Int

public expect fun getProcAddress(handle: MutPtr, name: ConstPtr): MutPtr

public expect fun freeLibrary(handle: MutPtr)

public expect fun setErrorMode(uMode: CUint): CUint
