package android.app;

/** @hide */
interface IOplusNotificationManager {
    boolean shouldInterceptSound(String arg0, int arg1);
    boolean shouldKeepAlive(String arg0, int arg1);
    int getNavigationMode(String arg0, int arg1);
    boolean isDriveNavigationMode(String arg0, int arg1);
    boolean isNavigationMode(int arg0);
    String[] getEnableNavigationApps(int arg0);
    boolean isSuppressedByDriveMode(int arg0);
    void setSuppressedByDriveMode(boolean arg0, int arg1);
    String getStdid(String arg0, int arg1, String arg2);
    void clearStdid(String arg0, int arg1, String arg2);
    void setBadgeOption(String arg0, int arg1, int arg2);
    int getBadgeOption(String arg0, int arg1);
    boolean isNumbadgeSupport(String arg0, int arg1);
    void setNumbadgeSupport(String arg0, int arg1, boolean arg2);
    int getStowOption(String arg0, int arg1);
    void setStowOption(String arg0, int arg1, int arg2);
    boolean checkGetStdid(String arg0, int arg1, String arg2);
    void setAppBanner(String arg0, int arg1, boolean arg2);
    boolean getAppBanner(String arg0, int arg1);
    int getAppVisibility(String arg0, int arg1);
    void setAppVisibility(String arg0, int arg1, int arg2);
    void setAppRingtonePermission(String arg0, int arg1, boolean arg2);
    boolean isAppRingtonePermissionGranted(String arg0, int arg1);
    void setAppVibrationPermission(String arg0, int arg1, boolean arg2);
    boolean isAppVibrationPermissionGranted(String arg0, int arg1);
    boolean canModifyNotificationPermission(String arg0, int arg1);
    String getDynamicRingtone(String arg0, String arg1);
    String getOpenid(String arg0, int arg1, String arg2);
    void clearOpenid(String arg0, int arg1, String arg2);
    boolean checkGetOpenid(String arg0, int arg1, String arg2);
    Map getAllAppsNotificationPermissions();
    void checkDriveMode(boolean arg0, int arg1, int arg2);
    void setNotificationListenerAccessGranted(in android.content.ComponentName arg0, boolean arg1, boolean arg2);
    void setZenMode(int arg0, in android.net.Uri arg1, String arg2);
    void setStowOptionWithId(String arg0, int arg1, int arg2, String arg3);
    boolean updateNotificationAction(String arg0, int arg1, in android.os.Bundle arg2);
    List getAllowedNotificationAssistantList();
}
