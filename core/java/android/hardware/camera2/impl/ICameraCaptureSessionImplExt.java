package android.hardware.camera2.impl;

@android.annotation.Hide
public interface ICameraCaptureSessionImplExt {
    default boolean modifySkipUnconfigFlag(boolean arg0) {
        return false;
    }
}
