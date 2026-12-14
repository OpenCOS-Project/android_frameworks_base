package com.android.internal.app.chooser;

@android.annotation.Hide
public interface IDisplayResolveInfoExt {
    default int changeUserIdIfNeed(com.android.internal.app.IResolverActivityExt arg0, android.content.Intent arg1, int arg2) {
        return 0;
    }
    default void setIsMultiApp(boolean arg0) {
    }
    default boolean shouldPrepareIntentForCrossProfileLaunch(android.app.Activity arg0, android.content.Intent arg1) {
        return false;
    }
    default boolean shouldPrepareIntentForCrossProfileLaunch(com.android.internal.app.IResolverActivityExt arg0) {
        return false;
    }
}
