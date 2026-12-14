package android.content.res;

interface ICompatibilityInfoExt {
    default void applyToConfiguration(android.content.res.Configuration arg0, android.content.res.CompatibilityInfo arg1, int arg2) {
    }
    default boolean enableOverrideScaling(android.content.pm.ApplicationInfo arg0) {
        return false;
    }
    default int getCompatDensity(android.content.pm.ApplicationInfo arg0, int arg1) {
        return 0;
    }
    default boolean hasOverrideScaling(int arg0) {
        return false;
    }
    default void overrideDisplayMetricsIfNeed(android.util.DisplayMetrics arg0, android.content.res.CompatibilityInfo arg1, int arg2) {
    }
    default int updateCompatFlagsIfNeed(android.content.pm.ApplicationInfo arg0, int arg1) {
        return 0;
    }
}
