package android.media;

@android.annotation.Hide
public interface IAudioManagerExt {
    default android.media.AudioDeviceInfo[] checkDevices(int arg0, android.media.AudioDeviceInfo[] arg1) {
        return null;
    }
    default boolean getDebugLog() {
        return false;
    }
    default java.lang.String getParametersForCommonExtends(java.lang.String arg0) {
        return null;
    }
    default int getSteplessVolCompliantIndex(int arg0, int arg1, boolean arg2, java.lang.String arg3) {
        return 0;
    }
    default void init(android.content.Context arg0) {
    }
    default boolean isBluetoothA2dpOnCacheAPP() {
        return false;
    }
    default java.util.List oplusGetAudioDevicesForAttributes(android.content.Context arg0, android.media.AudioAttributes arg1) {
        return null;
    }
    default int oplusGetStreamMaxVolume(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int oplusGetStreamVolume(android.content.Context arg0, int arg1) {
        return 0;
    }
    default boolean setBluetoothScoOnPermission() {
        return false;
    }
    default void setLogDump() {
    }
    default void setLogOff() {
    }
    default void setLogOn() {
    }
    default boolean setMicrophoneMutePermission(android.content.Context arg0) {
        return false;
    }
    default boolean setParametersForCommonExtends(java.lang.String arg0) {
        return false;
    }
    default boolean setParametersPermission(android.content.Context arg0, java.lang.String arg1) {
        return false;
    }
    default boolean setRingerModePermission(android.content.Context arg0, int arg1) {
        return false;
    }
    default boolean setStreamVolumePermission(android.content.Context arg0, int arg1) {
        return false;
    }
}
