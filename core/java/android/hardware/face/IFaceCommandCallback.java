package android.hardware.face;

@android.annotation.Hide
public interface IFaceCommandCallback extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "android.hardware.face.IFaceCommandCallback";
    default void onFaceCmd(int arg0, byte[] arg1) {
    }
    public static abstract class Stub extends android.os.Binder implements android.hardware.face.IFaceCommandCallback {
        static final int TRANSACTION_onFaceCmd = 1;
        public Stub() {
        }
        public static android.hardware.face.IFaceCommandCallback asInterface(android.os.IBinder arg0) {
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
