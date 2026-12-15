package android.content;

@android.annotation.Hide
public interface IIntentExt extends android.os.Parcelable {
    java.lang.String EXTEND_DISPLAY_ID = "displayId";
    int FLAG_EXTEND_NOTIFICATION_SERVICE = 512;
    int FLAG_OPLUS_URGENT_BROADCAST = 32768;
    int FLAG_RECEIVER_OPLUSQUEUE = 524288;
    int FLAG_RECEIVER_QUEUE_PRIOR = 1048576;
    int OPLUS_FLAG_APP_START_CONFIRM_SKIP = 131072;
    int OPLUS_FLAG_CHOOSER_AUTO_LAUNCH_SINGLE = 2097152;
    int OPLUS_FLAG_KEEP_CHOOSER_LABEL_FOR_MULTI_APP = 8192;
    int OPLUS_FLAG_MULTI_APP_DIRECT_MULTI_APP = 4096;
    int OPLUS_FLAG_MULTI_APP_SKIP_CHOOSER = 2048;
    int OPLUS_FLAG_MUTIL_APP = 1024;
    int OPLUS_FLAG_MUTIL_CHOOSER = 512;
    int OPLUS_FLAG_POCKET_STUDIO_CANVAS = 16384;
    int OPLUS_FlAG_APP_STARTUP_CALL_FROM_ALARM = 65536;
    int OPLUS_FlAG_APP_STARTUP_NOTIFICATION_CANCEL = 262144;
    java.lang.String OPLUS_INTENT_CATEGORY_MINI_LAUNCHER = "oplus.intent.category.MINI_LAUNCHER";
    default void addOplusFlags(int arg0) {
    }
    default int fillIn(android.content.IIntentExt arg0, int arg1) {
        return 0;
    }
    default int getCallingUid() {
        return -1;
    }
    default int getGlobalDragTargetTaskIdOrNot(int fallback) {
        return fallback;
    }
    default int getGlobalDragTargetUserIdOrNot(int fallback) {
        return fallback;
    }
    default int getIsForFreeForm() {
        return 0;
    }
    default int getIsFromGameSpace() {
        return 0;
    }
    default int getLaunchStackId() {
        return 0;
    }
    default int getOplusFlags() {
        return 0;
    }
    default int getOplusUserId() {
        return 0;
    }
    default int getPairLaunchWindowingMode() {
        return 0;
    }
    default int getPid() {
        return -1;
    }
    default int getRealCallingPid() {
        return -1;
    }
    default int getRealCallingUid() {
        return -1;
    }
    default int getStartFromOcar() {
        return 0;
    }
    default boolean getStartFromSafeController() {
        return false;
    }
    default java.lang.String getTopActivityCmp() {
        return "";
    }
    default int getUid() {
        return -1;
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void readIntentExt(android.content.Intent arg0) {
    }
    default void removeOplusFlags(int arg0) {
    }
    default void setCallingUid(int arg0) {
    }
    default void setGlobalDragTargetTaskId(int arg0) {
    }
    default void setGlobalDragTargetUserId(int arg0) {
    }
    default void setIsForFreeForm(int arg0) {
    }
    default void setIsFromGameSpace(int arg0) {
    }
    default void setLaunchStackId(int arg0) {
    }
    default void setOplusFlags(int arg0) {
    }
    default void setOplusUserId(int arg0) {
    }
    default void setPairLaunchWindowingMode(int arg0) {
    }
    default void setPid(int arg0) {
    }
    default void setRealCallingPid(int arg0) {
    }
    default void setRealCallingUid(int arg0) {
    }
    default void setStartFromOcar(int arg0) {
    }
    default void setStartFromSafeController(boolean arg0) {
    }
    default void setTopActivityCmp(java.lang.String arg0) {
    }
    default void setUid(int arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
