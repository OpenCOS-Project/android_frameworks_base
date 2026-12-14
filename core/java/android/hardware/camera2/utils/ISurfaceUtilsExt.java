package android.hardware.camera2.utils;

@android.annotation.Hide
public interface ISurfaceUtilsExt {
    default boolean extendSession() {
        return false;
    }
    default boolean isPrivilegedApp(java.lang.String arg0) {
        return false;
    }
}
