package android.os.customize;

/** @hide */
interface IOplusCustomizeVpnManagerService {
    int getVpnServiceState();
    List getVpnList(in android.content.ComponentName arg0);
    boolean deleteVpnProfile(in android.content.ComponentName arg0, String arg1);
    int disestablishVpnConnection(in android.content.ComponentName arg0);
    void setVpnDisabled(in android.content.ComponentName arg0, boolean arg1);
    boolean isVpnDisabled(in android.content.ComponentName arg0);
    boolean setAlwaysOnVpnPackage(in android.content.ComponentName arg0, String arg1, boolean arg2);
    String getAlwaysOnVpnPackage(in android.content.ComponentName arg0);
    void setVpnAlwaysOnPersis(boolean arg0);
    boolean getVpnAlwaysOnPersis(String arg0);
    void killVpnConnection();
}
