package android.window;

@android.annotation.Hide
public interface IWindowContainerTransactionExt {
    default java.lang.Object getWCTExtendInfo() {
        return null;
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void setWCTExtendInfo(java.lang.Object arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
