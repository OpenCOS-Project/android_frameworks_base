package com.oplus.compatibility;

@android.annotation.Hide
public class OplusCompatibilityManager {
    private static final java.lang.String DESCRIPTOR = "com.oplus.compatibility.IOplusCompatibilityService";
    private static final int HANDLE_COMPATIBILITY = 1;
    public static final int OPLUS_ALARM_PERMISSION = 256;
    public static final int OPLUS_BLUETOOTH_PERMISSION = 16;
    public static final int OPLUS_GPS_STATUS = 32;
    public static final int OPLUS_INSTALLER_PACKAGE_NAME = 4;
    public static final int OPLUS_LOCATION_API = 64;
    public static final int OPLUS_LOCK_DOWN_CLOSE_SYSTEM_DIALOG = 1;
    public static final int OPLUS_NOTIFICATION_TRAMPOLINES = 128;
    public static final int OPLUS_PENDINGINTENT_MUTABILITY = 8;
    public static final int OPLUS_PERMISSION_PACKAGE_VISIBILITY = 2;
    public static final int OPLUS_RECEIVER_EXPORTED = 512;
    private static final java.lang.String SERVICE_NAME = "app_compatibility";
    private static final java.lang.String TAG = "OplusCompatibilityManager";
    private android.os.IBinder mRemote;
    public OplusCompatibilityManager() {
    }
    private boolean connectBinder() {
        return false;
    }
    private boolean isInChangeIdList(int arg0) {
        return false;
    }
    public void handleCompatibilityException(int arg0, java.lang.String arg1) {
    }
}
