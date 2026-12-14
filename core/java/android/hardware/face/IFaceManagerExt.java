package android.hardware.face;

@android.annotation.Hide
public interface IFaceManagerExt {
    default int getFaceMaxTemplates(android.content.Context arg0) {
        return 0;
    }
    default boolean isRepeatFaceAcquireInfo(int arg0) {
        return false;
    }
}
