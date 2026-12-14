package android.app;

@android.annotation.Hide
public interface INotificationChannelExt {
    public static int[] getLockableFields(int[] arg0) {
        return null;
    }
    default boolean canShowBanner() {
        return false;
    }
    default boolean canShowIcon() {
        return false;
    }
    default boolean canTempShowBadge() {
        return false;
    }
    default void copy(android.app.INotificationChannelExt arg0) {
    }
    default int getBadgeOption() {
        return 0;
    }
    default int getDisableNotifChannelReasonCode() {
        return 0;
    }
    default int getMaxMessages() {
        return 0;
    }
    default void init(java.lang.String arg0, java.lang.CharSequence arg1, int arg2) {
    }
    default boolean isChangeableFold() {
        return false;
    }
    default boolean isChangeableShowIcon() {
        return false;
    }
    default boolean isDeletedByMcs() {
        return false;
    }
    default boolean isFold() {
        return false;
    }
    default boolean isOpush() {
        return false;
    }
    default boolean isSupportNumBadge() {
        return false;
    }
    default boolean isUnimportant() {
        return false;
    }
    default void populateFromXml(org.xmlpull.v1.XmlPullParser arg0) {
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void setBadgeOption(int arg0) {
    }
    default void setChangeableFold(boolean arg0) {
    }
    default void setChangeableShowIcon(boolean arg0) {
    }
    default void setDeletedByMcs(boolean arg0) {
    }
    default void setDisableNotifChannelReasonCode(int arg0) {
    }
    default void setFold(boolean arg0) {
    }
    default void setMaxMessage(int arg0) {
    }
    default void setOpush(boolean arg0) {
    }
    default void setShowBanner(boolean arg0) {
    }
    default void setShowIcon(boolean arg0) {
    }
    default void setSupportNumBadge(boolean arg0) {
    }
    default void setTempShowBadge(boolean arg0) {
    }
    default void setUnimportant(boolean arg0) {
    }
    default void toJson(org.json.JSONObject arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
    default void writeXml(org.xmlpull.v1.XmlSerializer arg0) {
    }
}
