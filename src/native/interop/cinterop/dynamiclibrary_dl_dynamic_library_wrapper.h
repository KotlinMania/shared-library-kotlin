#ifndef SHAREDLIBRARY_DYNAMICLIBRARY_DL_DYNAMIC_LIBRARY_DYNAMICLIBRARY_DL_DYNAMIC_LIBRARY_WRAPPER_H
#define SHAREDLIBRARY_DYNAMICLIBRARY_DL_DYNAMIC_LIBRARY_DYNAMICLIBRARY_DL_DYNAMIC_LIBRARY_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(const char* filename, int32_t flag);
char* sharedlibraryDynamiclibraryDlDynamicLibraryDlerror(void);
void* sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(void* handle, const char* symbol);
int32_t sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(void* handle);
void sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(uint64_t error);
void* sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(void* name);
int32_t sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(uint32_t dwFlags, void* name, void* handle);
void* sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(void* handle, const char* name);
void sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(void* handle);
uint32_t sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uint32_t uMode);

#ifdef __cplusplus
}
#endif

#endif /* SHAREDLIBRARY_DYNAMICLIBRARY_DL_DYNAMIC_LIBRARY_DYNAMICLIBRARY_DL_DYNAMIC_LIBRARY_WRAPPER_H */
