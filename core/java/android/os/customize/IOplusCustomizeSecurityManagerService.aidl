package android.os.customize;

/** @hide */
interface IOplusCustomizeSecurityManagerService {
    oneway void setEmmAdmin(in android.content.ComponentName arg0, boolean arg1);
    List getEmmAdmin();
    boolean setDeviceOwner(in android.content.ComponentName arg0);
    android.content.ComponentName getDeviceOwner();
    void clearDeviceOwner(String arg0);
    void setCustomDevicePolicyEnabled(boolean arg0);
    boolean isCustomDevicePolicyEnabled();
    List getDeviceInfo(in android.content.ComponentName arg0);
    String executeShellToSetIptables(String arg0);
    String getPhoneNumber(int arg0);
    android.os.Bundle getMobileCommSettings(in android.content.ComponentName arg0, String arg1, String arg2);
    void setMobileCommSettings(in android.content.ComponentName arg0, String arg1, in android.os.Bundle arg2);
    android.graphics.Bitmap captureFullScreen();
    boolean setServerType(int arg0);
    int getServerType();
    boolean setDeviceLocked(in android.content.ComponentName arg0);
    boolean setDeviceUnLocked(in android.content.ComponentName arg0);
    boolean needHideKeyguardByMdm();
    boolean enableThirdRecord(boolean arg0);
    boolean isEnableThirdRecord();
    boolean setPasswordDisable(boolean arg0);
    boolean isSetPasswordDisable();
    String[] listIccid();
    String[] listImei();
    void backupAppData(int arg0, String arg1, String arg2, String arg3, int arg4);
    boolean setProfileOwner(in android.content.ComponentName arg0);
    android.content.ComponentName getProfileOwner();
    void clearProfileOwner(in android.content.ComponentName arg0);
    void setOrganizationName(in android.content.ComponentName arg0, in CharSequence arg1);
    CharSequence getOrganizationName(in android.content.ComponentName arg0);
    CharSequence getDeviceOwnerOrganizationName();
    void setVerificationSkip(boolean arg0);
    boolean isVerificationSkip();
    String readMdmLog();
    boolean writeMdmLog(String arg0, String arg1, String arg2);
    boolean clearMdmLog();
    void deleteAppData(boolean arg0, String arg1, String arg2, int arg3);
    void copyFileToAppData(String arg0, String arg1, String arg2, int arg3);
    boolean setAppNetworkState(boolean arg0, String arg1, String arg2, String arg3);
    List getAppNetworkStateList();
    boolean getAppNetworkState(int arg0);
    boolean setAppNetworkStateList(String arg0);
}
