package android.os.storage;

@android.annotation.Hide
public interface IStorageVolumeExt {
    default void dump(java.lang.Object arg0) {
    }
    default int getReadOnlyType() {
        return 0;
    }
    default void init(int arg0) {
    }
    default void initFromParcel(android.os.Parcel arg0) {
    }
    default void setReadOnlyType(int arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
