package com.android.server.oplus;

public class OplusCustomizeSettingsManagerServiceImpl extends android.os.customize.IOplusCustomizeSettingsManagerService.Stub {
    @Override
    public void addManageNotificationToWhiteList(java.util.List arg0) {
    }

    @Override
    public void deleteManageNotificationFromWhiteList() {
    }

    @Override
    public long getAutoScreenOffTime(android.content.ComponentName arg0) {
        return 0L;
    }

    @Override
    public java.util.List getManageNotificationWhiteList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getRomVersion(android.content.ComponentName arg0) {
        return null;
    }

    @Override
    public boolean getTopWatermark() {
        return false;
    }

    @Override
    public boolean isBackupRestoreDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isDeveloperOptionsDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isProtectEyesOn(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isRestoreFactoryDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isSIMLockDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isScreenOffTimeSetByPolicy(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isSearchIndexDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isTimeAndDateSetDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public void removeManageNotificationFromWhiteList(java.util.List arg0) {
    }

    @Override
    public boolean setAutoScreenOffTime(android.content.ComponentName arg0, long arg1) {
        return false;
    }

    @Override
    public boolean setBackupRestoreDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setDevelopmentOptionsDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setInterceptAllNotifications(boolean arg0) {
        return false;
    }

    @Override
    public boolean setInterceptNonSystemNotifications(boolean arg0) {
        return false;
    }

    @Override
    public boolean setRestoreFactoryDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setSIMLockDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setSearchIndexDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setTimeAndDateSetDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public void setTopWatermarkDisable() {
    }

    @Override
    public void setTopWatermarkEnable(java.lang.String arg0) {
    }

    @Override
    public boolean shouldInterceptAllNotifications() {
        return false;
    }

    @Override
    public boolean shouldInterceptNonSystemNotifications() {
        return false;
    }

    @Override
    public void storeLastManualScreenOffTimeout(android.content.ComponentName arg0, int arg1) {
    }

    @Override
    public boolean turnOnProtectEyes(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }
}
