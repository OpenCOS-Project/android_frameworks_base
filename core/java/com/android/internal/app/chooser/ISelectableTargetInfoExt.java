package com.android.internal.app.chooser;

@android.annotation.Hide
public interface ISelectableTargetInfoExt {
    default boolean shouldPrepareIntentForCrossProfileLaunch(com.android.internal.app.IResolverActivityExt arg0) {
        return false;
    }
}
