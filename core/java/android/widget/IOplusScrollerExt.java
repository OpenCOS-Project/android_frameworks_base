package android.widget;

@android.annotation.Hide
public interface IOplusScrollerExt {
    default void computeScrollOffsetEnd(boolean arg0) {
    }
    default float computeSpringScrollOffset(long arg0) {
        return 0f;
    }
    default void finishScroll() {
    }
    default boolean getForceUsingRTOpt() {
        return false;
    }
    default int getSpringDuration() {
        return 0;
    }
    default boolean isStartScrollSpringActive() {
        return false;
    }
    default boolean isStartScrollerSpringEnable() {
        return false;
    }
    default void onFlingPositionUpdate(int arg0, int arg1) {
    }
    default void onFlingStart(int arg0, int arg1, int arg2) {
    }
    default void onUpdateScroll(int arg0, int arg1, int arg2) {
    }
    default void recordFling(android.view.animation.Interpolator arg0, boolean arg1, int[] arg2) {
    }
    default void recordStartScroll(android.view.animation.Interpolator arg0, boolean arg1, int[] arg2) {
    }
    default void setScrollerCallback(android.widget.IScrollerCallback arg0) {
    }
    default void startScroll(int arg0, int arg1, int arg2, int arg3, int arg4) {
    }
}
