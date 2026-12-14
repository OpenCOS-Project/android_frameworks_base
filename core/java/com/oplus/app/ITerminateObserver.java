package com.oplus.app;

@android.annotation.Hide
public interface ITerminateObserver extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "com.oplus.app.ITerminateObserver";
    default void onRequestTerminate(int arg0, java.lang.String arg1) {
    }
    default void onTerminateStateChanged(int arg0, int arg1, boolean arg2) {
    }
    public static abstract class Stub extends android.os.Binder implements com.oplus.app.ITerminateObserver {
        static final int TRANSACTION_onRequestTerminate = 2;
        static final int TRANSACTION_onTerminateStateChanged = 1;
        public Stub() {
        }
        public static com.oplus.app.ITerminateObserver asInterface(android.os.IBinder arg0) {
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
