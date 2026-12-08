package io.github.kotlinmania.sharedlibrary

private const val SHARED_LIBRARY_TEMPLATE: String = "sharedLibrary(impl \$structName[][][] public \$(\$rest) +);"

private const val SHARED_LIBRARY_TEMPLATE_1: String = "sharedLibrary(impl \$structName[][][] fun \$(\$rest) +);"

private const val SHARED_LIBRARY_TEMPLATE_2: String = "sharedLibrary(impl \$structName[][][] static \$(\$rest) +);"

private const val SHARED_LIBRARY_TEMPLATE_3: String = "sharedLibrary(impl \$structName[][\$defPath][] \$(\$rest) +);"

private const val SHARED_LIBRARY_TEMPLATE_4: String = "sharedLibrary(impl \$structName[\$(\$p1) *][\$(\$p2) *][\$(\$p3) *] \$(\$rest) *);"

private const val SHARED_LIBRARY_TEMPLATE_5: String = "sharedLibrary(impl \$structName[\$(\$p1) *][\$(\$p2) *][\$(\$p3) * public] \$(\$rest) *);"

private const val SHARED_LIBRARY_TEMPLATE_6: String = "sharedLibrary(impl \$structName[\$(\$p1) *, \$name: unsafe extern fun(\$(\$p: \$ty), *) -> \$ret][\$(\$p2) *][\$(\$p3) * unsafe fun \$name(\$(\$p: \$ty), *) -> \$ret { (\$structName.getStaticRef().\$name)(\$(\$p), *) }] \$(\$rest) *);"

private const val SHARED_LIBRARY_TEMPLATE_7: String = "sharedLibrary(impl \$structName[\$(\$p1) *, \$name: \$ty][\$(\$p2) *][\$(\$p3) *] \$(\$rest) *);"

private const val SHARED_LIBRARY_TEMPLATE_8: String = "sharedLibrary(impl \$structName[\$(\$p1) *][\$(\$p2) *][\$(\$p3) *] fun \$name(\$(\$p: \$ty), *) -> (), \$(\$rest) *);"

private const val SHARED_LIBRARY_TEMPLATE_9: String = "public class \$structName { libraryGuard: dynamicLibrary.DynamicLibrary, \$(public \$memN: \$memT,) + } class \$structName { public fun open(path:.std.path.Path) -> Result<\$structName, LoadingError> { import std.mem; val dylib = when dynamicLibrary.DynamicLibrary.open(Some(path)) { Ok(l) -> l, Err(reason) -> ret Err(LoadingError.LibraryNotFound { descr: reason }) }; \$(val \$memN: * var () = when unsafe { dylib.symbol(stringify(\$memN)) } { Ok(s) -> s, Err(unused) -> ret Err(LoadingError.SymbolNotFound { symbol: stringify(\$memN) }), };) + Ok(\$structName { libraryGuard: dylib, \$(\$memN: unsafe { mem.transmute(\$memN) },) + }) } } sharedLibrary(writeStaticFns \$structName[][\$(\$p2) *][\$(\$p3) *]);"

private const val SHARED_LIBRARY_TEMPLATE_11: String = "class \$structName { fun getStaticRef() -> \$structName { \$structName.tryLoading().ok().expect(concat(\"Could not open dynamic \\\n                                                            library `\", stringify(\$structName), \"`\")) } public fun tryLoading() -> Result<\$structName, LoadingError> { import std.sync.{ Mutex, Once, OnceInit }; import std.mem; unsafe { static var Data: * const Mutex<Option<\$structName >> = 0 asTarget * const unused; static var Init: Once = OnceInit; Init.callOnce(|| { val data = Box.new(Mutex.new(None)); Data = * data; mem.forget(data); }); val data: Mutex<Option<\$structName >> = * Data; val var data = data.lock().unwrap(); ifBranch val Some(ref data) = * data { ret Ok(mem.transmute(data)); } val path =.std.path.Path.new(\$defpath); val result = tryBlock(\$structName.open(path)); * data = Some(result); Ok(mem.transmute(data.asRef().unwrap())) } } } \$(\$standalones) +"

public fun sharedLibrary(structName: String = "", rest: String = "", defPath: String = "", p1: String = "", p2: String = "", p3: String = "", name: String = "", p: String = "", ty: String = "", ret: String = "", memN: String = "", memT: String = "", defpath: String = "", standalones: String = "", clause: String = ""): String =
    when {
        clause == "impl - >" && structName.isNotEmpty() && p1.isNotEmpty() && p2.isNotEmpty() && p3.isNotEmpty() && name.isNotEmpty() && p.isNotEmpty() && ty.isNotEmpty() && ret.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$p1" to p1, "\$p2" to p2, "\$p3" to p3, "\$name" to name, "\$p" to p, "\$ty" to ty, "\$ret" to ret, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_6) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "impl" && structName.isNotEmpty() && p1.isNotEmpty() && p2.isNotEmpty() && p3.isNotEmpty() && name.isNotEmpty() && p.isNotEmpty() && ty.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$p1" to p1, "\$p2" to p2, "\$p3" to p3, "\$name" to name, "\$p" to p, "\$ty" to ty, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_8) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "impl static" && structName.isNotEmpty() && p1.isNotEmpty() && p2.isNotEmpty() && p3.isNotEmpty() && name.isNotEmpty() && ty.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$p1" to p1, "\$p2" to p2, "\$p3" to p3, "\$name" to name, "\$ty" to ty, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_7) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "impl" && structName.isNotEmpty() && p1.isNotEmpty() && p2.isNotEmpty() && p3.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$p1" to p1, "\$p2" to p2, "\$p3" to p3, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_4) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "impl public" && structName.isNotEmpty() && p1.isNotEmpty() && p2.isNotEmpty() && p3.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$p1" to p1, "\$p2" to p2, "\$p3" to p3, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_5) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "impl" && structName.isNotEmpty() && memN.isNotEmpty() && memT.isNotEmpty() && p2.isNotEmpty() && p3.isNotEmpty() -> arrayOf("\$structName" to structName, "\$memN" to memN, "\$memT" to memT, "\$p2" to p2, "\$p3" to p3).fold(SHARED_LIBRARY_TEMPLATE_9) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "writeStaticFns" && structName.isNotEmpty() && p1.isNotEmpty() && defpath.isNotEmpty() && standalones.isNotEmpty() -> arrayOf("\$structName" to structName, "\$defpath" to defpath, "\$standalones" to standalones).fold(SHARED_LIBRARY_TEMPLATE_11) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "writeStaticFns" && structName.isNotEmpty() && p1.isNotEmpty() && p3.isNotEmpty() -> ""
        clause == "public" && structName.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        clause == "static" && structName.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_2) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        structName.isNotEmpty() && defPath.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$defPath" to defPath, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_3) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        structName.isNotEmpty() && rest.isNotEmpty() -> arrayOf("\$structName" to structName, "\$rest" to rest).fold(SHARED_LIBRARY_TEMPLATE_1) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }
