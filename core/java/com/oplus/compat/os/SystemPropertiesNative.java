package com.oplus.compat.os;

@android.annotation.Hide
public class SystemPropertiesNative {
    public static boolean getBoolean(String key, boolean def) {
        return android.os.SystemProperties.getBoolean(key, def);
    }

    public static String get(String key, String def) {
        return android.os.SystemProperties.get(key, def);
    }

    public static int getInt(String key, int def) {
        return android.os.SystemProperties.getInt(key, def);
    }

    public static long getLong(String key, long def) {
        return android.os.SystemProperties.getLong(key, def);
    }

    public static java.lang.String get(java.lang.String arg0) {
        return "";
    }

    public static void set(java.lang.String arg0, java.lang.String arg1) {
    }

    private static void setCompat(java.lang.String arg0, java.lang.String arg1) {
    }
}
