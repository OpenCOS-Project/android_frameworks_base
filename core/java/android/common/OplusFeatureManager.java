package android.common;

@android.annotation.Hide
public final class OplusFeatureManager {
    private OplusFeatureManager() {}

    public static boolean isSupport(IOplusCommonFeature feature) {
        return feature != null && OplusFeatureCache.get(feature) != null;
    }

    public static IOplusCommonFeature getTraceMonitor(IOplusCommonFeature feature) {
        return feature;
    }
}
