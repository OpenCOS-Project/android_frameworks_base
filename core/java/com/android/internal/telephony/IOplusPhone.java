package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusPhone extends IOplusCommonFeature {
    IOplusPhone DEFAULT = new IOplusPhone() {};

    default void exitScbm() {
    }

    default int getEsimGpio() {
        return 0;
    }

    default String[] getLteCdmaImsi(int arg0) {
        return null;
    }

    default boolean isExitScbmFeatureSupported() {
        return false;
    }

    default boolean isInScbm() {
        return false;
    }

    default boolean isTestCard() {
        return false;
    }

    default int setEsimGpio(int arg0) {
        return 0;
    }

    default int setHotswap() {
        return 0;
    }

    default int setUimPower(int arg0) {
        return 0;
    }

    default void videoScreenOperation(int arg0, int arg1, String arg2, String arg3) {
    }
}
