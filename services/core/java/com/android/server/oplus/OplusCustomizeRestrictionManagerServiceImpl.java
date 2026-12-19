package com.android.server.oplus;

public class OplusCustomizeRestrictionManagerServiceImpl extends android.os.customize.IOplusCustomizeRestrictionManagerService.Stub {
    @Override
    public void addAppInstallPackageBlacklist(int arg0, java.util.List arg1) {
    }

    @Override
    public void addAppInstallPackageWhitelist(int arg0, java.util.List arg1) {
    }

    @Override
    public boolean addDisallowedClearDataCacheApps(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean allowWifiCellularNetwork(android.content.ComponentName arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void applyQSRestriction(java.lang.String arg0, int arg1) {
    }

    @Override
    public void disableQSRestriction(java.lang.String arg0, int arg1) {
    }

    @Override
    public boolean disableWifiSar() {
        return false;
    }

    @Override
    public int getAirplanePolices(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public java.util.List getAppInstallPackageList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getAppInstallRestrictionPolicies() {
        return 0;
    }

    @Override
    public java.util.List getAppUninstallationPackageList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getAppUninstallationPolicies() {
        return 0;
    }

    @Override
    public java.util.List getApplicationDisabledInLauncherOrRecentTask(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getBluetoothDisabledProfiles() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getCameraPolicies() {
        return 0;
    }

    @Override
    public boolean getClipboardStatus() {
        return false;
    }

    @Override
    public int getDefaultDataCard(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public java.util.List getDisallowedClearDataCacheApps() {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean getFileSharedDisabled() {
        return false;
    }

    @Override
    public boolean getForbidRecordScreenState() {
        return false;
    }

    @Override
    public int getGpsPolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public java.lang.String getLocalBluetoothAddress() {
        return null;
    }

    @Override
    public java.lang.String getLocalBtRandomAddress() {
        return null;
    }

    @Override
    public int getMobileDataMode(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public int getNfcPolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public long getPasswordExpirationTimeout(android.content.ComponentName arg0) {
        return 0L;
    }

    @Override
    public int getPasswordNumSequenceMaxLength() {
        return 0;
    }

    @Override
    public int getPasswordRepeatMaxLength() {
        return 0;
    }

    @Override
    public boolean getPowerDisable() {
        return false;
    }

    @Override
    public boolean getQSRestrictionState(java.lang.String arg0, int arg1) {
        return false;
    }

    @Override
    public int getQSRestrictionValue(java.lang.String arg0) {
        return 0;
    }

    @Override
    public long getRequiredStrongAuthTime(android.content.ComponentName arg0) {
        return 0L;
    }

    @Override
    public int getSideBarPolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public int getSlot1DataConnectivityDisabled(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public int getSlot2DataConnectivityDisabled(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public boolean getSplitScreenDisable(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public int getSystemUpdatePolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public int getTorchPolicies() {
        return 0;
    }

    @Override
    public int getUnlockByFacePolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public int getUnlockByFingerprintPolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public int getUserPasswordPolicies(android.content.ComponentName arg0) {
        return 3;
    }

    @Override
    public int getWifiAssistantPolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public float getWifiSarPwrDbm() {
        return 0f;
    }

    @Override
    public float getWifiSarPwrMw() {
        return 0f;
    }

    @Override
    public java.util.List getWlanAllowListWithoutScanLimit(android.content.ComponentName arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean isAdbDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isAndroidAnimationDisabled() {
        return false;
    }

    @Override
    public boolean isAndroidBeamDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isAppInCustomVoipRecordList(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isAppLockDisabled() {
        return false;
    }

    @Override
    public boolean isBackButtonDisabled() {
        return false;
    }

    @Override
    public boolean isBiometricDisabled() {
        return false;
    }

    @Override
    public boolean isBluetoothConnectableDisabled() {
        return false;
    }

    @Override
    public boolean isBluetoothDataTransferDisabled() {
        return false;
    }

    @Override
    public boolean isBluetoothDisabled() {
        return false;
    }

    @Override
    public boolean isBluetoothEnabled() {
        return false;
    }

    @Override
    public boolean isBluetoothOutGoingCallDisabled() {
        return false;
    }

    @Override
    public boolean isBluetoothPairingDisabled() {
        return false;
    }

    @Override
    public boolean isBluetoothRandomEnabled() {
        return false;
    }

    @Override
    public boolean isBluetoothTetheringDisabled() {
        return false;
    }

    @Override
    public boolean isChangePictorialDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isChangeWallpaperDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isCustomizeDozeModeDisabled() {
        return false;
    }

    @Override
    public boolean isDataRoamingDisabled() {
        return false;
    }

    @Override
    public boolean isDataSyncDisabled() {
        return false;
    }

    @Override
    public boolean isDiscoverableDisabled() {
        return false;
    }

    @Override
    public boolean isEchoPasswordDisabled() {
        return false;
    }

    @Override
    public boolean isExternalStorageDisabled() {
        return false;
    }

    @Override
    public boolean isFindMyPhoneDisabled() {
        return false;
    }

    @Override
    public boolean isFloatTaskDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isHomeButtonDisabled() {
        return false;
    }

    @Override
    public boolean isLanguageChangeDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isLimitedDiscoverableDisabled() {
        return false;
    }

    @Override
    public boolean isLocationBluetoothScanningDisabled() {
        return false;
    }

    @Override
    public boolean isLongPressLauncherDisabled() {
        return false;
    }

    @Override
    public boolean isLongPressVolumeUpDisabled() {
        return false;
    }

    @Override
    public boolean isMmsDisabled() {
        return false;
    }

    @Override
    public boolean isMmsSendReceiveDisabled() {
        return false;
    }

    @Override
    public boolean isMultiAppSupport() {
        return false;
    }

    @Override
    public boolean isNFCDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isNFCTurnOn(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isNavigationBarDisabled() {
        return false;
    }

    @Override
    public boolean isNavigationModeRevertible() {
        return false;
    }

    @Override
    public boolean isPowerSavingModeDisabled() {
        return false;
    }

    @Override
    public boolean isPrivateSafeDisabled() {
        return false;
    }

    @Override
    public boolean isSafeModeDisabled() {
        return false;
    }

    @Override
    public boolean isSettingsApplicationDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isSleepByPowerButtonDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isSleepStandbyOptimizationDisabled() {
        return false;
    }

    @Override
    public boolean isSmsReceiveDisabled() {
        return false;
    }

    @Override
    public boolean isSmsSendDisabled() {
        return false;
    }

    @Override
    public boolean isSuperPowerSavingModeDisabled() {
        return false;
    }

    @Override
    public boolean isSwipeUpUnlockDisabled() {
        return false;
    }

    @Override
    public boolean isTaskButtonDisabled() {
        return false;
    }

    @Override
    public boolean isUSBDataDisabled() {
        return false;
    }

    @Override
    public boolean isUSBFileTransferDisabled() {
        return false;
    }

    @Override
    public boolean isUSBOtgDisabled() {
        return false;
    }

    @Override
    public boolean isUnknownSourceAppInstallDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isUnlockByFaceDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isUnlockByFingerprintDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isUsbDebugSwitchDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isUsbTetheringDisabled() {
        return false;
    }

    @Override
    public boolean isVoiceDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isVoiceIncomingDisabled(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public boolean isVoiceOutgoingDisabled(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public boolean isWifiDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isWifiOpen(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isWifiRandomMacForceDisable(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public void openCloseNFC(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean removeDisallowedClearDataCacheApps(java.util.List arg0) {
        return false;
    }

    @Override
    public void setAdbDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean setAirplanePolices(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public boolean setAndroidAnimationDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setAndroidBeamDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public void setAppInstallRestrictionPolicies(int arg0) {
    }

    @Override
    public void setAppLockDisabled(boolean arg0) {
    }

    @Override
    public void setAppUninstallationPolicies(int arg0, java.util.List arg1) {
    }

    @Override
    public void setApplicationDisabledInLauncherOrRecentTask(java.util.List arg0, int arg1) {
    }

    @Override
    public void setBackButtonDisabled(boolean arg0) {
    }

    @Override
    public void setBiometricDisabled(boolean arg0) {
    }

    @Override
    public boolean setBluetoothConnectableDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setBluetoothDataTransferDisable(boolean arg0) {
        return false;
    }

    @Override
    public void setBluetoothDisabled(boolean arg0) {
    }

    @Override
    public boolean setBluetoothDisabledProfiles(java.util.List arg0) {
        return false;
    }

    @Override
    public void setBluetoothEnabled(boolean arg0) {
    }

    @Override
    public boolean setBluetoothOutGoingCallDisable(boolean arg0) {
        return false;
    }

    @Override
    public boolean setBluetoothPairingDisable(boolean arg0) {
        return false;
    }

    @Override
    public boolean setBluetoothRandomEnabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setBluetoothTetheringDisable(boolean arg0) {
        return false;
    }

    @Override
    public boolean setCameraPolicies(int arg0) {
        return false;
    }

    @Override
    public void setChangePictorialDisable(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setChangeWallpaperDisable(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setClipboardEnabled(boolean arg0) {
    }

    @Override
    public boolean setCustomizeDozeModeDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setDataRoamingDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setDataSyncDisabled(boolean arg0) {
        return false;
    }

    @Override
    public android.os.Bundle setDefaultDataCard(android.content.ComponentName arg0, int arg1) {
        return new android.os.Bundle();
    }

    @Override
    public boolean setDiscoverableDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setEchoPasswordDisabled(boolean arg0) {
        return false;
    }

    @Override
    public void setExternalStorageDisabled(boolean arg0) {
    }

    @Override
    public boolean setFileSharedDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setFindMyPhoneDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setFloatTaskDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setGpsPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void setHomeButtonDisabled(boolean arg0) {
    }

    @Override
    public void setLanguageChangeDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean setLimitedDiscoverableDisable(boolean arg0) {
        return false;
    }

    @Override
    public boolean setLocationBluetoothScanningDisabled(boolean arg0) {
        return false;
    }

    @Override
    public void setLongPressLauncherDisabled(boolean arg0) {
    }

    @Override
    public void setLongPressVolumeUpDisabled(boolean arg0) {
    }

    @Override
    public void setMmsDisabled(boolean arg0) {
    }

    @Override
    public void setMobileDataMode(android.content.ComponentName arg0, int arg1) {
    }

    @Override
    public void setMultiAppSupport(boolean arg0) {
    }

    @Override
    public void setNFCDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setNavigationBarDisabled(boolean arg0) {
    }

    @Override
    public boolean setNavigationMode(int arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setNfcPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void setPasswordExpirationTimeout(android.content.ComponentName arg0, long arg1) {
    }

    @Override
    public boolean setPasswordNumSequenceMaxLength(int arg0) {
        return false;
    }

    @Override
    public boolean setPasswordRepeatMaxLength(int arg0) {
        return false;
    }

    @Override
    public void setPowerDisable(boolean arg0) {
    }

    @Override
    public void setPowerSavingModeDisabled(boolean arg0) {
    }

    @Override
    public boolean setPrivateSafeDisabled(boolean arg0) {
        return false;
    }

    @Override
    public void setRequiredStrongAuthTime(android.content.ComponentName arg0, long arg1) {
    }

    @Override
    public void setSafeModeDisabled(boolean arg0) {
    }

    @Override
    public boolean setScreenCaptureDisabled(boolean arg0) {
        return false;
    }

    @Override
    public void setSettingsApplicationDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean setSideBarPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public boolean setSleepByPowerButtonDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setSleepStandbyOptimizationDisabled(boolean arg0) {
        return false;
    }

    @Override
    public void setSlot1DataConnectivityDisabled(android.content.ComponentName arg0, java.lang.String arg1) {
    }

    @Override
    public void setSlot2DataConnectivityDisabled(android.content.ComponentName arg0, java.lang.String arg1) {
    }

    @Override
    public boolean setSplitScreenDisable(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setSuperPowerSavingModeDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setSwipeUpUnlockDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setSystemUpdatePolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void setTaskButtonDisabled(boolean arg0) {
    }

    @Override
    public boolean setTorchPolicies(int arg0) {
        return false;
    }

    @Override
    public void setUSBDataDisabled(boolean arg0) {
    }

    @Override
    public void setUSBFileTransferDisabled(boolean arg0) {
    }

    @Override
    public void setUSBOtgDisabled(boolean arg0) {
    }

    @Override
    public boolean setUnknownSourceAppInstallDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setUnlockByFaceDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setUnlockByFacePolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public boolean setUnlockByFingerprintDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setUnlockByFingerprintPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void setUsbDebugSwitchDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setUsbTetheringDisable(boolean arg0) {
    }

    @Override
    public boolean setUserPasswordPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void setVoiceDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setVoiceIncomingDisable(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setVoiceOutgoingDisable(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean setWifiAssistantPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void setWifiDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean setWifiInBackground(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setWifiRandomMacForceDisable(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setWifiSarPwrDbm(float arg0) {
        return false;
    }

    @Override
    public boolean setWifiSarPwrMw(float arg0) {
        return false;
    }

    @Override
    public boolean setWlanAllowListWithoutScanLimit(android.content.ComponentName arg0, java.util.List arg1) {
        return false;
    }
}
