package android.view;

@android.annotation.Hide
public interface IDisplayExt {
    default android.view.DisplayAdjustments getCompactWindowDisplayAdjustment(android.content.res.Resources arg0) {
        return null;
    }
    default int getCompactWindowRotation(android.content.res.Resources arg0) {
        return 0;
    }
    default android.view.DisplayAdjustments getDisplayAdjustmentForCompactWindow(android.content.res.Resources arg0, android.view.DisplayAdjustments arg1) {
        return null;
    }
    default boolean isUltraHdrSupport() {
        return false;
    }
    default void modifyMaxBoundsIfNeed(android.graphics.Rect arg0, android.content.res.Configuration arg1) {
    }
    default boolean supportDisplayCompat() {
        return false;
    }
    default void updateCompatRealSize(android.view.DisplayInfo arg0, android.content.res.CompatibilityInfo arg1, android.graphics.Point arg2) {
    }
}
