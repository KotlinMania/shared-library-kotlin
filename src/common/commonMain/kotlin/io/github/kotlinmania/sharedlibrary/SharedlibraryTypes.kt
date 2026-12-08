package io.github.kotlinmania.sharedlibrary

/**
 * Error that can happen while loading the shared library.
 */
public sealed class LoadingError {
    public data class LibraryNotFound(public var descr: String) : LoadingError()
    /**
     * One of the symbols could not be found in the library.
     */
    public data class SymbolNotFound(public var symbol: String) : LoadingError()
}
