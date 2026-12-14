package com.android.internal.policy;

@android.annotation.Hide
public interface IAttributeCacheWrapper {
    default void dump(java.io.PrintWriter arg0) {
    }
    default com.android.internal.policy.IAttributeCacheExt getExtImpl() {
        return null;
    }
    default java.util.ArrayList getPackages() {
        return null;
    }
    default void removePackageInternal(java.lang.String arg0) {
    }
    default void setOptimize(boolean arg0, java.util.ArrayList arg1, java.util.ArrayList arg2, long arg3) {
    }
}
