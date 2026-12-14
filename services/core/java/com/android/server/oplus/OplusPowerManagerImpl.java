package com.android.server.oplus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.view.Display;

import com.android.internal.display.BrightnessSynchronizer;
import com.oplus.os.IOplusScreenStatusListener;

public class OplusPowerManagerImpl extends android.os.IOplusPowerManager.Stub {
    private final Context mContext;
    private final RemoteCallbackList<IOplusScreenStatusListener> mListeners =
            new RemoteCallbackList<>();
    private long mMinScreenOffTimeout;

    public OplusPowerManagerImpl(Context context) {
        mContext = context;
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_SCREEN_ON);
        filter.addAction(Intent.ACTION_SCREEN_OFF);
        mContext.registerReceiver(new BroadcastReceiver() {
            @Override
            public void onReceive(Context receiverContext, Intent intent) {
                notifyScreenStatus(Intent.ACTION_SCREEN_ON.equals(intent.getAction()));
            }
        }, filter);
    }

    private PowerManager powerManager() {
        return mContext.getSystemService(PowerManager.class);
    }

    private void notifyScreenStatus(boolean screenOn) {
        int count = mListeners.beginBroadcast();
        for (int i = 0; i < count; i++) {
            try {
                if (screenOn) {
                    mListeners.getBroadcastItem(i).onScreenOn();
                } else {
                    mListeners.getBroadcastItem(i).onScreenOff();
                }
            } catch (RemoteException e) {
            }
        }
        mListeners.finishBroadcast();
    }

    private int brightnessSetting(int floatRes, int intRes) {
        float value = mContext.getResources().getFloat(floatRes);
        if (value < 0 || Float.isNaN(value)) {
            return mContext.getResources().getInteger(intRes);
        }
        return BrightnessSynchronizer.brightnessFloatToInt(value);
    }

    @Override
    public void registerScreenStatusListener(IOplusScreenStatusListener listener) {
        if (listener != null) {
            mListeners.register(listener);
        }
    }

    @Override
    public void unregisterScreenStatusListener(IOplusScreenStatusListener listener) {
        if (listener != null) {
            mListeners.unregister(listener);
        }
    }

    @Override
    public boolean setMinScreenOffTimeout(long timeout) {
        mMinScreenOffTimeout = timeout;
        return true;
    }

    @Override
    public long getMinScreenOffTimeout() {
        return mMinScreenOffTimeout;
    }

    @Override
    public boolean isScreenStayAwake() {
        return false;
    }

    @Override
    public void disableScreenStayAwakeOfApp(boolean disable, int uid) {
    }

    @Override
    public boolean getDisplayAodStatus() {
        DisplayManager displayManager = mContext.getSystemService(DisplayManager.class);
        if (displayManager == null) {
            return false;
        }
        Display display = displayManager.getDisplay(Display.DEFAULT_DISPLAY);
        if (display == null) {
            return false;
        }
        int state = display.getState();
        return state == Display.STATE_DOZE || state == Display.STATE_DOZE_SUSPEND;
    }

    @Override
    public int getMinBrightness() {
        return getMinimumScreenBrightnessSetting();
    }

    @Override
    public int getMaxBrightness() {
        return getMaximumScreenBrightnessSetting();
    }

    @Override
    public int getDefaultBrightness() {
        return getDefaultScreenBrightnessSetting();
    }

    @Override
    public float[] getDisplaysBrightnessByNit(float nit) {
        return new float[] {(float) getDefaultScreenBrightnessSetting()};
    }

    @Override
    public int getMinimumScreenBrightnessSetting() {
        return brightnessSetting(
                com.android.internal.R.dimen.config_screenBrightnessSettingMinimumFloat,
                com.android.internal.R.integer.config_screenBrightnessSettingMinimum);
    }

    @Override
    public int getMaximumScreenBrightnessSetting() {
        return brightnessSetting(
                com.android.internal.R.dimen.config_screenBrightnessSettingMaximumFloat,
                com.android.internal.R.integer.config_screenBrightnessSettingMaximum);
    }

    @Override
    public int getDefaultScreenBrightnessSetting() {
        return brightnessSetting(
                com.android.internal.R.dimen.config_screenBrightnessSettingDefaultFloat,
                com.android.internal.R.integer.config_screenBrightnessSettingDefault);
    }

    @Override
    public void setFlashing(int arg0, int arg1, int arg2, int arg3, int arg4) {
    }

    @Override
    public void shutdown(boolean confirm, String reason, boolean wait) {
        powerManager().shutdown(confirm, reason, wait);
    }

    @Override
    public void goToSleep(long time) {
        powerManager().goToSleep(time);
    }

    @Override
    public void reboot(String reason) {
        powerManager().reboot(reason);
    }

    @Override
    public boolean setPowerSaveModeEnabled(boolean enabled) {
        return powerManager().setPowerSaveModeEnabled(enabled);
    }

    @Override
    public int getLastSleepReason() {
        return powerManager().getLastSleepReason();
    }

    @Override
    public void userActivity(long time, int event, int flags) {
        powerManager().userActivity(time, event, flags);
    }

    @Override
    public int getTimerCount(int arg0, int arg1) {
        return 0;
    }

    @Override
    public double getAppPowerConsumed(int uid) {
        return 0;
    }

    @Override
    public void setPocketWhenProx(boolean enabled, IBinder token) {
    }

    @Override
    public void wakeUp(int reason, String details, long time, Bundle bundle) {
        powerManager().wakeUp(time, reason, details);
    }
}
