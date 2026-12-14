package android.view;

@android.annotation.Hide
public interface ISurfaceViewExt {
    default void addExcludeLayersIfNeed(android.view.ViewRootImpl arg0, android.view.SurfaceControl arg1) {
    }
    default boolean isShowSurfaceCornerRadius() {
        return false;
    }
    default void onDrawFinishedWithSync(android.window.SurfaceSyncGroup arg0, android.graphics.BLASTBufferQueue arg1) {
    }
    default void removeExcludeLayersIfNeed(android.view.ViewRootImpl arg0, android.view.SurfaceControl arg1) {
    }
    default void setExcludeSnapshot(boolean arg0) {
    }
    default void setShowSurfaceCornerRadius(boolean arg0) {
    }
    default boolean shouldApplyDirectly() {
        return false;
    }
    default boolean shouldDelaySync() {
        return false;
    }
}
