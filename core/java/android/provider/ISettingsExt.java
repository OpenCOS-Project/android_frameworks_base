package android.provider;

@android.annotation.Hide
public interface ISettingsExt {
    java.lang.String ACCELEROMETER_ROTATION_SECONDARY = "accelerometer_rotation_secondary";
    java.lang.String PACKAGE_DEVICE_POLICY_NAME = "android.devicepolicy";
    java.lang.String PACKAGE_GOOGLE_ASSISTAN_NAME = "com.google.android.googlequicksearchbox";
    java.lang.String PACKAGE_TALKBACK_NAME = "com.google.android.marvin.talkback";
    java.lang.String SCREEN_AUTO_BRIGHTNESS_ADJ_TALKBACK = "screen_auto_brightness_adj_talkback";
    int SCREEN_BRIGHTNESS_ASSISTAN_MAX = 100;
    int SCREEN_BRIGHTNESS_ASSISTAN_MIN = 0;
    java.lang.String SCREEN_BRIGHTNESS_TALKBACK_MAX = "sys.internal.screen_brightness_talkback_max";
    java.lang.String SCREEN_BRIGHTNESS_TALKBACK_MIN = "sys.internal.screen_brightness_talkback_min";
    int T_SCREEN_BRIGHTNESS_TALKBACK_MAX = 255;
    int T_SCREEN_BRIGHTNESS_TALKBACK_MIN = 1;
    default void addKeyToPublicSettings(java.util.Set arg0) {
    }
    default int getAutoBrightnessValueForUser(android.content.ContentResolver arg0, java.lang.String arg1, java.lang.String arg2) {
        return 0;
    }
    default int getAutoBrightnessValueForUserWithDef(android.content.ContentResolver arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        return 0;
    }
    default int putAutoBrightnessValueForUser(android.content.ContentResolver arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        return 0;
    }
    default java.lang.String putStringForAssistant(android.content.ContentResolver arg0, java.lang.String arg1, java.lang.String arg2) {
        return null;
    }
    default void recordAdbDebugSwitchToStampDb(android.content.ContentResolver arg0, java.lang.String arg1, int arg2, boolean arg3) {
    }
    default int redirectUserIfNeeded(int arg0, java.lang.String arg1) {
        return 0;
    }
}
