package android.os.renderacc;

@android.annotation.Hide
public interface IRenderAcceleratingService extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "android.os.renderacc.IRenderAcceleratingService";
    default int getDeviceCapability() {
        return 0;
    }
    default java.lang.String getDeviceCommand(java.lang.String arg0) {
        return null;
    }
    default int getDeviceType() {
        return 0;
    }
    default int getDeviceWorkMode() {
        return 0;
    }
    default int isGameInPqEnhanceList(java.lang.String arg0) {
        return 0;
    }
    default int isSupportGameFrc() {
        return 0;
    }
    default int isSupportSuperResolution() {
        return 0;
    }
    default int registerListener(android.os.renderacc.IRenderAcceleratingStateListener arg0) {
        return 0;
    }
    default int setDeviceBuffer(java.lang.String arg0, android.os.SharedMemory arg1) {
        return 0;
    }
    default void setDeviceCommand(java.lang.String arg0) {
    }
    default int setGameFps(int arg0) {
        return 0;
    }
    default void setPqEnhanceListMode(int arg0) {
    }
    default int turnOffGameFrc() {
        return 0;
    }
    default int turnOffSuperResolution() {
        return 0;
    }
    default int turnOnGameFrc(int arg0, int arg1) {
        return 0;
    }
    default int turnOnSuperResolution() {
        return 0;
    }
    default int unregisterListener(android.os.renderacc.IRenderAcceleratingStateListener arg0) {
        return 0;
    }
    default void updatePqEnhanceList(java.lang.String arg0, java.util.List arg1) {
    }
    public static abstract class Stub extends android.os.Binder implements android.os.renderacc.IRenderAcceleratingService {
        static final int TRANSACTION_getDeviceCapability = 2;
        static final int TRANSACTION_getDeviceCommand = 17;
        static final int TRANSACTION_getDeviceType = 1;
        static final int TRANSACTION_getDeviceWorkMode = 3;
        static final int TRANSACTION_isGameInPqEnhanceList = 8;
        static final int TRANSACTION_isSupportGameFrc = 7;
        static final int TRANSACTION_isSupportSuperResolution = 12;
        static final int TRANSACTION_registerListener = 15;
        static final int TRANSACTION_setDeviceBuffer = 18;
        static final int TRANSACTION_setDeviceCommand = 4;
        static final int TRANSACTION_setGameFps = 9;
        static final int TRANSACTION_setPqEnhanceListMode = 5;
        static final int TRANSACTION_turnOffGameFrc = 11;
        static final int TRANSACTION_turnOffSuperResolution = 14;
        static final int TRANSACTION_turnOnGameFrc = 10;
        static final int TRANSACTION_turnOnSuperResolution = 13;
        static final int TRANSACTION_unregisterListener = 16;
        static final int TRANSACTION_updatePqEnhanceList = 6;
        public Stub() {
        }
        public static android.os.renderacc.IRenderAcceleratingService asInterface(android.os.IBinder arg0) {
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
