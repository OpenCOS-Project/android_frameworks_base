package com.oplus.permission;

@android.annotation.Hide
public interface IOplusPermissionCheckInjector extends android.common.IOplusCommonFeature {
    com.oplus.permission.IOplusPermissionCheckInjector DEFAULT = null;
    default boolean checkApplyBatchPermission(java.util.ArrayList arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean checkPermission(android.content.Intent arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean checkPermission(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean checkUriPermission(android.net.Uri arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default android.common.OplusFeatureList.OplusIndex index() {
        return null;
    }
}
