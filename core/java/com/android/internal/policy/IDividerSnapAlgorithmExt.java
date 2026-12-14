package com.android.internal.policy;

@android.annotation.Hide
public interface IDividerSnapAlgorithmExt {
    default boolean addMiddleTarget(java.util.ArrayList arg0, boolean arg1, int arg2, int arg3, int arg4) {
        return false;
    }
    default boolean addMinimizedTarget(java.util.ArrayList arg0, int arg1, int arg2, int arg3, android.graphics.Rect arg4, int arg5, int arg6) {
        return false;
    }
    default boolean addRatioTargets(android.content.res.Resources arg0, java.util.ArrayList arg1, int arg2, int arg3, boolean arg4, android.graphics.Rect arg5) {
        return false;
    }
    default boolean getFreeSnapMode(android.content.res.Resources arg0) {
        return false;
    }
    default int getSnapMode(android.content.res.Resources arg0, boolean arg1) {
        return 0;
    }
    default boolean hasLargeScreenFeature() {
        return false;
    }
}
