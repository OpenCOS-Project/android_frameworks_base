package com.oplus.uifirst;

@android.annotation.Hide
public interface IOplusUIFirstManager extends android.common.IOplusCommonFeature {
    String ANIMATION_END = "0";
    int ANIMATION_SCENE = 5;
    String APP_EXIT_ANIMATION = "2";
    String APP_START_ANIMATION = "1";
    int APP_STATUS_MOVE_TO_BG = 2;
    int APP_STATUS_MOVE_TO_FG = 1;
    int APP_STATUS_MOVE_TO_TOP = 5;
    int APP_STATUS_PAUSE_ACTIVITY = 6;
    int APP_STATUS_PROC_DIE = 3;
    int APP_STATUS_RESUME_ACTIVITY = 4;
    int APP_STATUS_START_ACTIVITY = 0;
    int BOOST_ADD_FRAME_TASK_IMS = 401;
    int BOOST_ANIMATION_TIMEOUT = 207;
    int BOOST_COMMIT_TIMEOUT = 210;
    int BOOST_FRAME_END = 204;
    int BOOST_FRAME_TIMEOUT = 212;
    int BOOST_INPUT_START = 402;
    int BOOST_INPUT_TIMEOUT = 206;
    int BOOST_INSETS_ANIMATION_TIMEOUT = 208;
    int BOOST_OBTAIN_VIEW = 203;
    int BOOST_SET_HWUITASK = 205;
    int BOOST_TRAVERSAL_TIMEOUT = 209;
    int CURRENT_COMM_PID_FOR_BINDER_THREAD_UX = -1;
    int DISABLE_ASYNC_BINDER_THREAD_UX = 0;
    int ENABLE_ASYNC_BINDER_THREAD_UX_ENQUEUE = 1;
    int ENABLE_ASYNC_BINDER_THREAD_UX_INSERT_QUEUE = 2;
    int FRAME_BOOST_END = 211;
    int FRAME_BOOST_FRAME_START = 200;
    int FRAME_BOOST_MOVE_BG = 202;
    int FRAME_BOOST_MOVE_FG = 201;
    int FRAME_BOOST_MOVE_FG_IMS = 400;
    int LAUNCHER_SCENE_SI = 4;
    String LAUNCHER_SI_START = "4";
    String NAME = "IOplusUIFirstManager";
    int SET_UX_SCENE = 6;
    int UIFIRST_OPT_CLEAR = 0;
    int UIFIRST_OPT_RESET = 256;
    int UIFIRST_OPT_SET = 128;
    int UIFIRST_OPT_SET_PRIORITY = 512;
    int UIFIRST_PRIORITY_TOP_APP = 167772160;
    int UIFIRST_SCENE_ANIM = 16;
    int UIFIRST_SCENE_ANIM_START = 8;
    int UIFIRST_SCENE_CAMERA = 4;
    int UIFIRST_SCENE_INPUT = 32;
    int UIFIRST_SCENE_LAUNCH = 1;
    int UIFIRST_SCENE_OPT_CLEAR = 0;
    int UIFIRST_SCENE_OPT_SET = 128;
    int UIFIRST_SCENE_SLIDE = 2;
    int UIFIRST_TYPE_ANIMATOR_TASK = 4;
    int UIFIRST_TYPE_HEAVY_TASK = 2;
    int UIFIRST_TYPE_LIGHT_TASK = 1;
    int UIFIRST_TYPE_LISTPICK_TASK = 8;
    IOplusUIFirstManager DEFAULT = new IOplusUIFirstManager() {
    };

    default void acquireLaunchBoost() {
    }

    default void acquireUxSceneBoost(String arg0, int arg1) {
    }

    default void addApplicationGlThread(String arg0, int arg1, int arg2) {
    }

    default void addApplicationGlThread(String arg0, int arg1, int arg2, int arg3) {
    }

    default void addApplicationHwuiTaskThread(String arg0, int arg1, int arg2, int arg3) {
    }

    default void adjustTopApp(String arg0, int arg1, int arg2, android.util.IntArray arg3) {
    }

    default void adjustTopApp(String arg0, int arg1, int arg2, android.util.IntArray arg3, int arg4) {
    }

