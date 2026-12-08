// port-lint: source dynamic_library.rs
package io.github.kotlinmania.sharedlibrary.dynamiclibrary

import io.github.kotlinmania.rustlang.alloc.ffi.cstr.CString
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.transmute
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.checkForErrorsIn
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.close
import io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.symbol

// Dynamic library facilities.
//
// A simple wrapper over the platform's dynamic library facilities

public open class DynamicLibrary internal constructor(
    handleCtorArg: MutPtr,
) : AutoCloseable {
    public var handle: MutPtr = handleCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        when (val matchVal = checkForErrorsIn({ close(this.handle) })) {
            is Result.Err<*, *> -> {
                val str = matchVal.errValue()
                error("$str")
            }
            else -> {}
        }
    }

    /**
     * Returns the address of where symbol `symbol` was loaded into memory.
     *
     * In POSIX compliant systems, we return `Err` if the symbol was not found,
     * in this library or any of the libraries that were automatically loaded
     * when this library was loaded.
     */
    public open fun symbol(symbol: String): Result<MutPtr, String> {
        // This function should have a scope constraint of a on
        // T but that feature is still Note
        val rawString = CString.new(symbol).unwrap()
        // The value must not be constructed if there is an error so
        // the destructor does not run.
        return checkForErrorsIn({
            io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.symbol((this.handle).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, constPtrFromRustCast(rawString.asPtr()))
        }).map({ sym -> transmute(sym) })
    }

    public companion object {
        public fun typeLayout(): TypeLayout<DynamicLibrary> =
            object : TypeLayout<DynamicLibrary> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): DynamicLibrary =
                    DynamicLibrary(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: DynamicLibrary) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.handle)
                }
                override fun readBytes(buf: ByteArray, offset: Int): DynamicLibrary =
                    DynamicLibrary(
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: DynamicLibrary) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset, value.handle)
                }
            }

        public operator fun invoke(
            handle: MutPtr,
        ): DynamicLibrary = DynamicLibrary(
            handleCtorArg = handle,
        )

        // Note (#12938): Until DST lands, we cannot decompose &str into
        // & and str, so we cannot usefully take ToCStr arguments by
        // reference (without forcing an additional & around &str). So we
        // are instead temporarily adding an instance for &Path, so that
        // we can take ToCStr as owned. When DST lands, the &Path instance
        // should be removed, and arguments bound by ToCStr should be
        // passed by reference. (Here: in the `open` method.)

        /**
         * Lazily loads the dynamic library named `filename` into memory and
         * then returns an opaque "handle" for that dynamic library.
         *
         * Returns a handle to the calling process when passed `None`.
         */
        public fun open(filename: Path?): Result<DynamicLibrary, String> {
            // The dynamic library must not be constructed if there is
            // an error opening the library so the destructor does not
            // run.
            return io.github.kotlinmania.sharedlibrary.dynamiclibrary.dl.open(filename?.let({ path -> path.asOsStr() }))?.let({ handle -> DynamicLibrary(handle = handle) })
        }

        /**
         * Prepends a path to this process's search path for dynamic libraries
         */
        public fun prependSearchPath(path: Path) {
            val searchPath = DynamicLibrary.searchPath()
            searchPath.insert(0, path.toPathBuf())
            setVar(DynamicLibrary.envvar(), DynamicLibrary.createPath(searchPath))
        }

        /**
         * From a slice of paths, create a new vector which is suitable to be an
         * environment variable for this platforms dylib search path.
         */
        public fun createPath(path: List<PathBuf>): OsString {
            val newvar = OsString.new()
            for ((i, path1) in path.mapIndexed { index, item -> Pair(index, item) }) {
                if (i > 0) {
                    newvar.push(DynamicLibrary.separator())
                }
                newvar.push(path1)
            }
            return newvar
        }

        /**
         * Returns the environment variable for this process's dynamic library
         * search path
         */
        public fun envvar(): String =
            if (false) {
                "PATH"
            } else if (false) {
                "DYLD_LIBRARY_PATH"
            } else {
                "LD_LIBRARY_PATH"
            }

        // Note: turn this and `envvar` into associated constants
        public fun separator(): String =
            if (false) {
                ";"
            } else {
                ":"
            }

        /**
         * Returns the current search path for dynamic libraries being used by this
         * process
         */
        public fun searchPath(): List<PathBuf> =
            when (val matchVal = varOs(DynamicLibrary.envvar())) {
                null -> mutableListOf()
                else -> {
                    val variable = matchVal
                    splitPaths(variable).toMutableList()
                }
            }

        /**
         * Returns the address of the first occurance of symbol `symbol` using the
         * default library search order if you use `SpecialHandles.Default`.
         *
         * Returns the address of the next occurance of symbol `symbol` after the
         * current library in the default library search order if you use
         * `SpecialHandles.Next`.
         */
        public fun symbolSpecial(handle: SpecialHandles, symbol: String): Result<MutPtr, String> {
            // This function should have a scope constraint of a on
            // T but that feature is still Note
            val handle1 =
                when (handle) {
                    SpecialHandles.Next -> transmute(-1)
                    SpecialHandles.Default -> MutPtr(0L)
                }
            val rawString = CString.new(symbol).unwrap()
            // The value must not be constructed if there is an error so
            // the destructor does not run.
            return checkForErrorsIn({
                symbol(handle1, constPtrFromRustCast(rawString.asPtr()))
            }).map({ sym -> transmute(sym) })
        }
    }
}

/**
 * Special handles to be used with the `symbolSpecial` function. These are
 * provided by a GNU only extension and are not included as part of the POSIX
 * standard.
 *
 * See https://linux.die.net/man/3/dlsym for their behaviour.
 */
public sealed class SpecialHandles {
    public data object Next : SpecialHandles()
    public data object Default : SpecialHandles()

    private fun kmDiscriminant(): Int =
        when (this) {
        Next -> 0
        Default -> 1
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}
