package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusNetworkManager extends IOplusCommonFeature {
    IOplusNetworkManager DEFAULT = new IOplusNetworkManager() {};

    default void getCurrentPOLList(int arg0, android.os.Message arg1) {
    }

    default void getPOLCapability(int arg0, android.os.Message arg1) {
    }

    default void setPOLEntry(int arg0, int arg1, String arg2, int arg3, android.os.Message arg4) {
    }
}
