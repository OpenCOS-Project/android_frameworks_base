package android.view;

@android.annotation.Hide
public interface IDisplayInfoExt {
    default void modifyMaxBoundsIfNeed(android.graphics.Rect arg0, android.content.res.Configuration arg1) {
    }
    default void overrideDisplayMetricsIfNeed(android.util.DisplayMetrics arg0) {
    }
    default void overrideDisplayMetricsIfNeed(android.util.DisplayMetrics arg0, android.content.res.Configuration arg1, int arg2, float arg3, float arg4) {
    }
    default boolean supportDisplayCompat() {
        return false;
    }
}
