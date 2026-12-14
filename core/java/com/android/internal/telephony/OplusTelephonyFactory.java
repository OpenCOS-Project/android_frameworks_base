package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public final class OplusTelephonyFactory {
    private static final OplusTelephonyFactory INSTANCE = new OplusTelephonyFactory();

    private OplusTelephonyFactory() {
    }

    public static OplusTelephonyFactory getInstance() {
        return INSTANCE;
    }

    public IOplusCommonFeature getFeature(IOplusCommonFeature fallback, Object... args) {
        return fallback;
    }

    public static IOplusCommonFeature getFeatureFromCache(int phoneId, IOplusCommonFeature fallback) {
        return fallback;
    }
}
