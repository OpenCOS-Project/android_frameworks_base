package com.android.internal.app;

@android.annotation.Hide
public interface IResolverActivityWrapper {
    default int getLaunchedFromUid() {
        return 0;
    }
    default java.lang.String getPersonalTabLabel() {
        return null;
    }
    default com.android.internal.app.IResolverActivityExt getResolverActivityExt() {
        return null;
    }
    default java.lang.String getWorkTabLabel() {
        return null;
    }
}
