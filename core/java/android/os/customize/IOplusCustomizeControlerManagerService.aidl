package android.os.customize;

/** @hide */
interface IOplusCustomizeControlerManagerService {
    void shutdownDevice();
    void rebootDevice();
    void wipeDeviceData();
    void installSystemUpdate(String arg0);
    boolean formatSDCard(String arg0);
    void enableAccessibilityService(in android.content.ComponentName arg0);
    void disableAccessibilityService(in android.content.ComponentName arg0);
    boolean isAccessibilityServiceEnabled();
    List getAccessibilityService();
    String getEnabledAccessibilityServicesName();
    void addAccessibilityServiceToWhiteList(in List arg0);
    void removeAccessibilityServiceFromWhiteList(in List arg0);
    List getAccessibilityServiceWhiteList();
    void deleteAccessibilityServiceWhiteList();
    boolean setDisableKeyguardForgetPassword(boolean arg0);
    boolean isDisableKeyguardForgetPassword();
    void setDisabledKeyguardPolicy(boolean arg0, String arg1);
    boolean isDisabledKeyguardPolicy(String arg0);
    void setAirplaneMode(in android.content.ComponentName arg0, boolean arg1);
    boolean getAirplaneMode(in android.content.ComponentName arg0);
    boolean setSysTime(in android.content.ComponentName arg0, long arg1);
    void setCustomSettingsMenu(in android.content.ComponentName arg0, in List arg1);
    void setMaxDelayTimeForCustomizeRebootanim(int arg0);
    void setCustomAnimationPath(String arg0);
    String getCustomAnimationPath();
    void setCustomSoundPath(String arg0);
    String getCustomSoundPath();
}
