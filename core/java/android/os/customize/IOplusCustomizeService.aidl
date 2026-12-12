package android.os.customize;

/** @hide */
interface IOplusCustomizeService {
    IBinder getDeviceManagerServiceByName(String arg0);
    void checkPermission();
    boolean isPlatformSigned(int arg0);
    boolean isOTAUpdated();
    boolean isSimUnlockedState();
    int readBusinessFlag();
    void writeBusinessFlag(int arg0);
}
