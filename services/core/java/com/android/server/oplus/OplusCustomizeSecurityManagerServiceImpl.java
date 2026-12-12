package com.android.server.oplus;

public class OplusCustomizeSecurityManagerServiceImpl extends android.os.customize.IOplusCustomizeSecurityManagerService.Stub {
    @Override
    public void backupAppData(int arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, int arg4) {
    }

    @Override
    public android.graphics.Bitmap captureFullScreen() {
        return null;
    }

    @Override
    public void clearDeviceOwner(java.lang.String arg0) {
    }

    @Override
    public boolean clearMdmLog() {
        return false;
    }

    @Override
    public void clearProfileOwner(android.content.ComponentName arg0) {
    }

    @Override
    public void copyFileToAppData(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
    }

    @Override
    public void deleteAppData(boolean arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
    }

    @Override
    public boolean enableThirdRecord(boolean arg0) {
        return false;
    }

    @Override
    public java.lang.String executeShellToSetIptables(java.lang.String arg0) {
        return null;
    }

    @Override
    public boolean getAppNetworkState(int arg0) {
        return false;
    }

    @Override
    public java.util.List getAppNetworkStateList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getDeviceInfo(android.content.ComponentName arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.content.ComponentName getDeviceOwner() {
        return null;
    }

    @Override
    public java.lang.CharSequence getDeviceOwnerOrganizationName() {
        return null;
    }

    @Override
    public java.util.List getEmmAdmin() {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.os.Bundle getMobileCommSettings(android.content.ComponentName arg0, java.lang.String arg1, java.lang.String arg2) {
        return new android.os.Bundle();
    }

    @Override
    public java.lang.CharSequence getOrganizationName(android.content.ComponentName arg0) {
        return null;
    }

    @Override
    public java.lang.String getPhoneNumber(int arg0) {
        return null;
    }

    @Override
    public android.content.ComponentName getProfileOwner() {
        return null;
    }

    @Override
    public int getServerType() {
        return 0;
    }

    @Override
    public boolean isCustomDevicePolicyEnabled() {
        return false;
    }

    @Override
    public boolean isEnableThirdRecord() {
        return false;
    }

    @Override
    public boolean isSetPasswordDisable() {
        return false;
    }

    @Override
    public boolean isVerificationSkip() {
        return false;
    }

    @Override
    public java.lang.String[] listIccid() {
        return new java.lang.String[0];
    }

    @Override
    public java.lang.String[] listImei() {
        return new java.lang.String[0];
    }

    @Override
    public boolean needHideKeyguardByMdm() {
        return false;
    }

    @Override
    public java.lang.String readMdmLog() {
        return null;
    }

    @Override
    public boolean setAppNetworkState(boolean arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        return false;
    }

    @Override
    public boolean setAppNetworkStateList(java.lang.String arg0) {
        return false;
    }

    @Override
    public void setCustomDevicePolicyEnabled(boolean arg0) {
    }

    @Override
    public boolean setDeviceLocked(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean setDeviceOwner(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean setDeviceUnLocked(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public void setEmmAdmin(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setMobileCommSettings(android.content.ComponentName arg0, java.lang.String arg1, android.os.Bundle arg2) {
    }

    @Override
    public void setOrganizationName(android.content.ComponentName arg0, java.lang.CharSequence arg1) {
    }

    @Override
    public boolean setPasswordDisable(boolean arg0) {
        return false;
    }

    @Override
    public boolean setProfileOwner(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean setServerType(int arg0) {
        return false;
    }

    @Override
    public void setVerificationSkip(boolean arg0) {
    }

    @Override
    public boolean writeMdmLog(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        return false;
    }
}
