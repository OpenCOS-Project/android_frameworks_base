package com.oplus.os;

import android.content.Context;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;

/** @hide */
public class LinearmotorVibrator extends Vibrator {
    private final Context mContext;

    public LinearmotorVibrator(Context context) {
        mContext = context;
        mService = null;
    }

    public void vibrate(WaveformEffect effect) {
    }

    @Override
    public boolean hasVibrator() {
        return false;
    }

    @Override
    public boolean hasAmplitudeControl() {
        return false;
    }

    @Override
    public void vibrate(int uid, String opPkg, VibrationEffect vibe, String reason,
            VibrationAttributes attributes) {
    }

    @Override
    public void cancel() {
    }

    @Override
    public void cancel(int usageFilter) {
    }

    public static final java.lang.String FEATURE_WAVEFORM_VIBRATOR = "oplus.software.vibrator_lmvibrator";

    public static final java.lang.String LINEARMOTORVIBRATOR_SERVICE = "linearmotor";

    public static final int VIBRATION_EFFECT_DEFAULT_STRENGTH = -1;

    public static final int VIBRATION_EFFECT_NOT_REPEAT = -1;

    public static final int VIBRATION_EFFECT_REPEAT = 0;

    public static final int VIBRATION_EFFECT_STRENGTH_MAX = 2400;

    public LinearmotorVibrator(android.content.Context arg0, com.oplus.os.ILinearmotorVibratorService arg1) {
        this.mContext = arg0;
        this.mService = arg1;
    }

    public void cancelVibrate(com.oplus.os.WaveformEffect arg0) {
    }

    public android.os.VibrationEffect createWaveformEffect(int arg0, int arg1, int arg2) {
        return null;
    }

    public android.os.VibrationEffect createWaveformEffect(java.lang.String arg0, int arg1, int arg2) {
        return null;
    }

    public int getSettingsNotificationEffectStrength() {
        return 0;
    }

    public int getSettingsRingtoneEffectStrength() {
        return 0;
    }

    public int getSettingsTouchEffectStrength() {
        return 0;
    }

    public int getVibratorStatus() {
        return 0;
    }

    public int getVibratorTouchStyle() {
        return 0;
    }

    public void setVibratorStrength(int arg0) {
    }

    public void setVibratorTouchStyle(int arg0) {
    }

    public void updateVibrationAmplitude(float arg0) {
    }

    public void vibrate(android.os.VibrationEffect arg0, java.lang.String arg1, android.os.VibrationAttributes arg2) {
    }

    private final com.oplus.os.ILinearmotorVibratorService mService;
}
