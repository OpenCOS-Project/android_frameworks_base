package android.os.storage;

@android.annotation.Hide
public interface IOplusStorageManagerService extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "android.os.storage.IOplusStorageManagerService";
    default void addAuthResultInfo(int arg0, int arg1, int arg2, java.lang.String arg3) {
    }
    default int clearSDLockPassword() {
        return 0;
    }
    default int configDfsFuse(java.lang.String arg0, int arg1, int arg2) {
        return 0;
    }
    default java.lang.String createOdfsStubVolume(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, int arg5, android.os.IBinder arg6) {
        return null;
    }
    default byte[] decryptDek(byte[] arg0, int arg1, byte[] arg2, byte[] arg3, byte[] arg4, byte[] arg5) {
        return null;
    }
    default int destroyOdfsStubVolume(java.lang.String arg0) {
        return 0;
    }
    default java.util.Map encryptDek(byte[] arg0, int arg1, byte[] arg2, byte[] arg3, byte[] arg4) {
        return null;
    }
    default void eraseSDLock() {
    }
    default java.lang.String getSDCardId() {
        return null;
    }
    default int getSDLockState() {
        return 0;
    }
    default int getStorageData() {
        return 0;
    }
    default long getUnlockSdcardDeadline() {
        return 0L;
    }
    default java.util.Map initAeKek() {
        return null;
    }
    default java.util.Map initBeKek() {
        return null;
    }
    default android.os.ParcelFileDescriptor mountDfsFuse(java.lang.String arg0, java.lang.String arg1) {
        return null;
    }
    default int mountTmpStor(java.lang.String arg0, int arg1, int arg2) {
        return 0;
    }
    default long runOplusIdleMaintForground(android.os.storage.IOplusIdleMaintForgroundCallback arg0) {
        return 0L;
    }
    default int setSDLockPassword(java.lang.String arg0) {
        return 0;
    }
    default void storageTracingControl(int arg0) {
    }
    default int umountDfsFuse(java.lang.String arg0) {
        return 0;
    }
    default int unlockSDCard(java.lang.String arg0) {
        return 0;
    }
    default boolean unmountTmpStor(java.lang.String arg0, int arg1) {
        return false;
    }
    default void voldTBExt() {
    }
    public static abstract class Stub extends android.os.Binder implements android.os.storage.IOplusStorageManagerService {
        static final int TRANSACTION_addAuthResultInfo = 15;
        static final int TRANSACTION_clearSDLockPassword = 3;
        static final int TRANSACTION_configDfsFuse = 18;
        static final int TRANSACTION_createOdfsStubVolume = 19;
        static final int TRANSACTION_decryptDek = 14;
        static final int TRANSACTION_destroyOdfsStubVolume = 20;
        static final int TRANSACTION_encryptDek = 13;
        static final int TRANSACTION_eraseSDLock = 8;
        static final int TRANSACTION_getSDCardId = 6;
        static final int TRANSACTION_getSDLockState = 7;
        static final int TRANSACTION_getStorageData = 1;
        static final int TRANSACTION_getUnlockSdcardDeadline = 5;
        static final int TRANSACTION_initAeKek = 11;
        static final int TRANSACTION_initBeKek = 12;
        static final int TRANSACTION_mountDfsFuse = 16;
        static final int TRANSACTION_mountTmpStor = 21;
        static final int TRANSACTION_runOplusIdleMaintForground = 23;
        static final int TRANSACTION_setSDLockPassword = 2;
        static final int TRANSACTION_storageTracingControl = 10;
        static final int TRANSACTION_umountDfsFuse = 17;
        static final int TRANSACTION_unlockSDCard = 4;
        static final int TRANSACTION_unmountTmpStor = 22;
        static final int TRANSACTION_voldTBExt = 9;
        public Stub() {
        }
        public static android.os.storage.IOplusStorageManagerService asInterface(android.os.IBinder arg0) {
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
