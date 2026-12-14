package android.location;

@android.annotation.Hide
public interface ILocationManagerExt {
    default boolean checkPermission(int arg0, int arg1, java.lang.String arg2) {
        return false;
    }
    default android.location.Location getLastLocation(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        return null;
    }
    default void handleCompatibilityException(android.content.Context arg0) {
    }
    default boolean isStealthMode(android.content.Context arg0) {
        return false;
    }
    default void saveLastLocation(android.content.Context arg0, android.location.Location arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
    }
}
