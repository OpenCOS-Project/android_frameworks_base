package com.oplus.splitscreen;

@android.annotation.Hide
public interface ISplitScreenManagerExt {
    default int getDividerInsets(android.content.res.Resources arg0) {
        return 0;
    }
    default boolean hasLargeScreenFeature() {
        return false;
    }
}
