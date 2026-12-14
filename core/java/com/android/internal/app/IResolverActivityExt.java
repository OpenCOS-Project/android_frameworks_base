package com.android.internal.app;

@android.annotation.Hide
public interface IResolverActivityExt {
    com.android.internal.app.IResolverActivityExt DEFAULT = null;
    default void adaptFontSize(android.widget.TextView arg0) {
    }
    default boolean addExtraOneAppFinish() {
        return false;
    }
    default void cacheCustomInfo(android.content.Intent arg0) {
    }
    default void clearInactiveProfileCache(int arg0) {
    }
    default void displayTextAddActionButton(android.view.ViewGroup arg0, android.view.View.OnClickListener arg1) {
    }
    default java.lang.String getChooserPreFileName(android.content.Context arg0, int arg1, java.lang.String arg2) {
        return null;
    }
    default int getCornerRadius(android.content.Context arg0) {
        return 0;
    }
    default android.view.ViewGroup getDisplayFileContentPreview(android.view.LayoutInflater arg0, android.view.ViewGroup arg1) {
        return null;
    }
    default android.view.ViewGroup getDisplayImageContentPreview(android.view.LayoutInflater arg0, android.view.ViewGroup arg1) {
        return null;
    }
    default boolean getFileSharedDisabled() {
        return false;
    }
    default java.lang.Object getMultiProfilePagerAdapter() {
        return null;
    }
    default android.app.Activity getResolverActivity() {
        return null;
    }
    default android.os.UserHandle getWorkProfileUserHandle() {
        return null;
    }
    default void getWorkProfileUserHandle(android.os.UserHandle arg0) {
    }
    default android.content.ClipData getclipData(android.content.Intent arg0) {
        return null;
    }
    default boolean hasCustomFlag(int arg0) {
        return false;
    }
    default void hookFinish() {
    }
    default boolean hookIsLastChosen() {
        return false;
    }
    default void hookconfigureContentView(boolean arg0, boolean arg1, int arg2) {
    }
    default android.view.ViewGroup hookdisplayTextContentPreview(android.content.Intent arg0, android.view.LayoutInflater arg1, android.view.ViewGroup arg2, android.view.View.OnClickListener arg3) {
        return null;
    }
    default void hookeConfigureMiniResolverContent() {
    }
    default boolean hookgetNearbySharingComponent() {
        return false;
    }
    default void hookmaybeHideContentPreview() {
    }
    default void hookonConfigurationChanged(android.content.res.Configuration arg0) {
    }
    default boolean hookonCopyButtonClicked(java.util.ArrayList arg0) {
        return false;
    }
    default void hookonCreate(android.os.Bundle arg0) {
    }
    default void hookonDestroy() {
    }
    default boolean hookonListRebuilt() {
        return false;
    }
    default void hookonMultiWindowModeChanged(boolean arg0, android.content.res.Configuration arg1) {
    }
    default void hookonPause() {
    }
    default boolean hookonRestoreInstanceState(android.os.Bundle arg0, java.lang.String arg1) {
        return false;
    }
    default void hookonResume() {
    }
    default boolean hookonSaveInstanceState(android.os.Bundle arg0, java.lang.String arg1) {
        return false;
    }
    default void initActionSend() {
    }
    default boolean initPreferenceAndPinList() {
        return false;
    }
    default void initView(boolean arg0, boolean arg1) {
    }
    default boolean isOriginUi() {
        return false;
    }
    default android.graphics.Bitmap orientationThumbnailBitmap(android.content.ContentResolver arg0, android.net.Uri arg1, android.graphics.Bitmap arg2) {
        return null;
    }
    default void performAnimation() {
    }
    default void restoreProfilePager(int arg0) {
    }
    default void setChooserPreFileSingleIconView(int arg0, android.widget.ImageView arg1, boolean arg2, android.widget.TextView arg3, boolean arg4, java.lang.String arg5, android.net.Uri arg6) {
    }
    default void setCustomRoundImage(android.graphics.Paint arg0, android.graphics.Paint arg1, android.graphics.Paint arg2) {
    }
    default void setMultiAppAccessMode(java.lang.String arg0, int arg1) {
    }
    default void setMultiProfilePagerAdapter(java.lang.Object arg0) {
    }
    default void statisticsAIData(java.lang.String arg0, int arg1, java.lang.String arg2, java.lang.String arg3) {
    }
    default void statisticsData(android.content.pm.ResolveInfo arg0, int arg1) {
    }
    default boolean tryApkResourceName(android.net.Uri arg0, android.widget.ImageView arg1, android.widget.TextView arg2) {
        return false;
    }
    default void updateView(boolean arg0, boolean arg1) {
    }
}
