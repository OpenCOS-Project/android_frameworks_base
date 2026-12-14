package android.os;

@android.annotation.Hide
public interface IStrictModeExt {
    int DETECT_THREAD_BINDER_CALL = 2048;
    int DETECT_THREAD_BIND_SERVICE = 512;
    int DETECT_THREAD_CONTENT_PROVIDER = 1024;
    int DETECT_THREAD_LONG_BINDER_CALL = 16384;
    int DETECT_THREAD_LONG_MONITOR_LOCK = 32768;
    int DETECT_THREAD_LOOPER_MSG = 4096;
    int DETECT_THREAD_REGISTER_RECEIVER = 256;
    int DETECT_THREAD_SLOW_LOOPER_MSG = 8192;
    int FLAG_ANDROID_LOG = 1;
    int FLAG_SYSTRACE = 2;
    java.lang.String LOCAL_MAX_PER_LOOP_PROPERTY = "persist.sys.max.per.loop";
    java.lang.String LOCAL_MSG_DELIVERY_PROPERTY = "persist.sys.msg.delivery.threshold";
    java.lang.String LOCAL_MSG_DISPATCH_PROPERTY = "persist.sys.msg.dispatch.threshold";
    java.lang.String LOCAL_PERFMONITOR_PROPERTY = "persist.sys.strictmode.LocalPerfMonitor";
    java.lang.String LOCAL_STRICTMODE_DEBUG_PROPERTY = "persist.sys.strictmode.debug";
    java.lang.String LOCAL_STRICTMODE_MONITOR_PACKAGE_PROPERTY = "persist.sys.strictmode.monitor.package";
    java.lang.String PKG_START_WITH_COLOROS = "com.coloros.";
    java.lang.String PKG_START_WITH_HEYTAP = "com.heytap.";
    java.lang.String PKG_START_WITH_NEARME = "com.nearme.";
    java.lang.String PKG_START_WITH_OPLUS = "com.oplus.";
    java.lang.String PKG_START_WITH_OPPO = "com.oppo.";
    java.lang.String SCEN_STRICTMODE = "strictmode";
    int SCEN_TYPE_BINDER = 512;
    int SCEN_TYPE_BROADCAST = 4;
    int SCEN_TYPE_DOFRAME = 2048;
    int SCEN_TYPE_INPUT = 1024;
    int SCEN_TYPE_IO = 1;
    int SCEN_TYPE_LOCK = 128;
    int SCEN_TYPE_LONGBINDER = 32;
    int SCEN_TYPE_MSG = 256;
    int SCEN_TYPE_NETWORK = 2;
    int SCEN_TYPE_PROVIDER = 16;
    int SCEN_TYPE_SERVICE = 8;
    int SCEN_TYPE_SLOWMSG = 64;
    default java.lang.String getSceneDescription() {
        return null;
    }
    default int getXmlPolicyMask() {
        return 0;
    }
    default void initStrictModeExt(android.os.IStrictModeWrapper arg0) {
    }
    default boolean isAnimating() {
        return false;
    }
    default boolean isCustomSlowCallEnable() {
        return false;
    }
    default boolean isMatchIgnoredWarning(android.os.strictmode.Violation arg0) {
        return false;
    }
    default boolean isPerfMonitorEnable() {
        return false;
    }
    default void onBindService() {
    }
    default void onBinderCall() {
    }
    default void onContentProvider() {
    }
    default void onLongBinderCall(java.lang.String arg0) {
    }
    default void onLongMonitorLock(java.lang.String arg0) {
    }
    default void onLooperMsg(java.lang.String arg0) {
    }
    default void onNetwork() {
    }
    default void onReadFromDisk() {
    }
    default void onRegisterReceiver() {
    }
    default void onSlowLooperMsg(java.lang.String arg0) {
    }
    default void onWriteToDisk() {
    }
    default void setAnimating(boolean arg0) {
    }
    default void setMonitorSettings(android.os.StrictMode.ThreadPolicy.Builder arg0, android.content.pm.ApplicationInfo arg1) {
    }
}
