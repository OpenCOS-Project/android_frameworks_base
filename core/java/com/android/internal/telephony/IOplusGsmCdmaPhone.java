package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusGsmCdmaPhone extends IOplusCommonFeature {
    IOplusGsmCdmaPhone DEFAULT = new IOplusGsmCdmaPhone() {};

    default String getIccCardType() {
        return null;
    }

    default void registerForCrssSuppServiceNotification(
            android.os.Handler arg0, int arg1, Object arg2) {
    }

    default void unregisterForCrssSuppServiceNotification(android.os.Handler arg0) {
    }
}
