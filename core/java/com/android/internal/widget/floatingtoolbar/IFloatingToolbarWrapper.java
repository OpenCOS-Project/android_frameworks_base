package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface IFloatingToolbarWrapper {
    default com.android.internal.widget.floatingtoolbar.FloatingToolbarPopup getFloatingToolbarPopup() {
        return null;
    }
}
