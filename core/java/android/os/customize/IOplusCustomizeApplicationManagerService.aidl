package android.os.customize;

/** @hide */
interface IOplusCustomizeApplicationManagerService {
    boolean forceStopPackage(in List arg0);
    String getTopAppPackageName();
    void killApplicationProcess(String arg0);
    void cleanBackgroundProcess();
    void addDisallowedRunningApp(in List arg0);
    void removeDisallowedRunningApp(in List arg0);
    List getDisallowedRunningApp();
    void addTrustedAppStore(String arg0);
    void deleteTrustedAppStore(String arg0);
    void enableTrustedAppStore(boolean arg0);
    boolean isTrustedAppStoreEnabled();
    List getTrustedAppStore();
    void setAllowTrustedAppStore(boolean arg0);
    boolean isAllowTrustedAppStore();
    void addTrustedAppStoreList(in List arg0);
    void clearAllTrustedAppStore();
    void addAppAlarmWhiteList(in List arg0);
    List getAppAlarmWhiteList();
    boolean removeAppAlarmWhiteList(in List arg0);
    boolean removeAllAppAlarmWhiteList();
    void setAllowControlAppRun(boolean arg0);
    boolean isAllowControlAppRun();
    void addPersistentApp(in List arg0, String arg1);
    void removePersistentApp(in List arg0);
    List getPersistentApp();
    List getSpecificCutoutModeAppList(int arg0);
    void setSpecificCutoutModeAppList(in List arg0, int arg1);
    void interceptStopLockTask(boolean arg0);
    boolean getStopLockTaskAvailability();
    void setAERDeviceOwnerApp(in List arg0);
    List getAERDeviceOwnerApp();
    void setCameraWhitePkgList(in List arg0);
    List getCameraWhitePkgList();
    void removeCameraWhitePkgList(in List arg0);
}
