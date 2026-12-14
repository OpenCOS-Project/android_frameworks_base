package android.hardware.fingerprint.util;

@android.annotation.Hide
public interface IOplusFingerprintSupportUtilsExt {
    default int getFingerprintSensorType() {
        return 0;
    }
}
