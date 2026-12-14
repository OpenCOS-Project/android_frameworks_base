package com.oplus.romupdate;

@android.annotation.Hide
public class RomUpdateObserver {
    private static final java.lang.String BROADCAST_ACTION_ROM_UPDATE_CONFIG_SUCCESS = "oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS";
    private static final java.lang.String COMPONENT_SAFE_PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final android.net.Uri CONTENT_URI_WHITE_LIST = null;
    private static final boolean DEBUG = false;
    private static final java.lang.String ROM_UPDATE_CONFIG_LIST = "ROM_UPDATE_CONFIG_LIST";
    private static final java.lang.String TAG = "RomUpdateObserver";
    private static final java.lang.String THREAD_NAME = "rus_observer_thread";
    private static com.oplus.romupdate.RomUpdateObserver sObserver = new com.oplus.romupdate.RomUpdateObserver();
    private android.content.Context mContext;
    private boolean mInitDone;
    private java.util.HashMap mRegisterMap;
    private RomUpdateObserver() {
    }
    private void dealReceiveEvent(android.content.Context arg0, android.content.Intent arg1) {
    }
    public static com.oplus.romupdate.RomUpdateObserver getInstance() {
        return null;
    }
    public void init(android.content.Context arg0) {
    }
    public boolean isRegister(java.lang.String arg0, com.oplus.romupdate.RomUpdateObserver.OnReceiveListener arg1) {
        return false;
    }
    public void register(java.lang.String arg0, com.oplus.romupdate.RomUpdateObserver.OnReceiveListener arg1) {
    }
    public void unregister(java.lang.String arg0, com.oplus.romupdate.RomUpdateObserver.OnReceiveListener arg1) {
    }
    public interface OnReceiveListener {
        default void onReceive(android.content.Context arg0) {
        }
    }
}
