package android.hardware.camera2.impl;

@android.annotation.Hide
public interface ICameraDeviceImplExt {
    default void extendParseSessionParameters(android.hardware.camera2.CaptureRequest arg0) {
    }
    default boolean extendPrivilegedAppList(java.lang.String arg0) {
        return false;
    }
    default boolean extendSession() {
        return false;
    }
    default void extendaddCaptureInfo(java.lang.String arg0, android.hardware.camera2.CameraCharacteristics arg1, android.hardware.camera2.TotalCaptureResult arg2) {
    }
    default void extendsetCloseInfo(java.lang.String arg0, long arg1) {
    }
    default void extendsetInfo(java.lang.String arg0, long arg1) {
    }
}
