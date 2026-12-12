package android.os.customize;

/** @hide */
interface IOplusCustomizeSettingsManagerService {
    oneway boolean turnOnProtectEyes(in android.content.ComponentName arg0, boolean arg1);
    boolean isProtectEyesOn(in android.content.ComponentName arg0);
    boolean setSIMLockDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isSIMLockDisabled(in android.content.ComponentName arg0);
    void setTopWatermarkEnable(String arg0);
    void setTopWatermarkDisable();
    boolean getTopWatermark();
    boolean setBackupRestoreDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isBackupRestoreDisabled(in android.content.ComponentName arg0);
    boolean setAutoScreenOffTime(in android.content.ComponentName arg0, long arg1);
    long getAutoScreenOffTime(in android.content.ComponentName arg0);
    boolean isScreenOffTimeSetByPolicy(in android.content.ComponentName arg0);
    void storeLastManualScreenOffTimeout(in android.content.ComponentName arg0, int arg1);
    boolean setSearchIndexDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isSearchIndexDisabled(in android.content.ComponentName arg0);
    String getRomVersion(in android.content.ComponentName arg0);
    boolean setRestoreFactoryDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isRestoreFactoryDisabled(in android.content.ComponentName arg0);
    boolean setDevelopmentOptionsDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isDeveloperOptionsDisabled(in android.content.ComponentName arg0);
    boolean setTimeAndDateSetDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isTimeAndDateSetDisabled(in android.content.ComponentName arg0);
    boolean setInterceptAllNotifications(boolean arg0);
    boolean shouldInterceptAllNotifications();
    boolean setInterceptNonSystemNotifications(boolean arg0);
    boolean shouldInterceptNonSystemNotifications();
    void addManageNotificationToWhiteList(in List arg0);
    void removeManageNotificationFromWhiteList(in List arg0);
    List getManageNotificationWhiteList();
    void deleteManageNotificationFromWhiteList();
}
