package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusServiceStateTracker extends IOplusCommonFeature {
    IOplusServiceStateTracker DEFAULT = new IOplusServiceStateTracker() {};

    default String getLocatedPlmn() {
        return null;
    }
}
