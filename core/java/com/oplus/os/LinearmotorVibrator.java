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
}
