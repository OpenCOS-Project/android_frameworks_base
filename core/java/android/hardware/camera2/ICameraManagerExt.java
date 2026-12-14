package android.hardware.camera2;

@android.annotation.Hide
public interface ICameraManagerExt {
    default void extendCameraManager(java.lang.String arg0) {
    }
    default java.lang.String extendGetComponentName() {
        return null;
    }
    default void extendSetPackageName() {
    }
    default int getNumPhysicalCameras(java.lang.String arg0) {
        return 0;
    }
    default boolean interceptOpenCameraForUid() {
        return false;
    }
}
