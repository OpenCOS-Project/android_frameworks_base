package android.content.pm;

@android.annotation.Hide
public interface IActivityInfoExt {
    int OPLUS_FLAG_HAS_MINI_APP_CATEGORY = 1024;
    default void copy(android.content.pm.IActivityInfoExt arg0) {
    }
    default void disableOverrideMinAspectRatioForCompatMode(boolean arg0) {
    }
    default void dumpFront(android.util.Printer arg0, java.lang.String arg1) {
    }
    default java.lang.Object getActivityInfo() {
        return null;
    }
    default int getOplusFlags() {
        return 0;
    }
    default float getOverrideMinAspectRatioForCompatMode() {
        return 0f;
    }
    default float getRawOverrideMinAspectRatioForCompatMode() {
        return 0f;
    }
    default int getRealConfigChanged(java.lang.String arg0, int arg1) {
        return 0;
    }
    default boolean inOplusCompatMode() {
        return false;
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void setOplusFlags(int arg0) {
    }
    default void setOverrideMinAspectRatioForCompatMode(float arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0) {
    }
}
