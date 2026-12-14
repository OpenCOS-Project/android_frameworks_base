package android.hardware;

@android.annotation.Hide
public interface ICameraExt {
    default void extendCamera(int arg0, long arg1) {
    }
    default void extendRelease(long arg0) {
    }
    default void extendhandleMessage(int arg0) {
    }
    default void extendstopPreview(android.hardware.Camera.Parameters arg0) {
    }
    default void extendtakePicture(android.hardware.Camera.Parameters arg0) {
    }
    default java.lang.String getComponentName() {
        return null;
    }
    default int getNumPhysicalCameras(java.lang.String arg0, int arg1) {
        return 0;
    }
    default boolean interceptOpen() {
        return false;
    }
    default boolean interceptOpenLegacy() {
        return false;
    }
    default boolean interceptOpenWithCameraId() {
        return false;
    }
    default boolean interceptTakePicture() {
        return false;
    }
}
