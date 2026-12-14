package android.app;

@android.annotation.Hide
public interface IAppOpsManagerExt {
    int[] sCustomOpToSwitch = {10001, 10002, 10003};
    int[] sCustomRuntimeOps = {10001, 10002, 10003};
    String[] sCustomOpToString = {
            "android:get_installed_apps", "android:direction_sensors",
            "android:background_start_activity"
    };
    String[] sCustomOpNames = {
            "GET_INSTALLED_APPS", "DIRECTION_SENSORS", "BACKGROUND_START_ACTIVITY"
    };
    String[] sCustomOpPerms = {"com.android.permission.GET_INSTALLED_APPS", null, null};
    String[] sCustomOpRestrictions = new String[3];
    AppOpsManager.RestrictionBypass[] sCustomOpAllowSystemRestrictionBypass =
            new AppOpsManager.RestrictionBypass[3];
    int[] sCustomOpDefaultMode = {3, 3, 3};
    boolean[] sCustomOpDisableReset = new boolean[3];
    java.util.HashMap<String, Integer> sCustomOpStrToOp = new java.util.HashMap<>(java.util.Map.of(
            sCustomOpToString[0], sCustomOpToSwitch[0],
            sCustomOpToString[1], sCustomOpToSwitch[1],
            sCustomOpToString[2], sCustomOpToSwitch[2]));
}
