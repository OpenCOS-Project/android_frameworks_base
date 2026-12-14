package com.oplus.exsystemservice.postman;

@android.annotation.Hide
public interface IOplusStampService extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "com.oplus.exsystemservice.postman.IOplusStampService";
    default void sendDeleteStampId(java.lang.String arg0) {
    }
    default int sendOnStampEvent(java.lang.String arg0, java.util.Map arg1, long arg2) {
        return 0;
    }
    default int sendOnStampEventFromNative(java.lang.String arg0, java.lang.String[] arg1, long arg2) {
        return 0;
    }
    public static abstract class Stub extends android.os.Binder implements com.oplus.exsystemservice.postman.IOplusStampService {
        static final int TRANSACTION_sendDeleteStampId = 2;
        static final int TRANSACTION_sendOnStampEvent = 1;
        static final int TRANSACTION_sendOnStampEventFromNative = 3;
        public Stub() {
        }
        public static com.oplus.exsystemservice.postman.IOplusStampService asInterface(android.os.IBinder arg0) {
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
