package android.os;

import android.os.Bundle;
import android.os.IBinder;
import com.oplus.os.IOplusScreenStatusListener;

/** @hide */
interface IOplusPowerManager {
    void registerScreenStatusListener(in IOplusScreenStatusListener arg0);
    void unregisterScreenStatusListener(in IOplusScreenStatusListener arg0);
    boolean setMinScreenOffTimeout(long arg0);
    long getMinScreenOffTimeout();
    boolean isScreenStayAwake();
    void disableScreenStayAwakeOfApp(boolean arg0, int arg1);
    boolean getDisplayAodStatus();
    int getMinBrightness();
    int getMaxBrightness();
    int getDefaultBrightness();
    float[] getDisplaysBrightnessByNit(float arg0);
    int getMinimumScreenBrightnessSetting();
    int getMaximumScreenBrightnessSetting();
    int getDefaultScreenBrightnessSetting();
    void setFlashing(int arg0, int arg1, int arg2, int arg3, int arg4);
    void shutdown(boolean arg0, String arg1, boolean arg2);
    void goToSleep(long arg0);
    void reboot(String arg0);
    boolean setPowerSaveModeEnabled(boolean arg0);
    int getLastSleepReason();
    void userActivity(long arg0, int arg1, int arg2);
    int getTimerCount(int arg0, int arg1);
    double getAppPowerConsumed(int arg0);
    void setPocketWhenProx(boolean arg0, IBinder arg1);
    void wakeUp(int arg0, String arg1, long arg2, in Bundle arg3);
}
