package com.android.server.oplus;

public class OplusCustomizeStateManagerServiceImpl extends android.os.customize.IOplusCustomizeStateManagerService.Stub {
    @Override
    public java.util.List getAllowedAllFilesAccessList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getAllowedGetUsageStatusList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getAllowedNotificationListenerAccessList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getAppRuntimeExceptionInfo() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String[] getDeviceState() {
        return new java.lang.String[0];
    }

    @Override
    public int getExtStorageMode(java.lang.String arg0) {
        return 0;
    }

    @Override
    public java.util.List getRunningApplication() {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean getScreenOnStatus() {
        return false;
    }

    @Override
    public boolean getSystemIntegrity() {
        return false;
    }

    @Override
    public void setAllowedAllFilesAccessList(java.util.List arg0) {
    }

    @Override
    public void setAllowedGetUsageStatusList(java.util.List arg0) {
    }

    @Override
    public void setAllowedNotificationListenerAccessList(java.util.List arg0) {
    }

    @Override
    public void setExtStorageMode(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3) {
    }

    @Override
    public void setScreenOnStatus(boolean arg0) {
    }
}
