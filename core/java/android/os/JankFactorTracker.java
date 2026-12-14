package android.os;

@android.annotation.Hide
public final class JankFactorTracker {
    private static final int BINDER_COUNT_OF_PRINT_STACK = 100;
    private static final int NS_TO_MS = 1000000;
    private static final java.lang.String PKG_LAUNCHER = "com.android.launcher";
    private static final java.lang.String PKG_SYSTEM_UI = "com.android.systemui";
    private static final boolean PRINT_CALL_STACK = false;
    private static final java.lang.String QUALITY_LOG_TAG = "Quality";
    private static final java.lang.String TAG = "JankFactorTracker";
    private static final int THRESHOLD_OF_DECODE_WARN = 50000000;
    private static final int THRESHOLD_OF_GET_RESOURCE_WARN = 50000000;
    private static final int THRESHOLD_OF_INFLATE_WARN = 100000000;
    private static final int THRESHOLD_OF_SCENE_BINDER = 40000000;
    private static final int THRESHOLD_OF_SLOW_BINDER = 100000000;
    private static final int THRESHOLD_OF_SLOW_SQLITE = 10;
    private static final int THRESHOLD_OF_SURFACE_TEXTURE_DESTORY_WARN = 16000000;
    private static android.os.JankFactorTracker sInstance = new android.os.JankFactorTracker();
    private int mBinderCount;
    private java.lang.ThreadLocal mBinderStartTime;
    private long mBinderTime;
    private long mDecodeTime;
    private long mGetResTime;
    private boolean mIsSpecialApp;
    private int mPid;
    private java.lang.String mPkgName;
    private java.lang.ThreadLocal mScheduledVsync;
    private long mSurfaceDestoryCostTime;
    private java.lang.ThreadLocal mTrackerEnabled;
    private JankFactorTracker() {
    }
    public static android.os.JankFactorTracker getInstance() {
        return null;
    }
    private boolean isUIThread() {
        return false;
    }
    private static int nsToMs(long arg0) {
        return 0;
    }
    public void binderEnd(int arg0) {
    }
    public void binderStart() {
    }
    public void consumeVsync() {
    }
    public void endDecodeByteArray(long arg0) {
    }
    public void endDecodeStream(long arg0) {
    }
    public void endGetResources(long arg0, java.lang.String arg1) {
    }
    public void endInflate(long arg0, java.lang.String arg1) {
    }
    public void endSqliteOperation(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3, long arg4) {
    }
    public void endTracker() {
    }
    public long getBinderTime() {
        return 0L;
    }
    public long getTextureDestroyedTime() {
        return 0L;
    }
    public void onSurfaceTextureDestroyed(long arg0) {
    }
    public void setScheduleVsync() {
    }
    public void startTracker() {
    }
    public void stopTracker() {
    }
}
