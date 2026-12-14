package android.media;

@android.annotation.Hide
public interface IRingtoneManagerExt {
    java.lang.String CALENDAR_REMINDER_SOUND = "calendar_sound";
    java.lang.String NOTIFICATION_SOUND_SIM2 = "notification_sim2";
    java.lang.String OPLUS_SMS_NOTIFICATION_SOUND = "oplus_customize_sms_notification_sound";
    java.lang.String RINGTONE_CACHE_PATH = "ringtone_cache_path";
    java.lang.String RINGTONE_CACHE_PATH_SIM2 = "ringtone_cache_path_sim2";
    java.lang.String RINGTONE_CACHE_SIM2 = "ringtone_cache_sim2";
    java.lang.String RINGTONE_CACHE_TITLE = "ringtone_cache_title";
    java.lang.String RINGTONE_CACHE_TITLE_SIM2 = "ringtone_cache_title_sim2";
    java.lang.String RINGTONE_SIM2 = "ringtone_sim2";
    int TYPE_ALARM = 4;
    int TYPE_NOTIFICATION = 2;
    int TYPE_NOTIFICATION_CALENDAR = 32;
    int TYPE_NOTIFICATION_SIM2 = 16;
    int TYPE_NOTIFICATION_SMS = 8;
    int TYPE_RINGTONE = 1;
    int TYPE_RINGTONE_SIM2 = 64;
    default void clearDefaultRingtonesHistory(android.content.Context arg0) {
    }
    default android.util.Pair getRingtoneTitlePath(android.content.Context arg0, android.net.Uri arg1) {
        return null;
    }
    default void hookforMediaProviderCustomized(android.content.Context arg0) {
    }
    default boolean isComponentVersionChange(android.content.Context arg0) {
        return false;
    }
    default boolean isCustomDefaultRingtoneNeeded(android.content.Context arg0) {
        return false;
    }
    default void putSettingRingCacheTitleAndPath(android.content.Context arg0, int arg1, java.lang.String arg2, java.lang.String arg3) {
    }
    default void setOplusDefaultRingtoneUriIfNotSet(android.content.Context arg0, int arg1, java.lang.String arg2, java.lang.String arg3) {
    }
    default void setRingtoneUriAgainIfNeeded(android.content.Context arg0, java.lang.String arg1, android.net.Uri arg2, int arg3) {
    }
    default void setRingtonesUri(android.content.Context arg0, int arg1, android.net.Uri arg2) {
    }
    default void updateRingtoneUriIfNeeded(android.content.Context arg0, int arg1, java.lang.String arg2) {
    }
}
