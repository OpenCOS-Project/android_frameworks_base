package com.oplus.verifycode;

@android.annotation.Hide
public interface IOplusVerifyCodeListener extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "com.oplus.verifycode.IOplusVerifyCodeListener";
    default void notifyIMELayoutChanged(boolean arg0, int arg1, int arg2) {
    }
    default void notifyImeAttributeChanged(int arg0, boolean arg1) {
    }
    default void onBindService(com.oplus.verifycode.IOplusVerifyCodeService arg0) {
    }
    default void onUnBindService(int arg0) {
    }
    public static abstract class Stub extends android.os.Binder implements com.oplus.verifycode.IOplusVerifyCodeListener {
        static final int TRANSACTION_notifyIMELayoutChanged = 2;
        static final int TRANSACTION_notifyImeAttributeChanged = 1;
        static final int TRANSACTION_onBindService = 3;
        static final int TRANSACTION_onUnBindService = 4;
        public Stub() {
        }
        public static com.oplus.verifycode.IOplusVerifyCodeListener asInterface(android.os.IBinder arg0) {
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
