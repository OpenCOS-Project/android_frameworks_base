package android.os;

@android.annotation.Hide
public interface IHistoryItemExt {
    default void addUidStatics(int arg0, long arg1, long arg2) {
    }
    default void clearRpmhStatics() {
    }
    default void clearTrafficsStatics() {
    }
    default void clearUidStatics() {
    }
    default void readRpmhStaticsFromParcel(android.os.Parcel arg0) {
    }
    default void readTrafficsStaticsFromParcel(android.os.Parcel arg0) {
    }
    default void readUidsStaticsFromParcel(android.os.Parcel arg0) {
    }
    default java.lang.String rpmhsToString(boolean arg0) {
        return null;
    }
    default boolean same(android.os.IHistoryItemExt arg0) {
        return false;
    }
    default void setRpmhStatics(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
    }
    default void setTo(android.os.IHistoryItemExt arg0) {
    }
    default void setTrafficsStatics(long arg0, long arg1, long arg2, long arg3) {
    }
    default java.lang.String trafficsToString(boolean arg0) {
        return null;
    }
    default java.lang.String uidsStaticsToString(boolean arg0) {
        return null;
    }
    default void writeRpmhsStaticsToParcel(android.os.Parcel arg0) {
    }
    default void writeTrafficsStaticsToParcel(android.os.Parcel arg0) {
    }
    default void writeUidsStaticsToParcel(android.os.Parcel arg0) {
    }
}
