package com.oplus.vrr;

import android.os.ServiceManager;

@android.annotation.Hide
public final class OPlusRefreshRateManager {
    private OPlusRefreshRateManager() {}

    public static IOPlusRefreshRate getDefault() {
        return IOPlusRefreshRate.Stub.asInterface(ServiceManager.getService("oplus_vrr_service"));
    }
}
