// port-lint: tests dynamic_library.rs
package io.github.kotlinmania.sharedlibrary.dynamiclibrary

import io.github.kotlinmania.rustlang.core.ffi.primitives.CDouble
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

// Dynamic library facilities.
//
// A simple wrapper over the platform's dynamic library facilities

public fun interface FnCallback {
    public operator fun invoke(arg0: CDouble): CDouble
}

public class DynamicLibraryInlineTests {
    // Note #8818, #10379
    @kotlin.test.Test
    public fun testLoadingCosine() {
        // The math library does not need to be loaded since it is already
        // statically linked in
        val libm1 =
            run {
                val matchVal = DynamicLibrary.open(null)
                when (matchVal) { is Result.Ok<*, *> -> {
                    val libm = matchVal.okValue()
                    libm
                }; is Result.Err<*, *> -> {
                    val error = matchVal.errValue()
                    error("Could not load self as module: $error")
                } }
            }
        val cosine1: FnCallback =
            run {
                val matchVal1 = libm1.symbol("cos")
                when (matchVal1) { is Result.Ok<*, *> -> {
                    val cosine = matchVal1.okValue()
                    transmuteWithLayouts<MutPtr, FnCallback>(cosine, PrimitiveLayouts.mutPtrLayout(64L), UnresolvedTypeLayout<FnCallback>())
                }; is Result.Err<*, *> -> {
                    val error1 = matchVal1.errValue()
                    error("Could not load function cos: $error1")
                } }
            }
        val argument = 0.0
        val expectedResult = 1.0
        val result = cosine1(argument)
        if (result != expectedResult) {
            error("cos($argument) != $expectedResult but equaled $result instead")
        }
    }

    @kotlin.test.Test
    public fun testErrorsDoNotCrash() {
        // Open /dev/null as a library to get an error, and make sure
        // that only causes an error, and not a crash.
        val path = Path.new("/dev/null")
        run {
            val matchVal = DynamicLibrary.open(path)
            when (matchVal) { is Result.Ok<*, *> -> {
                error("Successfully opened the empty library.")
            }; is Result.Err<*, *> -> {} }
        }
    }
}
