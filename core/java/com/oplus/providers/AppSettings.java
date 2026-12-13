package com.oplus.providers;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.BaseColumns;
import android.provider.Settings;

/** @hide */
public class AppSettings implements BaseColumns {
    public static class NameValueTable implements BaseColumns {
        public static final String NAME = "name";
        public static final String VALUE = "value";
    }

    public static class Secure extends NameValueTable {
        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return Settings.Secure.putInt(resolver, name, value);
        }
    }
}
