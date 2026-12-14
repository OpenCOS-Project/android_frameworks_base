package android.location;

@android.annotation.Hide
public interface IOplusLocationManager extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "android.location.IOplusLocationManager";
    default boolean freezeLocationProcess(java.lang.String arg0, boolean arg1, int arg2) {
        return false;
    }
    default boolean freezeLocationProcessExt(java.lang.String arg0, boolean arg1, int arg2, android.os.Bundle arg3) {
        return false;
    }
    default java.util.List getInUsePackagesList() {
        return null;
    }
    default boolean isLocationDenied(int arg0) {
        return false;
    }
    default void registerCarSensorListener(android.location.IOplusLocationManager.ICarLinkListener arg0) {
    }
    default void registerCrossCityListener(android.location.IOplusLocationManager.ICrossCityCallback arg0) {
    }
    default boolean setAccInfo(double arg0, double arg1, double arg2, long arg3) {
        return false;
    }
    default void setCarLinkSupportSensorTypes(int[] arg0) {
    }
    default void setDebugDump() {
    }
    default void setDebugOff() {
    }
    default void setDebugOn() {
    }
    default boolean setGearStateInfo(int arg0, double arg1, long arg2) {
        return false;
    }
    default boolean setGpsInfo(double arg0, double arg1, double arg2, int arg3, double arg4, double arg5, double arg6, int arg7, int arg8, long arg9) {
        return false;
    }
    default boolean setGyroInfo(int arg0, double arg1, double arg2, double arg3, long arg4) {
        return false;
    }
    default void unregisterCarSensorListener(android.location.IOplusLocationManager.ICarLinkListener arg0) {
    }
    default void unregisterCrossCityListener(android.location.IOplusLocationManager.ICrossCityCallback arg0) {
    }
    public interface ICarLinkListener extends android.os.IInterface {
        java.lang.String DESCRIPTOR = "android.location.IOplusLocationManager.ICarLinkListener";
        default void requestSensorData(int arg0, int arg1) {
        }
        default void requestSupportSensorTypes() {
        }
        default void stopSensorData(int arg0) {
        }
        public static abstract class Stub extends android.os.Binder implements android.location.IOplusLocationManager.ICarLinkListener {
            static final int TRANSACTION_requestSensorData = 2;
            static final int TRANSACTION_requestSupportSensorTypes = 1;
            static final int TRANSACTION_stopSensorData = 3;
            public Stub() {
            }
            public static android.location.IOplusLocationManager.ICarLinkListener asInterface(android.os.IBinder arg0) {
                return null;
            }
            public static java.lang.String getDefaultTransactionName(int arg0) {
                return null;
            }
            public android.os.IBinder asBinder() {
                return this;
            }
            public java.lang.String getTransactionName(int arg0) {
                return null;
            }
            public boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
                return false;
            }
        }
    }
    public interface ICrossCityCallback extends android.os.IInterface {
        java.lang.String DESCRIPTOR = "android.location.IOplusLocationManager.ICrossCityCallback";
        default void onCrossCityEvent(java.lang.String arg0, java.lang.String arg1) {
        }
        public static abstract class Stub extends android.os.Binder implements android.location.IOplusLocationManager.ICrossCityCallback {
            static final int TRANSACTION_onCrossCityEvent = 1;
            public Stub() {
            }
            public static android.location.IOplusLocationManager.ICrossCityCallback asInterface(android.os.IBinder arg0) {
                return null;
            }
            public static java.lang.String getDefaultTransactionName(int arg0) {
                return null;
            }
            public android.os.IBinder asBinder() {
                return this;
            }
            public java.lang.String getTransactionName(int arg0) {
                return null;
            }
            public boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
                return false;
            }
        }
    }
    public static abstract class Stub extends android.os.Binder implements android.location.IOplusLocationManager {
        static final int TRANSACTION_freezeLocationProcess = 5;
        static final int TRANSACTION_freezeLocationProcessExt = 15;
        static final int TRANSACTION_getInUsePackagesList = 1;
        static final int TRANSACTION_isLocationDenied = 16;
        static final int TRANSACTION_registerCarSensorListener = 6;
        static final int TRANSACTION_registerCrossCityListener = 8;
        static final int TRANSACTION_setAccInfo = 12;
        static final int TRANSACTION_setCarLinkSupportSensorTypes = 10;
        static final int TRANSACTION_setDebugDump = 4;
        static final int TRANSACTION_setDebugOff = 3;
        static final int TRANSACTION_setDebugOn = 2;
        static final int TRANSACTION_setGearStateInfo = 11;
        static final int TRANSACTION_setGpsInfo = 14;
        static final int TRANSACTION_setGyroInfo = 13;
        static final int TRANSACTION_unregisterCarSensorListener = 7;
        static final int TRANSACTION_unregisterCrossCityListener = 9;
        public Stub() {
        }
        public static android.location.IOplusLocationManager asInterface(android.os.IBinder arg0) {
            return null;
        }
        public static java.lang.String getDefaultTransactionName(int arg0) {
            return null;
        }
        public android.os.IBinder asBinder() {
            return this;
        }
        public java.lang.String getTransactionName(int arg0) {
            return null;
        }
        public boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
            return false;
        }
    }
}
