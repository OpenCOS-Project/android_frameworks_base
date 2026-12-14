package android.os;

@android.annotation.Hide
public interface IZygoteProcessExt {
    default void addArgsInStartViaZygote(java.lang.String arg0, java.util.ArrayList arg1) {
    }
    default void clearOcompLaunchMap() {
    }
    default long getThresholdVCFromList(java.lang.String arg0) {
        return 0L;
    }
    default boolean isInOcompWhiteList(java.lang.String arg0) {
        return false;
    }
    default boolean isInZygoteCWhiteList(java.lang.String arg0) {
        return false;
    }
    default boolean isLightOsUsapSwitch() {
        return false;
    }
    default boolean isOcompSupportedABI(java.lang.String arg0) {
        return false;
    }
    default boolean isZygoteCEnable() {
        return false;
    }
    default boolean isZygoteOcompEnable() {
        return false;
    }
    default void onAppCrashed(android.content.Context arg0, java.lang.String arg1, long arg2) {
    }
    default void setBase(java.lang.Object arg0) {
    }
    default boolean shouldAllowUSAP() {
        return false;
    }
    default boolean shouldAttemptApp32Boost(int arg0, int arg1) {
        return false;
    }
    default boolean shouldAttemptZygoteC(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }
    default boolean shouldAttemptZygoteOcomp(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }
    default void updateOcompLaunchMap(java.util.List arg0) {
    }
    default void updateOcompLaunchMap(java.util.List arg0, boolean arg1) {
    }
    default void updateZygoteCLaunchMap(java.util.List arg0, boolean arg1) {
    }
    default void updateZygoteOcompDisabledByConfig(boolean arg0) {
    }
}
