package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusRadioManager extends IOplusCommonFeature {
    IOplusRadioManager DEFAULT = new IOplusRadioManager() {};

    default void forceRefreshSimState(boolean arg0, int arg1) {
    }

    default boolean isModemPowerOff(int arg0) {
        return false;
    }

    default boolean isPowerOnFeatureAllClosed() {
        return false;
    }

    default void notifyAirplaneModeChange(boolean arg0) {
    }

    default void notifySimModeChange(boolean arg0, int arg1) {
    }

    default void registerForRadioPowerChange(android.os.Handler arg0, int arg1, Object arg2) {
    }

    default void sendRequestBeforeSetRadioPower(boolean arg0, int arg1) {
    }

    default int setRadioPower(boolean arg0, int arg1) {
        return 0;
    }

    default void setSilentRebootPropertyForAllModem(String arg0) {
    }

    default void unregisterForRadioPowerChange(android.os.Handler arg0) {
    }
}
