package com.android.internal.view;

@android.annotation.Hide
public interface IFloatingActionModeWrapper {
    default com.android.internal.widget.floatingtoolbar.FloatingToolbar getFloatingToolbar() {
        return null;
    }
}
