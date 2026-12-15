package com.android.server;

import android.os.SystemProperties;
import android.util.Log;

import java.lang.reflect.Method;

public final class OplusExt {
    private static final String TAG = "OplusExt";
    private static boolean sRegistriesLoaded;

    private OplusExt() {}

    public static Object create(String family, String ifaceName, Object host) {
        if (!SystemProperties.getBoolean("persist.opencolor.ext.enable", true)
                || !SystemProperties.getBoolean("persist.opencolor.ext." + family, true)) {
            Log.i(TAG, family + " " + ifaceName + " disabled by property");
            return null;
        }
        ensureRegistriesLoaded();
        try {
            Class<?> iface = Class.forName(ifaceName);
            Class<?> loader = Class.forName("system.ext.loader.core.ExtLoader");
            Method createOrNull = loader.getMethod("createOrNull", Class.class, Object.class);
            Object ext = createOrNull.invoke(null, iface, host);
            if (ext == null) {
                Log.w(TAG, family + " " + ifaceName + " no creator or creation failed");
                return null;
            }
            Log.i(TAG, family + " " + ifaceName + " registered " + ext.getClass().getName());
            return ext;
        } catch (Throwable t) {
            Log.e(TAG, family + " " + ifaceName + " registration failed", t);
            return null;
        }
    }

    public static Object createStatic(String family, String ifaceName) {
        return create(family, ifaceName, null);
    }

    private static void ensureRegistriesLoaded() {
        synchronized (OplusExt.class) {
            if (sRegistriesLoaded) {
                return;
            }
            sRegistriesLoaded = true;
        }
        loadRegistry("system.ext.registry.BaseServicesCoreRegistry");
        loadRegistry("system.ext.registry.BiometricsServicesCoreRegistry");
    }

    private static void loadRegistry(String name) {
        try {
            Class.forName(name);
            Log.i(TAG, "loaded " + name);
        } catch (Throwable t) {
            Log.e(TAG, "failed to load " + name, t);
        }
    }
}
