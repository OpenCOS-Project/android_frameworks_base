package android.location;

@android.annotation.Hide
public interface IOplusLocationManagerExt extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "android.location.IOplusLocationManagerExt";
    default int gnssLocationVerify(android.location.Location arg0, long arg1) {
        return 0;
    }
    public static abstract class Stub extends android.os.Binder implements android.location.IOplusLocationManagerExt {
        static final int TRANSACTION_gnssLocationVerify = 1;
        public Stub() {
        }
        public static android.location.IOplusLocationManagerExt asInterface(android.os.IBinder arg0) {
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
