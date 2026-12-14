package com.android.internal.policy;

@android.annotation.Hide
public interface IAttributeCacheExt {
    default void dump(java.io.PrintWriter arg0) {
    }
    default void evictAll() {
    }
    default void getCache(java.lang.String arg0) {
    }
    default void initCacheSize(int arg0) {
    }
    default boolean putCache(java.lang.String arg0) {
        return false;
    }
    default void removePackage(java.lang.String arg0) {
    }
    default void updatePackages(java.util.Set arg0, java.util.ArrayList arg1, java.util.ArrayList arg2, long arg3) {
    }
}
