package com.oplus.os;

@android.annotation.Hide
public interface ILinearmotorVibratorService extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "com.oplus.os.ILinearmotorVibratorService";

    abstract class Stub extends android.os.Binder implements ILinearmotorVibratorService {
        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ILinearmotorVibratorService asInterface(android.os.IBinder binder) {
            if (binder == null) {
                return null;
            }
            android.os.IInterface local = binder.queryLocalInterface(DESCRIPTOR);
            return local instanceof ILinearmotorVibratorService
                    ? (ILinearmotorVibratorService) local : null;
        }

        @Override
        public android.os.IBinder asBinder() {
            return this;
        }
    }

    void cancelVibrate(com.oplus.os.WaveformEffect arg0, android.os.IBinder arg1);

    boolean checkRichtapBlackList(java.lang.String arg0);

    int getSettingsNotificationEffectStrength();

    int getSettingsRingtoneEffectStrength();

    int getSettingsTouchEffectStrength();

    int getVibratorStatus();

    int getVibratorTouchStyle();

    void setVibratorStrength(int arg0);

    void setVibratorTouchStyle(int arg0);

    void updateVibrationAmplitude(int arg0, java.lang.String arg1, float arg2);

    void vibrate(int arg0, java.lang.String arg1, com.oplus.os.WaveformEffect arg2, android.os.IBinder arg3);
}
