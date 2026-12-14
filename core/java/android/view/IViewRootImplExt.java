package android.view;

/** @hide */
public interface IViewRootImplExt {
    default void setIsNeedDrawLast(boolean need) {
    }

    default boolean isNeedDrawLast() {
        return false;
    }

    default void addMirrorSurfaceControl(android.os.IBinder token, SurfaceControl surface) {
    }

    default void addRtAnim() {
    }

    default void addTaskFrameChangeCallback(FlexibleTaskFrameChangeCallback callback) {
    }

    default void clearLaunchViewInfoForWindow() {
    }

    default android.graphics.Rect getFlexibleWindowFrame() {
        return new android.graphics.Rect();
    }

    default android.graphics.PointF getLastClickDownPointF() {
        return new android.graphics.PointF();
    }

    default float getWindowGlobalScale() {
        return 1f;
    }

    default boolean isClickDisabled() {
        return false;
    }

    default boolean isConnected() {
        return false;
    }

    default boolean isFlexibleTaskAndHasCaption() {
        return false;
    }

    default boolean isFlexibleWindowChangeBounds() {
        return false;
    }

    default boolean isFragmentAnimUI() {
        return false;
    }

    default void notifySurfaceViewReplaced() {
    }

    default void onViewPostDrawn(View view) {
    }

    default void onViewPreDrawn(View view) {
    }

    default void registerRemoteAnimationsForWindow(RemoteAnimationDefinition definition) {
    }

    default void removeMirrorSurfaceControl(android.os.IBinder token) {
    }

    default void removeRtAnim() {
    }

    default void removeTaskFrameChangeCallback(FlexibleTaskFrameChangeCallback callback) {
    }

    default void setBackgroundBlurRadius(int radius, float[] customizedInfo) {
    }

    default void setConnected(boolean enabled) {
    }

    default void setCustomVriFlags(android.os.Bundle flags) {
    }

    default void setLaunchViewInfoForWindow(Object info) {
    }

    default void setNotifyRtAnimFramePendingWait(boolean enabled) {
    }

    default void setResident(boolean enabled) {
    }

    default boolean shouldDrawOnMirrorContent(View view) {
        return false;
    }

    default boolean shouldSkipFirstFrameDraw() {
        return false;
    }

    default void transformCoordinateToAbs(android.graphics.Point point) {
    }

    default void unregisterRemoteAnimationsForWindow() {
    }

    default void updateFlexibleTaskFrame(android.os.Bundle frame, boolean force) {
    }
    interface HardwareRendererInitListener {
        default void onHardwareRendererCreated(ThreadedRenderer renderer) {
        }
    }
}
