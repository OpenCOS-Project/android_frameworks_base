package android.widget;

@android.annotation.Hide
public interface IAbsListviewExt {
    default int calcRealOverScrollDist(int arg0, int arg1) {
        return 0;
    }
    default int calcRealOverScrollDist(int arg0, int arg1, int arg2) {
        return 0;
    }
    default boolean enableEndFlingProtectIfNeeded() {
        return false;
    }
    default void execEndFlingProtectIfNeeded() {
    }
    default android.widget.FastScroller getFastScroller(android.widget.AbsListView arg0, int arg1) {
        return null;
    }
    default int getFlywheelTimeout() {
        return 0;
    }
    default boolean getOptHelperEnable() {
        return false;
    }
    default int getOverFlingDistance(int arg0) {
        return 0;
    }
    default int getOverScrollDistance(int arg0) {
        return 0;
    }
    default android.widget.OverScroller getOverScroller(android.content.Context arg0) {
        return null;
    }
    default int getScaledOverflingDistance(int arg0) {
        return 0;
    }
    default int getScaledOverscrollDistance(int arg0) {
        return 0;
    }
    default int getTouchMode() {
        return 0;
    }
    default void init(android.content.Context arg0, android.widget.AbsListView arg1) {
    }
    default void initListHook(boolean arg0, boolean arg1) {
    }
    default void initViewConfigHelper(android.content.Context arg0, boolean arg1, boolean arg2) {
    }
    default boolean isSupportedStyle() {
        return false;
    }
    default boolean isSystemStyle() {
        return false;
    }
    default void markAfterScroll() {
    }
    default void markBeforeScroll(int arg0, int arg1, int arg2, int arg3) {
    }
    default void obtainViewHook() {
    }
    default void setFlingFriction(float arg0) {
    }
    default void setFlingMode(int arg0) {
    }
    default void setFlywheelTimeout(int arg0) {
    }
    default void setTouchMode(int arg0) {
    }
    default void startSpringback() {
    }
}
