package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusCallManager extends IOplusCommonFeature {
    IOplusCallManager DEFAULT = new IOplusCallManager() {};

    default void setEccMode(
            int arg0, String arg1, int arg2, int arg3, int arg4, android.os.Message arg5) {
    }

    default void triggerModeSwitchByEcc(int arg0, int arg1, android.os.Message arg2) {
    }
}
