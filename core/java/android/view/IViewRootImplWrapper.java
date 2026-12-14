package android.view;

/** @hide */
public interface IViewRootImplWrapper {
    default IViewRootImplExt getExtImpl() {
        return null;
    }

    default void collectRootScrollCaptureTargets(ScrollCaptureSearchResults results) {
    }

    default android.graphics.BLASTBufferQueue getBLASTBufferQueue() {
        return null;
    }

    default String getBasePackageName() {
        return "";
    }

    default Choreographer getChoreographer() {
        return null;
    }

    default android.content.Context getContext() {
        return null;
    }

    default android.os.Handler getHandler() {
        return null;
    }

    default ViewRootImpl.WindowInputEventReceiver getInputEventReceiver() {
        return null;
    }

    default android.window.ActivityWindowInfo getLastReportedActivityWindowInfo() {
        return null;
    }

    default android.util.MergedConfiguration getLastReportedMergedConfiguration() {
        return null;
    }

    default int getLastReportedOverrideSwdpRaw() {
        return 0;
    }

    default Thread getMainThread() {
        return null;
    }

    default WindowRelayoutResult getRelayoutResult() {
        return null;
    }

    default java.util.ArrayList<ViewRootImpl.SurfaceChangedCallback> getSurfaceChangedCallbacks() {
        return new java.util.ArrayList<>();
    }

    default SurfaceControl getSurfaceControl() {
        return null;
    }

    default SurfaceControl.Transaction getSurfaceControlTransaction() {
        return null;
    }

    default SurfaceControl getSurfaceViewBoundsLayer() {
        return null;
    }

    default int getTraversalBarrier() {
        return 0;
    }

    default Choreographer.VsyncCallback getTraversalCallback() {
        return null;
    }

    default boolean getTraversalScheduled() {
        return false;
    }

    default boolean getUnbufferedInputDispatch() {
        return false;
    }

    default WindowManager.LayoutParams getWindowAttributes() {
        return new WindowManager.LayoutParams();
    }

    default boolean isRemoved() {
        return false;
    }

    default void notifyRendererOfFramePending() {
    }

    default void pokeDrawLockIfNeeded() {
    }

    default void pushStagingAndDrawForAnimator(long frameTimeNanos) {
    }

    default void scheduleConsumeBatchedInput() {
    }

    default void scheduleTraversals() {
    }

    default void setHdrAnimateEnable(boolean enabled) {
    }

    default void setTraversalBarrier(int barrier) {
    }

    default void setTraversalScheduled(boolean enabled) {
    }

    default void unscheduleTraversals() {
    }
}
