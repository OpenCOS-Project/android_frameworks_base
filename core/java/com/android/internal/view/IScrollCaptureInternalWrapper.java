package com.android.internal.view;

@android.annotation.Hide
public interface IScrollCaptureInternalWrapper {
    default int detectScrollingType(android.view.View arg0) {
        return 0;
    }
    default com.android.internal.view.IScrollCaptureInternalExt getExtImpl() {
        return null;
    }
}
