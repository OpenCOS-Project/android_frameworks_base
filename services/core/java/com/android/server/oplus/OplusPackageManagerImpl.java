package com.android.server.oplus;

public class OplusPackageManagerImpl extends android.content.pm.IOplusPackageManager.Stub {
    @Override
    public android.os.Bundle appDetailsForwardToMarket(int arg0, android.os.Bundle arg1) {
        return new android.os.Bundle();
    }

    @Override
    public void clearAllPackageDefaultApps() {
    }

    @Override
    public void clearPackageDefaultApps(java.lang.String arg0) {
    }

    @Override
    public boolean copyDocumentFile(java.lang.String arg0, java.lang.String arg1, com.oplus.content.IOplusFileOperationObserver arg2) {
        return false;
    }

    @Override
    public void deleteApplicationCacheFilesAsUser(java.lang.String arg0, int arg1, android.content.pm.IPackageDataObserver arg2) {
    }

    @Override
    public void deleteApplicationCacheFilesAsUserPreservingCacheEntries(java.lang.String arg0, int arg1, java.util.List arg2, android.content.pm.IPackageDataObserver arg3) {
    }

    @Override
    public void deletePackage(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, android.content.pm.IPackageDeleteObserver arg5) {
    }

    @Override
    public void deletePackageAsUser(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, android.content.pm.IPackageDeleteObserver arg5) {
    }

    @Override
    public void deletePackageDelegated(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, android.content.pm.IPackageDeleteObserver arg5) {
    }

