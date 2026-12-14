package android.app;

@android.annotation.Hide
public interface IActivityOptionsExt {
    int LAUNCH_SCENARIO_CANVAS = 2;
    int LAUNCH_SCENARIO_DEFAULT = 0;
    int LAUNCH_SCENARIO_FLEXIBLE = 1;
    int LAUNCH_SCENARIO_SUB_DISPLAY = 3;
    default void getData(android.os.Bundle arg0) {
    }
    default int getFlexibleStartReason() {
        return 0;
    }
    default int[] getFlexibleTaskIdList() {
        return null;
    }
    default int getLaunchSourceTaskId() {
        return 0;
    }
    default boolean getLaunchedFromMultiSearch() {
        return false;
    }
    default int getLaunchedInSplitPosition() {
        return 0;
    }
    default int getMultiAppFlags() {
        return 0;
    }
    default java.lang.String getRemoteSecurityToken() {
        return null;
    }
    default int getRemoteTaskFlag() {
        return 0;
    }
    default java.lang.String getRemoteUuid() {
        return null;
    }
    default int getZoomLaunchFlagCookie() {
        return 0;
    }
    default int getZoomLaunchFlags() {
        return 0;
    }
    default boolean isFlexibleSmartAcrossTaskJump(android.app.ActivityOptions arg0) {
        return false;
    }
    default boolean isFlexibleSmartInnerTaskJump(android.app.ActivityOptions arg0) {
        return false;
    }
    default boolean isRPLaunch() {
        return false;
    }
    default void resetLaunchParams(android.app.ActivityOptions arg0) {
    }
    default void saveZoomLaunchFlagCookie(int arg0) {
    }
    default void setData(android.os.Bundle arg0) {
    }
    default void setLaunchSourceTaskId(int arg0) {
    }
    default void setLaunchedFromMultiSearch(boolean arg0) {
    }
    default void setLaunchedInSplitPosition(int arg0) {
    }
    default void setOptionsToIntentExtra(android.os.Bundle arg0, android.os.Bundle arg1) {
    }
    default void setRPLaunch(boolean arg0) {
    }
    default void setRemoteSecurityToken(java.lang.String arg0) {
    }
    default void setRemoteTaskFlag(int arg0) {
    }
    default void setRemoteUuid(java.lang.String arg0) {
    }
    default void setStartRecentReason(android.os.Bundle arg0, android.os.Bundle arg1) {
    }
    default void setZoomLaunchFlags(int arg0) {
    }
}
