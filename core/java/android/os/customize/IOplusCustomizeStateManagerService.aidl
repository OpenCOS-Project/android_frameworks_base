package android.os.customize;

/** @hide */
interface IOplusCustomizeStateManagerService {
    List getAppRuntimeExceptionInfo();
    List getRunningApplication();
    String[] getDeviceState();
    boolean getSystemIntegrity();
    void setScreenOnStatus(boolean arg0);
    boolean getScreenOnStatus();
    void setAllowedNotificationListenerAccessList(in List arg0);
    List getAllowedNotificationListenerAccessList();
    void setAllowedGetUsageStatusList(in List arg0);
    List getAllowedGetUsageStatusList();
    void setAllowedAllFilesAccessList(in List arg0);
    List getAllowedAllFilesAccessList();
    void setExtStorageMode(String arg0, String arg1, int arg2, boolean arg3);
    int getExtStorageMode(String arg0);
}