    @Override
    public boolean disableFeature(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean disableFeatureMap(java.lang.String arg0, int arg1) {
        return false;
    }

    @Override
    public void dynamicDetectApp(com.oplus.app.OplusAppDynamicFeatureData arg0) {
    }

    @Override
    public boolean enableFeature(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean enableFeatureMap(java.lang.String arg0, int arg1) {
        return false;
    }

    @Override
    public boolean fixupAppData(java.lang.String arg0, java.lang.String arg1, int arg2) {
        return false;
    }

    @Override
    public int getAbiCheckResult(java.lang.String arg0) {
        return 0;
    }

    @Override
    public java.util.Map getActivityIconsCache(android.content.pm.IPackageDeleteObserver arg0) {
        return new java.util.HashMap<>();
    }

    @Override
    public android.content.pm.ActivityInfo getActivityInfo(android.content.ComponentName arg0, long arg1, int arg2) {
        return null;
    }

    @Override
    public java.util.Map getAllCustomizeDefaultApps() {
        return new java.util.HashMap<>();
    }

    @Override
    public android.graphics.Bitmap getAppIconBitmap(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.Map getAppIconsCache(boolean arg0) {
        return new java.util.HashMap<>();
    }

    @Override
    public java.util.List getAppListFromPartition(java.lang.String arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getArchiveSource(java.lang.String arg0, android.os.UserHandle arg1) {
        return null;
    }

    @Override
    public android.graphics.Bitmap getArchivedAppIconWithoutOverlay(java.lang.String arg0, android.os.UserHandle arg1) {
        return null;
    }

    @Override
    public com.oplus.content.OplusRemovableAppInfo getBusinessAppInfo(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getBusinessAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getCptListByType(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getCustomizeDefaultApp(java.lang.String arg0) {
        return null;
    }

    @Override
    public int getDataMoveFreezeState(java.lang.String arg0) {
        return 0;
    }

    @Override
    public java.util.List getDetectAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public long getDocumentFileSize(java.lang.String arg0) {
        return 0L;
    }

    @Override
    public java.util.List getFreezedApplicationList(android.os.UserHandle arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getIconPackList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getInvalidAppChannel() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getMigMappingPkgName(boolean arg0, java.lang.String arg1) {
        return null;
    }

    @Override
    public java.util.List getNotInstalledSystemApps() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getOplusFreezePackageState(java.lang.String arg0, int arg1) {
        return 0;
    }

    @Override
    public java.util.List getOplusFreezedPackageList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getOplusPackageFreezeFlag(java.lang.String arg0, int arg1) {
        return 0;
    }

    @Override
    public android.content.pm.FeatureInfo[] getOplusSystemAvailableFeatures() {
        return new android.content.pm.FeatureInfo[0];
    }

    @Override
    public int getPackageFreezeState(java.lang.String arg0, android.os.UserHandle arg1) {
        return 0;
    }

    @Override
    public int getPackageFreezeUserSetting(java.lang.String arg0, android.os.UserHandle arg1) {
        return 0;
    }

    @Override
    public android.content.pm.PackageInfo getPackageInfo(java.lang.String arg0, int arg1) {
        return null;
    }

    @Override
    public android.content.pm.PackageInfo getPackageInfoAsUser(java.lang.String arg0, int arg1, int arg2) {
        return null;
    }

    @Override
    public com.oplus.content.OplusRemovableAppInfo getRemovableAppInfo(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getRemovableAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getRemovableAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getRemovedAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getSysLaunchOptFlags(java.lang.String arg0) {
        return 0;
    }

    @Override
    public com.oplus.ota.OplusSystemUpdateInfo getSystemUpdateInfo() {
        return new com.oplus.ota.OplusSystemUpdateInfo();
    }

    @Override
    public java.util.List getUninstallableAppConfig(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getUserSettingFreezeableApplicationList(android.os.UserHandle arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getValidAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean hasFeatureIPC(java.lang.String arg0, int arg1) {
        return false;
    }

    @Override
    public android.os.Bundle hasLaunchIntentForPackage(java.util.List arg0) {
        return new android.os.Bundle();
    }

    @Override
    public boolean inCptWhiteList(int arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean inOplusFreezePackageList(java.lang.String arg0, int arg1) {
        return false;
    }

    @Override
    public boolean inOplusStandardWhiteList(java.lang.String arg0, int arg1, java.lang.String arg2) {
        return false;
    }

    @Override
    public boolean inPmsWhiteList(int arg0, java.lang.String arg1, java.util.List arg2) {
        return false;
    }

    @Override
    public boolean inUninstallableAppConfig(int arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void installPackageArchived(android.content.pm.ArchivedPackageParcel arg0, android.content.pm.PackageInstaller.SessionParams arg1, android.content.IntentSender arg2, java.lang.String arg3, android.os.UserHandle arg4, java.lang.String arg5) {
    }

    @Override
    public boolean isClosedSuperFirewall() {
        return false;
    }

    @Override
    public boolean isCrossVersionUpdate() {
        return false;
    }

    @Override
    public boolean isDetectApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isFreezeEnabled() {
        return false;
    }

    @Override
    public boolean isPackageDefaultApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isSecurePayApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isStringGcEnabled(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isSupportSessionWrite() {
        return false;
    }

    @Override
    public boolean isSystemDataApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isTranslatorWhitelistApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean markResolveIntentForMarket(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean mayDisablePluginVerifyForDexPath(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void notifyFeaturesMapUpdate(java.lang.String arg0, java.lang.String arg1, int arg2) {
    }

    @Override
    public void notifyFeaturesUpdate(java.lang.String arg0, java.lang.String arg1) {
    }

    @Override
    public int oplusFreezePackage(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
        return 0;
    }

    @Override
    public int oplusUnFreezePackage(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
        return 0;
    }

    @Override
    public boolean performDexOptMode(java.lang.String arg0, boolean arg1, java.lang.String arg2, boolean arg3, boolean arg4, java.lang.String arg5) {
        return false;
    }

    @Override
    public boolean performDexOptSecondary(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        return false;
    }

    @Override
    public boolean prohibitChildInstallation(int arg0, boolean arg1) {
        return false;
    }

    @Override
    public java.util.List queryIncompatibleApplist() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List queryIntentActivitiesAsUser(android.content.Intent arg0, int arg1, int arg2) {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean registerFeatureActionObserverInner(com.oplus.content.IOplusFeatureActionObserver arg0) {
        return false;
    }

    @Override
    public boolean registerFeatureMapObserverInner(java.util.List arg0, int arg1, com.oplus.content.IOplusFeatureMapObserver arg2) {
        return false;
    }

    @Override
    public boolean registerFeatureObserverInner(java.util.List arg0, com.oplus.content.IOplusFeatureObserver arg1) {
        return false;
    }

    @Override
    public void registerPackageMonitorCallbackWithFlag(android.os.IRemoteCallback arg0, int arg1, int arg2) {
    }

    @Override
    public void removeCustomizeDefaultApp(java.lang.String arg0) {
    }

    @Override
    public void requestArchive(java.lang.String arg0, java.lang.String arg1, android.content.IntentSender arg2, android.os.UserHandle arg3) {
    }

    @Override
    public boolean restoreRemovableApp(java.lang.String arg0, android.content.IntentSender arg1, android.os.Bundle arg2) {
        return false;
    }

    @Override
    public void sendMapCommonDcsUpload(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2) {
    }

    @Override
    public void setAllowArchive(java.util.List arg0, java.util.List arg1) {
    }

    @Override
    public void setApplicationEnabledSetting(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
    }

    @Override
    public void setApplicationOplusHideAsUser(java.util.List arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, com.oplus.content.IOplusHideTransferObserver arg5) {
    }

    @Override
    public boolean setCustomizeDefaultApp(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public int setDataMoveFreezePackage(java.lang.String arg0, boolean arg1, android.os.IBinder arg2) {
        return 0;
    }

    @Override
    public java.lang.String[] setDistractingPackageRestrictionsAsUser(java.lang.String[] arg0, int arg1, int arg2, java.lang.String arg3, int arg4) {
        return new java.lang.String[0];
    }

    @Override
    public void setFreezeEnable(boolean arg0) {
    }

    @Override
    public int setLicenseHookPolicy(int arg0, java.lang.String[] arg1) {
        return 0;
    }

    @Override
    public boolean setMarketRecommendPause(long arg0) {
        return false;
    }

    @Override
    public void setPackageFreezeState(java.lang.String arg0, int arg1, android.os.UserHandle arg2) {
    }

    @Override
    public void setPackageFreezeUserSetting(java.lang.String arg0, int arg1, android.os.UserHandle arg2) {
    }

    @Override
    public void setStringGcEnabled(java.lang.String arg0, boolean arg1) {
    }

    @Override
    public boolean setSupportLibCompatibilityActive(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean unregisterFeatureActionObserverInner(com.oplus.content.IOplusFeatureActionObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterFeatureMapObserverInner(int arg0, com.oplus.content.IOplusFeatureMapObserver arg1) {
        return false;
    }

    @Override
    public boolean unregisterFeatureObserverInner(com.oplus.content.IOplusFeatureObserver arg0) {
        return false;
    }
}
