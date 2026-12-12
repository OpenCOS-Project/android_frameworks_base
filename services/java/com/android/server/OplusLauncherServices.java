package com.android.server;

import android.content.Context;
import android.os.ServiceManager;
import android.os.SystemProperties;

public class OplusLauncherServices {
    public static void publish(Context context) {
        if (!SystemProperties.getBoolean("ro.config.oplus_launcher", false)) {
            return;
        }
        ServiceManager.addService("OPLUSExService", new OplusExService());
        ServiceManager.addService("oplus_vrr_service", new OPlusRefreshRateService());
    }
}
