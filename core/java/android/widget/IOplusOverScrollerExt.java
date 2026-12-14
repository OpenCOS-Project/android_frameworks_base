package android.widget;

@android.annotation.Hide
public interface IOplusOverScrollerExt {
    default void abortAnimation() {
    }
    default void addFrameTimingDebtNs(long arg0, long arg1) {
    }
    default long adjustFlingAnimationTimeMillis(long arg0) {
        return 0L;
    }
    default boolean computeScrollOffset() {
        return false;
    }
    default boolean computeScrollOffsetByTime(long arg0) {
        return false;
    }
    default void computeScrollOffsetEnd(boolean arg0) {
    }
    default float computeStartScrollSpringOffset(long arg0) {
        return 0f;
    }
    default void copyStartInfoFrom(android.widget.IOplusOverScrollerExt arg0) {
    }
    default void extendDuration(int arg0) {
    }
    default void fling(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
    }
    default void fling(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
    }
    default void forceFinished(boolean arg0) {
    }
    default float getCurrVelocity() {
        return 0f;
    }
    default int getCurrX() {
        return 0;
    }
    default int getCurrY() {
        return 0;
    }
    default int getDuration() {
        return 0;
    }
    default int getFinalX() {
        return 0;
    }
    default int getFinalY() {
        return 0;
    }
    default boolean getForceUsingRTOpt() {
        return false;
    }
    default boolean getForceUsingSpring() {
        return false;
    }
    default float getFriction() {
        return 0f;
    }
    default android.view.animation.Interpolator getInterpolator(android.view.animation.Interpolator arg0) {
        return null;
    }
    default int getMode() {
        return 0;
    }
    default boolean getOptHelperEnable() {
        return false;
    }
    default int getStartScrollSpringDuration() {
        return 0;
    }
    default long getStartTime() {
        return 0L;
    }
    default int getStartX() {
        return 0;
    }
    default int getStartY() {
        return 0;
    }
    default boolean hookAbortAnimation(android.widget.ISplineOverScrollerExt arg0, android.widget.ISplineOverScrollerExt arg1) {
        return false;
    }
    default boolean hookCheckFlingFlag() {
        return false;
    }
    default boolean hookOverScroller(android.content.Context arg0, android.view.animation.Interpolator arg1) {
        return false;
    }
    default boolean interpolatorValid() {
        return false;
    }
    default boolean isFinished() {
        return false;
    }
    default boolean isOverScrolled() {
        return false;
    }
    default boolean isScrollingInDirection(float arg0, float arg1) {
        return false;
    }
    default boolean isStartScrollSpringActive() {
        return false;
    }
    default boolean isStartScrollerSpringEnable() {
        return false;
    }
    default void notifyHorizontalEdgeReached(int arg0, int arg1, int arg2) {
    }
    default void notifyVerticalEdgeReached(int arg0, int arg1, int arg2) {
    }
    default void onFinishScroll() {
    }
    default void onStartScroll(int arg0, int arg1, int arg2) {
    }
    default void onUpdateScroll(int arg0, int arg1, int arg2) {
    }
    default void recordFling(android.view.animation.Interpolator arg0, boolean arg1, int[] arg2) {
    }
    default void recordStartScroll(android.view.animation.Interpolator arg0, boolean arg1, int[] arg2) {
    }
    default void resetFrameTimingDebt() {
    }
    default void resetStartScrollSpring() {
    }
    default void setFinalX(int arg0) {
    }
    default void setFinalY(int arg0) {
    }
    default void setFlingEnd() {
    }
    default void setFlingStart(int arg0, int arg1, int arg2) {
    }
    default void setFriction(float arg0) {
    }
    default void setInterpolator(android.view.animation.Interpolator arg0) {
    }
    default void setScrollerCallback(android.widget.IScrollerCallback arg0) {
    }
    default void setSpringOverScroller(java.lang.Object arg0) {
    }
    default boolean setSpringOverScrollerInterpolator(android.view.animation.Interpolator arg0) {
        return false;
    }
    default void setupStartScrollSpring(int arg0, int arg1) {
    }
    default boolean springBack(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        return false;
    }
    default void startScroll(int arg0, int arg1, int arg2, int arg3) {
    }
    default void startScroll(int arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default int timePassed() {
        return 0;
    }
}
