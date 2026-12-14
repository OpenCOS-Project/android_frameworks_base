package android.view;

@android.annotation.Hide
public interface IViewGroupExt {
    default void adjustMeasureChildSizeIfNeed(android.view.ViewGroup.LayoutParams arg0, android.view.ViewGroup arg1, android.view.View arg2, int arg3) {
    }
    default void afterDispatchDraw(android.view.ViewGroup arg0, android.graphics.Canvas arg1) {
    }
    default void d(java.lang.String arg0, java.lang.String arg1) {
    }
    default void hookdispatchTouchEvent(android.view.MotionEvent arg0, android.view.IViewExt arg1) {
    }
    default boolean hookdrawChild(android.graphics.Canvas arg0, android.view.View arg1, long arg2) {
        return false;
    }
    default void inputLogDebug(java.lang.String arg0) {
    }
    default void inputLogDebug(java.lang.String arg0, android.view.View arg1) {
    }
    default void inputLogError(java.lang.String arg0) {
    }
    default boolean isInputDebugLogOn() {
        return false;
    }
    default boolean isInputErrorLogOn() {
        return false;
    }
    default boolean isLevelDebug() {
        return false;
    }
    default boolean isLevelVerbose() {
        return false;
    }
    default void markDispatchDraw(android.view.ViewGroup arg0, android.graphics.Canvas arg1) {
    }
    default android.graphics.Canvas markDrawChild(android.view.ViewGroup arg0, android.view.View arg1, android.graphics.Canvas arg2) {
        return null;
    }
    default void markOnAddView(android.view.ViewGroup arg0, android.view.View arg1) {
    }
    default boolean markOnDispatchTouchEvent(android.view.MotionEvent arg0, android.view.View arg1) {
        return false;
    }
    default void markOnRemoveView(android.view.ViewGroup arg0, android.view.View arg1) {
    }
    default void offsetTopAndBottom(int arg0, android.view.View arg1) {
    }
    default void onDebugCOUIDraw(android.graphics.Canvas arg0) {
    }
    default boolean onInterceptTouchEvent(android.view.ViewGroup arg0, android.view.MotionEvent arg1) {
        return false;
    }
    default void v(java.lang.String arg0, java.lang.String arg1) {
    }
}
