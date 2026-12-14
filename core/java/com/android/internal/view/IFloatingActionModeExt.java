package com.android.internal.view;

@android.annotation.Hide
public interface IFloatingActionModeExt {
    default void hookAdjustRect(android.view.View arg0, android.graphics.Rect arg1, android.graphics.Rect arg2) {
    }
    default void hookContentRectOnScreen(android.graphics.Rect arg0) {
    }
    default void hookRestoreRect(android.graphics.Rect arg0) {
    }
}
