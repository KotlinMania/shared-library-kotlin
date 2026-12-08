#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif
#include "dynamiclibrary_dl_dynamic_library_wrapper.h"
#include <errno.h>
#if !defined(_WIN32)
#include <dlfcn.h>
#endif
#ifdef _WIN32
#ifndef WIN32_LEAN_AND_MEAN
#define WIN32_LEAN_AND_MEAN
#endif
#include <windows.h>
#else
#include <dlfcn.h>
#ifndef RTLD_DEFAULT
#define RTLD_DEFAULT ((void*)0)
#endif
#endif

void* sharedlibraryDynamiclibraryDlDynamicLibraryDlopen(const char* filename, int32_t flag) {
#if !defined(_WIN32)
    return (void*)dlopen(filename, flag);
#else
    (void)filename;
    (void)flag;
    errno = ENOSYS;
    return NULL;
#endif
}

char* sharedlibraryDynamiclibraryDlDynamicLibraryDlerror(void) {
#if !defined(_WIN32)
    return (char*)dlerror();
#else
    errno = ENOSYS;
    return NULL;
#endif
}

void* sharedlibraryDynamiclibraryDlDynamicLibraryDlsym(void* handle, const char* symbol) {
#if !defined(_WIN32)
    return (void*)dlsym(handle, symbol);
#else
    (void)handle;
    (void)symbol;
    errno = ENOSYS;
    return NULL;
#endif
}

int32_t sharedlibraryDynamiclibraryDlDynamicLibraryDlclose(void* handle) {
#if !defined(_WIN32)
    return (int32_t)dlclose(handle);
#else
    (void)handle;
    errno = ENOSYS;
    return -1;
#endif
}

void sharedlibraryDynamiclibraryDlDynamicLibrarySetLastError(uint64_t error) {
#ifdef _WIN32
    typedef void (__stdcall *km_fn_t)(uint64_t);
#else
    typedef void (*km_fn_t)(uint64_t);
#endif
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_kernel32 = GetModuleHandleA("kernel32.dll");
        if (km_h_kernel32 == NULL) km_h_kernel32 = LoadLibraryA("kernel32.dll");
        if (km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "SetLastError");
        if (km_fn_ptr == NULL && km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "_SetLastError");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
            if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
            if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "SetLastError");
            if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_SetLastError");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
                if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
                if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "SetLastError");
                if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_SetLastError");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "SetLastError");
    }
#endif
    if (km_fn_ptr != NULL) {
        km_fn_ptr(error);
        return;
    }
    errno = ENOSYS;
}

void* sharedlibraryDynamiclibraryDlDynamicLibraryLoadLibraryW(void* name) {
#ifdef _WIN32
    typedef void* (__stdcall *km_fn_t)(void*);
#else
    typedef void* (*km_fn_t)(void*);
#endif
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_kernel32 = GetModuleHandleA("kernel32.dll");
        if (km_h_kernel32 == NULL) km_h_kernel32 = LoadLibraryA("kernel32.dll");
        if (km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "LoadLibraryW");
        if (km_fn_ptr == NULL && km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "_LoadLibraryW");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
            if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
            if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "LoadLibraryW");
            if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_LoadLibraryW");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
                if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
                if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "LoadLibraryW");
                if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_LoadLibraryW");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "LoadLibraryW");
    }
#endif
    if (km_fn_ptr != NULL) {
        return km_fn_ptr(name);
    }
    errno = ENOSYS;
    return NULL;
}

int32_t sharedlibraryDynamiclibraryDlDynamicLibraryGetModuleHandleExW(uint32_t dwFlags, void* name, void* handle) {
#ifdef _WIN32
    typedef int32_t (__stdcall *km_fn_t)(uint32_t, void*, void*);
#else
    typedef int32_t (*km_fn_t)(uint32_t, void*, void*);
#endif
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_kernel32 = GetModuleHandleA("kernel32.dll");
        if (km_h_kernel32 == NULL) km_h_kernel32 = LoadLibraryA("kernel32.dll");
        if (km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "GetModuleHandleExW");
        if (km_fn_ptr == NULL && km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "_GetModuleHandleExW");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
            if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
            if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "GetModuleHandleExW");
            if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_GetModuleHandleExW");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
                if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
                if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "GetModuleHandleExW");
                if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_GetModuleHandleExW");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "GetModuleHandleExW");
    }
#endif
    if (km_fn_ptr != NULL) {
        return km_fn_ptr(dwFlags, name, handle);
    }
    errno = ENOSYS;
    return -1;
}

void* sharedlibraryDynamiclibraryDlDynamicLibraryGetProcAddress(void* handle, const char* name) {
#ifdef _WIN32
    typedef void* (__stdcall *km_fn_t)(void*, const char*);
#else
    typedef void* (*km_fn_t)(void*, const char*);
#endif
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_kernel32 = GetModuleHandleA("kernel32.dll");
        if (km_h_kernel32 == NULL) km_h_kernel32 = LoadLibraryA("kernel32.dll");
        if (km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "GetProcAddress");
        if (km_fn_ptr == NULL && km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "_GetProcAddress");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
            if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
            if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "GetProcAddress");
            if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_GetProcAddress");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
                if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
                if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "GetProcAddress");
                if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_GetProcAddress");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "GetProcAddress");
    }
#endif
    if (km_fn_ptr != NULL) {
        return km_fn_ptr(handle, name);
    }
    errno = ENOSYS;
    return NULL;
}

void sharedlibraryDynamiclibraryDlDynamicLibraryFreeLibrary(void* handle) {
#ifdef _WIN32
    typedef void (__stdcall *km_fn_t)(void*);
#else
    typedef void (*km_fn_t)(void*);
#endif
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_kernel32 = GetModuleHandleA("kernel32.dll");
        if (km_h_kernel32 == NULL) km_h_kernel32 = LoadLibraryA("kernel32.dll");
        if (km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "FreeLibrary");
        if (km_fn_ptr == NULL && km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "_FreeLibrary");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
            if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
            if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "FreeLibrary");
            if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_FreeLibrary");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
                if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
                if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "FreeLibrary");
                if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_FreeLibrary");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "FreeLibrary");
    }
#endif
    if (km_fn_ptr != NULL) {
        km_fn_ptr(handle);
        return;
    }
    errno = ENOSYS;
}

uint32_t sharedlibraryDynamiclibraryDlDynamicLibrarySetErrorMode(uint32_t uMode) {
#ifdef _WIN32
    typedef uint32_t (__stdcall *km_fn_t)(uint32_t);
#else
    typedef uint32_t (*km_fn_t)(uint32_t);
#endif
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_kernel32 = GetModuleHandleA("kernel32.dll");
        if (km_h_kernel32 == NULL) km_h_kernel32 = LoadLibraryA("kernel32.dll");
        if (km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "SetErrorMode");
        if (km_fn_ptr == NULL && km_h_kernel32 != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_kernel32, "_SetErrorMode");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
            if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
            if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "SetErrorMode");
            if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_SetErrorMode");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
                if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
                if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "SetErrorMode");
                if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_SetErrorMode");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "SetErrorMode");
    }
#endif
    if (km_fn_ptr != NULL) {
        return km_fn_ptr(uMode);
    }
    errno = ENOSYS;
    return 0;
}

