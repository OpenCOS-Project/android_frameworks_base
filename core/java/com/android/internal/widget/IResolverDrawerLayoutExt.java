package com.android.internal.widget;

@android.annotation.Hide
public interface IResolverDrawerLayoutExt {
    com.android.internal.widget.IResolverDrawerLayoutExt DEFAULT = null;
    default int calculateOffsetX(int arg0, int arg1, int arg2) {
        return 0;
    }
    default int calculateOffsetY(int arg0, float arg1) {
        return 0;
    }
    default int calculateUnCollapsibleHeight(int arg0, int arg1, int arg2) {
        return 0;
    }
    default void customOnNestedScroll(float arg0, int arg1, int arg2) {
    }
    default void customOnStopNestedScroll(float arg0, int arg1, int arg2) {
    }
    default void customOnTouchEventMove(float arg0, android.widget.AbsListView arg1, com.android.internal.widget.RecyclerView arg2, float arg3) {
    }
    default void customOnTouchEventUpFling(float arg0, float arg1, int arg2, int arg3) {
    }
    default void customOnTouchEventUpScrollBack(float arg0, int arg1, int arg2) {
    }
    default void hookonStartNestedScroll(android.view.View arg0) {
    }
    default void hookresetTouch() {
    }
    default void hooksmoothScrollTo(boolean arg0, com.android.internal.widget.DismissableView.OnDismissListener arg1) {
    }
    default boolean isNestedScrollChildScrolled(boolean arg0, float arg1) {
        return false;
    }
    default void setOffsetXY(int arg0, int arg1, int arg2, int arg3) {
    }
    default boolean shouldHookOnTouchEventMove() {
        return false;
    }
    default boolean shouldHookOnTouchEventUpFling() {
        return false;
    }
    default boolean shouldHookOnTouchEventUpScrollBack() {
        return false;
    }
    default boolean shouldHookonNestedScroll() {
        return false;
    }
    default boolean shouldHookonStopNestedScroll() {
        return false;
    }
}
