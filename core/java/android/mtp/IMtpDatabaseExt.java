package android.mtp;

@android.annotation.Hide
public interface IMtpDatabaseExt {
    default boolean getMtpDeviceProperty(int arg0, int arg1, char[] arg2) {
        return false;
    }
    default void quitSafely() {
    }
    default void releaseScanThread() {
    }
    default void rescanFile(java.lang.String arg0, int arg1, int arg2) {
    }
}
