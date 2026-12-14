package com.android.internal.app;

@android.annotation.Hide
public interface IResolverDrawerLayoutWrapper {
    default void dismiss() {
    }
    default com.android.internal.widget.IResolverDrawerLayoutExt getResolverDrawerLayoutExt() {
        return null;
    }
    default boolean isDismissable() {
        return false;
    }
    default boolean isNestedListChildScrolled() {
        return false;
    }
    default void performDrag(float arg0) {
    }
    default void setDismissOnScrollerFinished(boolean arg0) {
    }
    default void smoothScrollTo(int arg0, float arg1) {
    }
}
