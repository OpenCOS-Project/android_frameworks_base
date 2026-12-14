package android.os;

@android.annotation.Hide
public interface IVibratorExt {
    default boolean vibrate(java.lang.String arg0, android.os.VibrationEffect arg1) {
        return false;
    }
    default boolean vibrate(java.lang.String arg0, android.os.VibrationEffect arg1, android.media.AudioAttributes arg2) {
        return false;
    }
}
