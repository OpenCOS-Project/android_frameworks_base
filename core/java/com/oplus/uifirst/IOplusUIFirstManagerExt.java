package com.oplus.uifirst;

@android.annotation.Hide
public interface IOplusUIFirstManagerExt {
    int APP_STATUS_MOVE_TO_BG = 2;
    int APP_STATUS_MOVE_TO_FG = 1;
    int APP_STATUS_MOVE_TO_TOP = 5;
    int APP_STATUS_RESUME_ACTIVITY = 4;
    int APP_STATUS_START_ACTIVITY = 0;
    default void addApplicationGlThread(java.lang.String arg0, int arg1, int arg2, int arg3) {
    }
    default void adjustUxProcess(java.lang.String arg0, int arg1, int arg2, int arg3, android.util.IntArray arg4, boolean arg5, int arg6) {
    }
    default void handleProcessStop(java.lang.String arg0, int arg1, int arg2) {
    }
    default void lockBoostHint(boolean arg0) {
    }
    default void onAppStatusChanged(int arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
    }
    default void onPanelHidden() {
    }
    default void onPanelRevealed(int arg0) {
    }
    default void setImFlag(int arg0, int arg1) {
    }
    default void setRenderThreadTid(java.lang.String arg0, int arg1, int arg2, int arg3) {
    }
    default void setTaskAsRemoteAnimationUx(int arg0, int arg1, android.util.IntArray arg2, java.lang.String arg3, boolean arg4) {
    }
    default void setUxThreadValue(int arg0, int arg1, java.lang.String arg2) {
    }
    default void setUxThreadValueByFile(int arg0, int arg1, int arg2) {
    }
}
