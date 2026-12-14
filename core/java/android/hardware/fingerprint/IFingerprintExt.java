package android.hardware.fingerprint;

@android.annotation.Hide
public interface IFingerprintExt {
    default int getFingerFlags() {
        return 0;
    }
    default void init(int arg0) {
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void setFingerFlags(int arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
