package android.app;

@android.annotation.Hide
public interface IOplusCompactWindowAppManager extends android.common.IOplusCommonFeature {
    android.app.IOplusCompactWindowAppManager DEFAULT = null;
    int DEFAULT_COMPACT_ROTATION = -1;
    default boolean blockOrientationSensorEventInCompactWindowMode(android.content.Context arg0, int arg1, java.lang.String arg2) {
        return false;
    }
    default boolean canOverrideConfig(android.content.res.Configuration arg0, android.content.res.Configuration arg1) {
        return false;
    }
    default android.view.DisplayAdjustments getCompactWindowDisplayAdjustment(android.content.res.Resources arg0) {
        return null;
    }
    default android.util.DisplayMetrics getCompactWindowMetrics(android.content.res.ResourcesImpl arg0, android.util.DisplayMetrics arg1) {
        return null;
    }
    default int getCompactWindowRotation(android.content.res.Resources arg0) {
        return 0;
    }
    default android.common.IOplusCommonFeature getDefault() {
        return null;
    }
    default int getDeviceState() {
        return 0;
    }
    default android.common.OplusFeatureList.OplusIndex index() {
        return null;
    }
    default void initCompactApplicationInfo(android.content.pm.ApplicationInfo arg0) {
    }
    default void registerDeviceStateCallBack(android.content.pm.ApplicationInfo arg0, android.content.Context arg1) {
    }
    default void setCompactWindowDisplayAdjustment(android.content.res.ResourcesImpl arg0, android.content.res.Configuration arg1, android.content.res.Configuration arg2) {
    }
    default void setDeviceState(android.hardware.devicestate.DeviceState arg0) {
    }
    default void updateAppBoundsForComapctWindowIfNeed(android.content.res.Configuration arg0, android.util.DisplayMetrics arg1, boolean arg2) {
    }
    default void updateCompactWindowConfigToApplicationResourcesImpl(android.content.res.Configuration arg0, android.content.res.ResourcesImpl arg1) {
    }
    default void updateCustomDarkModeForWechat(android.content.res.Configuration arg0, android.content.res.Configuration arg1, android.content.res.ResourcesImpl arg2, java.lang.String arg3) {
    }
    default void updateFoldStateForApplication() {
    }
}
