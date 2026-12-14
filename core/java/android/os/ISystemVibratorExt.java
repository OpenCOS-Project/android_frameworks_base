package android.os;

@android.annotation.Hide
public interface ISystemVibratorExt {
    default void cancelVibrate() {
    }
    default boolean convertToLinearVibration(int arg0, java.lang.String arg1, android.os.VibrationEffect arg2, android.os.IBinder arg3, android.os.VibrationAttributes arg4) {
        return false;
    }
    default boolean doVibrate(int arg0, java.lang.String arg1, android.os.VibrationEffect arg2) {
        return false;
    }
    default int getVibratorStatus() {
        return 0;
    }
    default int getVibratorTouchStyle() {
        return 0;
    }
    default void init(android.content.Context arg0) {
    }
    default void linearMotorVibrate(int arg0, java.lang.String arg1, int[] arg2, long[] arg3, int arg4, int arg5, java.lang.String arg6, android.os.VibrationAttributes arg7, android.os.IBinder arg8) {
    }
    default void setVibratorStrength(int arg0) {
    }
    default void setVibratorTouchStyle(int arg0) {
    }
}
