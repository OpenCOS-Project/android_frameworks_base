package com.android.server.oplus;

public class OplusCustomizeVpnManagerServiceImpl extends android.os.customize.IOplusCustomizeVpnManagerService.Stub {
    @Override
    public boolean deleteVpnProfile(android.content.ComponentName arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public int disestablishVpnConnection(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public java.lang.String getAlwaysOnVpnPackage(android.content.ComponentName arg0) {
        return null;
    }

    @Override
    public boolean getVpnAlwaysOnPersis(java.lang.String arg0) {
        return false;
    }

    @Override
    public java.util.List getVpnList(android.content.ComponentName arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getVpnServiceState() {
        return 0;
    }

    @Override
    public boolean isVpnDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public void killVpnConnection() {
    }

    @Override
    public boolean setAlwaysOnVpnPackage(android.content.ComponentName arg0, java.lang.String arg1, boolean arg2) {
        return false;
    }

    @Override
    public void setVpnAlwaysOnPersis(boolean arg0) {
    }

    @Override
    public void setVpnDisabled(android.content.ComponentName arg0, boolean arg1) {
    }
}
