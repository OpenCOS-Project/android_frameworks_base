package com.android.ims;

@android.annotation.Hide
public interface IImsManagerWrapper {
    default boolean getBooleanCarrierConfig(String arg0) {
        return false;
    }

    default android.telephony.CarrierConfigManager getCarrierConfigManager() {
        return null;
    }

    default android.content.Context getContext() {
        return null;
    }

    default java.util.concurrent.Executor getExecutor() {
        return null;
    }

    default int getPhoneId() {
        return 0;
    }
}
