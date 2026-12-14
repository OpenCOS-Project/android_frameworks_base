package android.hardware.fingerprint;

@android.annotation.Hide
public interface IFingerprintManagerExt {
    default java.lang.String getAcquiredString(int arg0, int arg1) {
        return null;
    }
    default boolean isKeyguard(android.content.Context arg0, java.lang.String arg1) {
        return false;
    }
}
