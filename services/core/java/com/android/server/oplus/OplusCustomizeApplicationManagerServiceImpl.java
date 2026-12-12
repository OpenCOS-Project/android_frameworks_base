package com.android.server.oplus;

public class OplusCustomizeApplicationManagerServiceImpl extends android.os.customize.IOplusCustomizeApplicationManagerService.Stub {
    @Override
    public void addAppAlarmWhiteList(java.util.List arg0) {
    }

    @Override
    public void addDisallowedRunningApp(java.util.List arg0) {
    }

    @Override
    public void addPersistentApp(java.util.List arg0, java.lang.String arg1) {
    }

    @Override
    public void addTrustedAppStore(java.lang.String arg0) {
    }

    @Override
    public void addTrustedAppStoreList(java.util.List arg0) {
    }

    @Override
    public void cleanBackgroundProcess() {
    }

    @Override
    public void clearAllTrustedAppStore() {
    }

    @Override
    public void deleteTrustedAppStore(java.lang.String arg0) {
    }

    @Override
    public void enableTrustedAppStore(boolean arg0) {
    }

    @Override
    public boolean forceStopPackage(java.util.List arg0) {
        return false;
    }

    @Override
    public java.util.List getAERDeviceOwnerApp() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getAppAlarmWhiteList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getCameraWhitePkgList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getDisallowedRunningApp() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getPersistentApp() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getSpecificCutoutModeAppList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean getStopLockTaskAvailability() {
        return false;
    }

    @Override
    public java.lang.String getTopAppPackageName() {
        return null;
    }

    @Override
    public java.util.List getTrustedAppStore() {
        return new java.util.ArrayList<>();
    }

    @Override
    public void interceptStopLockTask(boolean arg0) {
    }

    @Override
    public boolean isAllowControlAppRun() {
        return false;
    }

    @Override
    public boolean isAllowTrustedAppStore() {
        return false;
    }

    @Override
    public boolean isTrustedAppStoreEnabled() {
        return false;
    }

    @Override
    public void killApplicationProcess(java.lang.String arg0) {
    }

    @Override
    public boolean removeAllAppAlarmWhiteList() {
        return false;
    }

    @Override
    public boolean removeAppAlarmWhiteList(java.util.List arg0) {
        return false;
    }

    @Override
    public void removeCameraWhitePkgList(java.util.List arg0) {
    }

    @Override
    public void removeDisallowedRunningApp(java.util.List arg0) {
    }

    @Override
    public void removePersistentApp(java.util.List arg0) {
    }

    @Override
    public void setAERDeviceOwnerApp(java.util.List arg0) {
    }

    @Override
    public void setAllowControlAppRun(boolean arg0) {
    }

    @Override
    public void setAllowTrustedAppStore(boolean arg0) {
    }

    @Override
    public void setCameraWhitePkgList(java.util.List arg0) {
    }

    @Override
    public void setSpecificCutoutModeAppList(java.util.List arg0, int arg1) {
    }
}