    default void adjustUxProcess(String arg0, int arg1, int arg2, int arg3, android.util.IntArray arg4, boolean arg5, int arg6) {
    }

    default void backfpsgoparam() {
    }

    default boolean checkUxRemoteAnimationList(String arg0) {
        return false;
    }

    default int ctrlKpWindowChanged(int arg0, int arg1) {
        return 0;
    }

    default void dump(java.io.FileDescriptor arg0, java.io.PrintWriter arg1, String[] arg2) {
    }

    default void enableUXTrace(boolean arg0) {
    }

    default void enableUXTraceWithFlag(boolean arg0, long arg1) {
    }

    default int getApplicationGlThreadValue(String arg0) {
        return 0;
    }

    default android.common.IOplusCommonFeature getDefault() {
        return this;
    }

    default int[] getUxAppTids() {
        return new int[0];
    }

    default void getfpsgoparamforreserve() {
    }

    default void handleProcessStart(String arg0, int arg1, int arg2, boolean arg3, String arg4) {
    }

    default void handleProcessStop(String arg0, int arg1, int arg2) {
    }

    default android.common.OplusFeatureList.OplusIndex index() {
        return android.common.OplusFeatureList.OplusIndex.IOplusUIFirstManager;
    }

    default int lockBoostHint(boolean arg0) {
        return 0;
    }

    default void mfbFrameHint(int arg0, int arg1) {
    }

    default void mfbScreenStatus(int arg0, int arg1) {
    }

    default void mfbSetFrameBufferObject(long arg0) {
    }

    default void notifyRomUpdate() {
    }

    default void notifyStartUpStage(int arg0, int arg1, int arg2, String arg3) {
    }

    default void notifyUiSwitched(String arg0, int arg1) {
    }

    default void notifyUiSwitched(String arg0, int arg1, int arg2, int arg3) {
    }

    default int ofbBoostHint(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        return 0;
    }

    default void ofbEndFrame(int arg0, int arg1, long arg2) {
    }

    default void ofbSetFps(int arg0, int arg1, long arg2, long arg3) {
    }

    default void onAppStatusChanged(int arg0, String arg1, String arg2) {
    }

    default void onAppStatusChanged(int arg0, String arg1, String arg2, int arg3) {
    }

    default void onPanelHidden() {
    }

    default void onPanelRevealed(int arg0) {
    }

    default void onScreenStateChanged(boolean arg0) {
    }

    default String readProcNode(String arg0) {
        return "";
    }

    default void removeApplicationGlThread(String arg0, int arg1, int arg2) {
    }

    default void serviceReady() {
    }

    default void setApplicationKeyThreads(String arg0, int arg1, int arg2, int arg3, int[] arg4, String arg5) {
    }

    default void setBinderThreadUxFlag(int arg0, int arg1) {
    }

    default int setBinderThreadUxFlagByIoctl(int arg0, int arg1) {
        return 0;
    }

    default void setDDLParams(int arg0, int arg1, int arg2, int arg3) {
    }

    default void setImFlag(int arg0, int arg1) {
    }

    default void setProcessUxValue(int arg0, int arg1) {
    }

    default void setRenderThreadTid(String arg0, int arg1, int arg2) {
    }

    default void setRenderThreadTid(String arg0, int arg1, int arg2, int arg3) {
    }

    default void setResumedApp(String arg0, int arg1, int arg2) {
    }

    default void setSchedAssistScene(String arg0) {
    }

    default void setTaskAnimation(String arg0, int arg1, int arg2, int arg3, String arg4, String arg5) {
    }

    default void setTaskAsRemoteAnimationUx(int arg0, int arg1, android.util.IntArray arg2, String arg3, boolean arg4) {
    }

    default void setUxImFlag(int arg0, int arg1) {
    }

    default void setUxThreadValue(int arg0, int arg1, String arg2) {
    }

    default void setUxThreadValueByFile(int arg0, int arg1, int arg2) {
    }

    default void setfpsgoparamforperformance() {
    }

    default void windowsReady() {
    }

    default void writeProcNode(String arg0, String arg1) {
    }

}
