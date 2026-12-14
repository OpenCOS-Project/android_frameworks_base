package com.android.internal.app;

@android.annotation.Hide
public interface IResolverListAdapterExt {
    com.android.internal.app.IResolverListAdapterExt DEFAULT = null;
    default android.content.pm.ResolveInfo getExternalResolvedInfo(android.content.Context arg0, java.util.List arg1, java.util.List arg2, android.os.UserHandle arg3) {
        return null;
    }
    default java.util.List getPlaceholderResolveList() {
        return null;
    }
    default android.content.pm.ResolveInfo getResolveInfo(android.content.Intent arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default boolean hasCustomFlag(int arg0) {
        return false;
    }
    default boolean isOriginUi() {
        return false;
    }
    default void setPlaceholderResolveList(java.util.List arg0) {
    }
    default boolean sortComponentsNull(java.util.List arg0, boolean arg1) {
        return false;
    }
}
