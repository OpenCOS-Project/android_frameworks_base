package android.content.pm;

@android.annotation.Hide
public interface IApplicationInfoExt {
    java.lang.String DARK_MODE_DATA_LIST = "dark_mode_list";
    int OPLUS_PRIVATE_FLAG_FORCE_CUTOUT_MODE_ALWAYS = 32;
    java.lang.String RESOURCES_CACHE_LIST = "resources_cache_list";
    default void addPrivateFlags(int arg0) {
    }
    default void clearPrivateFlags(int arg0) {
    }
    default boolean enableLowResolution() {
        return false;
    }
    default boolean firstCheckSupportLowResolution() {
        return false;
    }
    default float getAppInvScale() {
        return 0f;
    }
    default float getAppScale() {
        return 0f;
    }
    default android.os.Bundle getAutoLayoutExtraBundle() {
        return null;
    }
    default java.lang.String[] getBlackListForPackage() {
        return null;
    }
    default int getCompatDensity() {
        return 0;
    }
    default int getCompatModeFlag() {
        return 0;
    }
    default android.os.Bundle getFileViewDragExtraBundle() {
        return null;
    }
    default android.os.Bundle getGlobalPredictiveBackBundle() {
        return null;
    }
    default android.os.Bundle getGlobalUniRenderBundle() {
        return null;
    }
    default int getLaunchingDisplayId() {
        return 0;
    }
    default android.os.Bundle getNavBarBgExtraBundle() {
        return null;
    }
    default float getNewAppScale() {
        return 0f;
    }
    default int getNormalModeFlag() {
        return 0;
    }
    default int getOplusFreezeState() {
        return 0;
    }
    default int getOptOutFlag() {
        return 0;
    }
    default int getOverrideDensity() {
        return 0;
    }
    default int getPrivateFlags() {
        return 0;
    }
    default android.os.Bundle getRGBNormalizeExtraBundle() {
        return null;
    }
    default android.os.Bundle getResourcesManagerExtraBundle() {
        return null;
    }
    default android.os.Bundle getScrollExtraBundle() {
        return null;
    }
    default java.lang.String[] getSpecialNativeLibraryDirs() {
        return null;
    }
    default int getTaskBarFlag() {
        return 0;
    }
    default android.os.Bundle getViewDragExtraBundle() {
        return null;
    }
    default android.os.Bundle getViewSeamlessBundle() {
        return null;
    }
    default boolean hasOnBackInvokedValue() {
        return false;
    }
    default boolean hasPrivateFlags(int arg0) {
        return false;
    }
    default void init(android.content.pm.ApplicationInfo arg0) {
    }
    default void init(android.content.pm.ApplicationInfo arg0, android.content.pm.ApplicationInfo arg1) {
    }
    default void init(android.content.pm.ApplicationInfo arg0, android.os.Parcel arg1) {
    }
    default int isInAppHeapWhiteList() {
        return 0;
    }
    default boolean isInScrollToTopWhiteList() {
        return false;
    }
    default boolean isLicenseHookAllow() {
        return false;
    }
    default boolean isNeedShowScrollToTopGuidePopup() {
        return false;
    }
    default void setAppInvScale(float arg0) {
    }
    default void setAppScale(float arg0) {
    }
    default void setAutoLayoutExtraBundle(android.os.Bundle arg0) {
    }
    default void setBlackListForPackage(java.lang.String[] arg0) {
    }
    default void setCmpactModeFlag(int arg0) {
    }
    default void setCompatDensity(int arg0) {
    }
    default void setEnableLowResolution(boolean arg0) {
    }
    default void setFileViewDragExtraBundle(android.os.Bundle arg0) {
    }
    default void setGlobalPredictiveBackBundle(android.os.Bundle arg0) {
    }
    default void setGlobalUniRenderBundle(android.os.Bundle arg0) {
    }
    default void setHasOnBackInvokedValue(boolean arg0) {
    }
    default void setIsInAppHeapWhiteList(int arg0) {
    }
    default void setIsInScrollToTopWhiteList(boolean arg0) {
    }
    default void setIsNeedShowScrollToTopGuidePopup(boolean arg0) {
    }
    default void setLaunchingDisplayId(int arg0) {
    }
    default void setLicenseHookAllow(boolean arg0) {
    }
    default void setNavBarBgExtraBundle(android.os.Bundle arg0) {
    }
    default void setNewAppScale(float arg0) {
    }
    default void setNormalModeFlag(int arg0) {
    }
    default void setOplusFreezeState(int arg0) {
    }
    default void setOptOutFlag(int arg0) {
    }
    default void setOverrideDensity(int arg0) {
    }
    default void setRGBNormalizeExtraBundle(android.os.Bundle arg0) {
    }
    default void setResourcesManagerExtraBundle(android.os.Bundle arg0) {
    }
    default void setScrollExtraBundle(android.os.Bundle arg0) {
    }
    default void setTaskBarFlag(int arg0) {
    }
    default void setViewDragExtraBundle(android.os.Bundle arg0) {
    }
    default void setViewSeamlessBundle(android.os.Bundle arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
