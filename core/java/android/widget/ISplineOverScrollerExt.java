package android.widget;

@android.annotation.Hide
public interface ISplineOverScrollerExt {
    default long adjustFlingAnimationTimeMillis(long arg0) {
        return 0L;
    }
    default android.util.Pair hookEndFling(android.content.Context arg0, int arg1, float arg2) {
        return null;
    }
    default void hookResetVeloAccuCount() {
    }
    default void hookSaveCurrVeloAccuCount() {
    }
    default void hookSetAbortTime(long arg0) {
    }
    default void hookStartFling(long arg0, float arg1, int arg2, boolean arg3) {
    }
    default void markOnFling() {
    }
    default void markOnStartScroll(int arg0, int arg1) {
    }
    default void markOnUpdateEnd() {
    }
    default void markOnUpdateSpline(int arg0, float arg1, long arg2, int arg3) {
    }
    default long markOnUpdateStart(long arg0, long arg1) {
        return 0L;
    }
    default void onFlingFinish() {
    }
    default void onFlingPositionUpdate(int arg0, int arg1) {
    }
    default void onFlingStart(int arg0, int arg1, int arg2) {
    }
    default void onFlingStateUpdate(int arg0) {
    }
    default void setOverScrollerExt(android.widget.IOplusOverScrollerExt arg0) {
    }
}
