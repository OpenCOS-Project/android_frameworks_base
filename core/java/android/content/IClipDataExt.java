package android.content;

@android.annotation.Hide
public interface IClipDataExt {
    default void clearBlockResult() {
    }
    default java.lang.Boolean getBlockResult(int arg0, int arg1) {
        return null;
    }
    default java.lang.String getPrimaryClipPackage() {
        return null;
    }
    default boolean isWriteByUser() {
        return false;
    }
    default void putBlockResult(int arg0, int arg1, boolean arg2) {
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void setIsWriteByUser(boolean arg0) {
    }
    default void setPrimaryClipPackage(java.lang.String arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
