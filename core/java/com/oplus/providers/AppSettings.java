package com.oplus.providers;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.res.Configuration;
import android.net.Uri;
import android.provider.BaseColumns;
import android.provider.Settings;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** @hide */
public class AppSettings implements BaseColumns {
    public static final String AUTHORITY = "com.oplus.appplatform.settings";
    public static final String SCHEME = "content://";
    public static final String TAG = "AppSettings";
    public static final String CALL_METHOD_TAG_KEY = "_tag";
    public static final String FONT_SCALE = "font_scale";
    public static final String SYSTEM_LOCALES = "system_locales";
    public static final float DEFAULT_FONT_SCALE = 1.0f;

    private static Object getAuthority() {
        return AUTHORITY;
    }

    static String a() {
        return AUTHORITY;
    }

    static String access$000() {
        return AUTHORITY;
    }

    public static class NameValueTable implements BaseColumns {
        public static final String NAME = "name";
        public static final String VALUE = "value";

        public static Uri getUriFor(Uri uri, String name) {
            return Uri.withAppendedPath(uri, name);
        }

        public static boolean putString(ContentResolver resolver, Uri uri, String name,
                String value) {
            try {
                ContentValues values = new ContentValues();
                values.put(NAME, name);
                values.put(VALUE, value);
                resolver.insert(uri, values);
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    }

    private interface Table {
        String getString(ContentResolver resolver, String name);

        boolean putString(ContentResolver resolver, String name, String value);
    }

    private abstract static class BaseTable extends NameValueTable {
        static String getString(Table table, ContentResolver resolver, String name) {
            return table.getString(resolver, name);
        }

        static int getInt(Table table, ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            String value = table.getString(resolver, name);
            if (value == null) {
                throw new Settings.SettingNotFoundException(name);
            }
            return Integer.parseInt(value);
        }

        static int getInt(Table table, ContentResolver resolver, String name, int def) {
            try {
                return getInt(table, resolver, name);
            } catch (Settings.SettingNotFoundException | NumberFormatException e) {
                return def;
            }
        }

        static long getLong(Table table, ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            String value = table.getString(resolver, name);
            if (value == null) {
                throw new Settings.SettingNotFoundException(name);
            }
            return Long.parseLong(value);
        }

        static long getLong(Table table, ContentResolver resolver, String name, long def) {
            try {
                return getLong(table, resolver, name);
            } catch (Settings.SettingNotFoundException | NumberFormatException e) {
                return def;
            }
        }

        static float getFloat(Table table, ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            String value = table.getString(resolver, name);
            if (value == null) {
                throw new Settings.SettingNotFoundException(name);
            }
            return Float.parseFloat(value);
        }

        static float getFloat(Table table, ContentResolver resolver, String name, float def) {
            try {
                return getFloat(table, resolver, name);
            } catch (Settings.SettingNotFoundException | NumberFormatException e) {
                return def;
            }
        }

        static boolean putInt(Table table, ContentResolver resolver, String name, int value) {
            return table.putString(resolver, name, Integer.toString(value));
        }

        static boolean putLong(Table table, ContentResolver resolver, String name, long value) {
            return table.putString(resolver, name, Long.toString(value));
        }

        static boolean putFloat(Table table, ContentResolver resolver, String name, float value) {
            return table.putString(resolver, name, Float.toString(value));
        }
    }

    public static final class Secure extends BaseTable {
        public static final Uri CONTENT_URI = Uri.parse(SCHEME + AUTHORITY + "/secure");
        private static final String PATH = "/secure";
        private static final String URI_STRING = SCHEME + AUTHORITY + PATH;
        private static final String CALL_METHOD_GET_SECURE = "GET_secure";
        private static final String CALL_METHOD_PUT_SECURE = "PUT_secure";

        private static final Table TABLE = new Table() {
            @Override
            public String getString(ContentResolver resolver, String name) {
                return Settings.Secure.getString(resolver, name);
            }

            @Override
            public boolean putString(ContentResolver resolver, String name, String value) {
                return Settings.Secure.putString(resolver, name, value);
            }
        };

        public static Uri getUriFor(String name) {
            return getUriFor(CONTENT_URI, name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return getString(TABLE, resolver, name);
        }

        public static String getStringForUser(ContentResolver resolver, String name, int userId) {
            return Settings.Secure.getStringForUser(resolver, name, userId);
        }

        public static int getInt(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getInt(TABLE, resolver, name);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return getInt(TABLE, resolver, name, def);
        }

        public static long getLong(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getLong(TABLE, resolver, name);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return getLong(TABLE, resolver, name, def);
        }

        public static float getFloat(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getFloat(TABLE, resolver, name);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return getFloat(TABLE, resolver, name, def);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return TABLE.putString(resolver, name, value);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return Settings.Secure.putInt(resolver, name, value);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return putLong(TABLE, resolver, name, value);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return putFloat(TABLE, resolver, name, value);
        }

        public static void getConfiguration(ContentResolver resolver, Configuration outConfig) {
            Settings.System.getConfiguration(resolver, outConfig);
        }

        public static boolean putConfiguration(ContentResolver resolver, Configuration config) {
            return Settings.System.putConfiguration(resolver, config);
        }
    }

    public static final class Global extends BaseTable {
        public static final Uri CONTENT_URI = Uri.parse(SCHEME + AUTHORITY + "/global");
        private static final String PATH = "/global";
        private static final String URI_STRING = SCHEME + AUTHORITY + PATH;
        private static final String CALL_METHOD_GET_GLOBAL = "GET_global";
        private static final String CALL_METHOD_PUT_GLOBAL = "PUT_global";

        private static final Table TABLE = new Table() {
            @Override
            public String getString(ContentResolver resolver, String name) {
                return Settings.Global.getString(resolver, name);
            }

            @Override
            public boolean putString(ContentResolver resolver, String name, String value) {
                return Settings.Global.putString(resolver, name, value);
            }
        };

        public static Uri getUriFor(String name) {
            return getUriFor(CONTENT_URI, name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return getString(TABLE, resolver, name);
        }

        public static String getStringForUser(ContentResolver resolver, String name, int userId) {
            return Settings.Global.getStringForUser(resolver, name, userId);
        }

        public static int getInt(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getInt(TABLE, resolver, name);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return getInt(TABLE, resolver, name, def);
        }

        public static long getLong(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getLong(TABLE, resolver, name);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return getLong(TABLE, resolver, name, def);
        }

        public static float getFloat(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getFloat(TABLE, resolver, name);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return getFloat(TABLE, resolver, name, def);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return TABLE.putString(resolver, name, value);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return putInt(TABLE, resolver, name, value);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return putLong(TABLE, resolver, name, value);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return putFloat(TABLE, resolver, name, value);
        }

        public static void getConfiguration(ContentResolver resolver, Configuration outConfig) {
            Settings.System.getConfiguration(resolver, outConfig);
        }

        public static boolean putConfiguration(ContentResolver resolver, Configuration config) {
            return Settings.System.putConfiguration(resolver, config);
        }
    }

    public static final class System extends BaseTable {
        public static final Uri CONTENT_URI = Uri.parse(SCHEME + AUTHORITY + "/system");
        private static final String PATH = "/system";
        private static final String URI_STRING = SCHEME + AUTHORITY + PATH;
        private static final String CALL_METHOD_GET_SYSTEM = "GET_system";
        private static final String CALL_METHOD_PUT_SYSTEM = "PUT_system";

        private static final Table TABLE = new Table() {
            @Override
            public String getString(ContentResolver resolver, String name) {
                return Settings.System.getString(resolver, name);
            }

            @Override
            public boolean putString(ContentResolver resolver, String name, String value) {
                return Settings.System.putString(resolver, name, value);
            }
        };

        public static Uri getUriFor(String name) {
            return getUriFor(CONTENT_URI, name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return getString(TABLE, resolver, name);
        }

        public static String getStringForUser(ContentResolver resolver, String name, int userId) {
            return Settings.System.getStringForUser(resolver, name, userId);
        }

        public static int getInt(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getInt(TABLE, resolver, name);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return getInt(TABLE, resolver, name, def);
        }

        public static long getLong(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getLong(TABLE, resolver, name);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return getLong(TABLE, resolver, name, def);
        }

        public static float getFloat(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getFloat(TABLE, resolver, name);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return getFloat(TABLE, resolver, name, def);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return TABLE.putString(resolver, name, value);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return putInt(TABLE, resolver, name, value);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return putLong(TABLE, resolver, name, value);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return putFloat(TABLE, resolver, name, value);
        }

        public static void getConfiguration(ContentResolver resolver, Configuration outConfig) {
            Settings.System.getConfiguration(resolver, outConfig);
        }

        public static boolean putConfiguration(ContentResolver resolver, Configuration config) {
            return Settings.System.putConfiguration(resolver, config);
        }
    }

    public static final class Nonpersist extends BaseTable {
        public static final Uri CONTENT_URI = Uri.parse(SCHEME + AUTHORITY + "/nonpersist");
        private static final String PATH = "/nonpersist";
        private static final String URI_STRING = SCHEME + AUTHORITY + PATH;
        private static final String CALL_METHOD_GET_NONPERSIST = "GET_nonpersist";
        private static final String CALL_METHOD_PUT_NONPERSIST = "PUT_nonpersist";

        private static final Map<String, String> VALUES = new ConcurrentHashMap<>();

        private static final Table TABLE = new Table() {
            @Override
            public String getString(ContentResolver resolver, String name) {
                return VALUES.get(name);
            }

            @Override
            public boolean putString(ContentResolver resolver, String name, String value) {
                if (value == null) {
                    VALUES.remove(name);
                } else {
                    VALUES.put(name, value);
                }
                return true;
            }
        };

        public static Uri getUriFor(String name) {
            return getUriFor(CONTENT_URI, name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return getString(TABLE, resolver, name);
        }

        public static String getStringForUser(ContentResolver resolver, String name, int userId) {
            return getString(TABLE, resolver, name);
        }

        public static int getInt(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getInt(TABLE, resolver, name);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return getInt(TABLE, resolver, name, def);
        }

        public static long getLong(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getLong(TABLE, resolver, name);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return getLong(TABLE, resolver, name, def);
        }

        public static float getFloat(ContentResolver resolver, String name)
                throws Settings.SettingNotFoundException {
            return getFloat(TABLE, resolver, name);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return getFloat(TABLE, resolver, name, def);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return TABLE.putString(resolver, name, value);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return putInt(TABLE, resolver, name, value);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return putLong(TABLE, resolver, name, value);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return putFloat(TABLE, resolver, name, value);
        }

        public static void getConfiguration(ContentResolver resolver, Configuration outConfig) {
            Settings.System.getConfiguration(resolver, outConfig);
        }

        public static boolean putConfiguration(ContentResolver resolver, Configuration config) {
            return Settings.System.putConfiguration(resolver, config);
        }
    }
}
