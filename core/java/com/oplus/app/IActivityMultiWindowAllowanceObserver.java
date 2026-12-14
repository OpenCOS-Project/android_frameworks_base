package com.oplus.app;

@android.annotation.Hide
public interface IActivityMultiWindowAllowanceObserver extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "com.oplus.app.IActivityMultiWindowAllowanceObserver";
    default void onMultiWindowAllowanceChanged(com.oplus.app.ActivityMultiWindowAllowance arg0) {
    }
    public static abstract class Stub extends android.os.Binder implements com.oplus.app.IActivityMultiWindowAllowanceObserver {
        static final int TRANSACTION_onMultiWindowAllowanceChanged = 1;
        public Stub() {
        }
        public static com.oplus.app.IActivityMultiWindowAllowanceObserver asInterface(android.os.IBinder arg0) {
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
