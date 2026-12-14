package com.android.intentresolver;

@android.annotation.Hide
public interface IChooserActivityExt {
    com.android.intentresolver.IChooserActivityExt DEFAULT = null;
    default void cacheCustomInfo(android.content.Intent arg0) {
    }
    default android.app.Activity getChooserActivity() {
        return null;
    }
    default boolean getFileSharedDisabled() {
        return false;
    }
    default java.lang.Object getMultiProfilePagerAdapter() {
        return null;
    }
    default boolean hasCustomFlag(int arg0) {
        return false;
    }
    default boolean hookgetNearbySharingComponent() {
        return false;
    }
    default void hookonCreate(android.os.Bundle arg0) {
    }
    default boolean isOriginUi() {
        return false;
    }
    default void setMultiAppAccessMode(java.lang.String arg0, int arg1) {
    }
    default void setMultiProfilePagerAdapter(java.lang.Object arg0) {
    }
    default void statisticsAIData(java.lang.String arg0, int arg1, java.lang.String arg2, java.lang.String arg3) {
    }
    default void statisticsData(android.content.pm.ResolveInfo arg0, int arg1) {
    }
}
