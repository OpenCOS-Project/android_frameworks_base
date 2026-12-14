package com.android.internal.app;

@android.annotation.Hide
public interface IAlertControllerWrapper {
    default java.lang.CharSequence getMessage() {
        return null;
    }
    default android.widget.TextView getMessageView() {
        return null;
    }
    default android.widget.Button getNegativeButton() {
        return null;
    }
    default java.lang.CharSequence getNegativeButtonText() {
        return null;
    }
    default android.widget.Button getNeutralButton() {
        return null;
    }
    default java.lang.CharSequence getNeutralButtonText() {
        return null;
    }
    default java.lang.CharSequence getPositionButtonText() {
        return null;
    }
    default android.widget.Button getPositiveButton() {
        return null;
    }
    default android.widget.ScrollView getScrollView() {
        return null;
    }
    default java.lang.CharSequence getTitle() {
        return null;
    }
    default void selectContentView() {
    }
    default void setUpView() {
    }
}
