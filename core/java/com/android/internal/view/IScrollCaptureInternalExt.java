package com.android.internal.view;

@android.annotation.Hide
public interface IScrollCaptureInternalExt {
    com.android.internal.view.IScrollCaptureInternalExt DEFAULT = null;
    java.lang.String EXTRA_SCROLL_CAPTURE_COMPATIBLE = "scroll_capture_compatible";
    java.lang.String EXTRA_SCROLL_CAPTURE_DELAY = "scroll_capture_delay";
    java.lang.String EXTRA_SCROLL_RESET = "scroll_reset";
    int TYPE_FIRST_COMPAT = 1000;
    int TYPE_FIRST_COMPAT_ASYNC = 2000;
    int TYPE_OPAQUE = 3;
    int TYPE_VIEW_COMPAT = 1001;
    int TYPE_VIEW_COMPAT_ASYNC = 2001;
    int TYPE_WEBVIEW_COMPAT = 1000;
    int TYPE_WEBVIEW_COMPAT_ASYNC = 2000;
    default android.view.ScrollCaptureCallback requestCallback(android.view.View arg0, android.graphics.Rect arg1, android.graphics.Point arg2) {
        return null;
    }
    default void setExtras(android.os.Bundle arg0) {
    }
}
