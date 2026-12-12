package com.oplus.osense;

import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.IOsenseEventCallback;
import com.oplus.osense.info.OsenseCtrlDataRequest;
import com.oplus.osense.info.OsenseNotifyRequest;
import com.oplus.osense.task.IBgRunningCallback;
import com.oplus.osense.task.IFreezeDelayCallback;
import com.oplus.osense.uaf.ISceneListener;

/** @hide */
interface IOsenseResManager {
    oneway void athenaReqSceneAction(String scene, in android.os.Bundle data);
    oneway void updateConfig(String config, in android.os.Bundle data);
    oneway void osenseSetSceneAction(in android.os.Bundle data);
    oneway void osenseClrSceneAction(String scene, long id);
    oneway void osenseSetNotification(String packageName, in com.oplus.osense.info.OsenseNotifyRequest request);
    oneway void osenseSetCtrlData(String packageName, in com.oplus.osense.info.OsenseCtrlDataRequest request);
    oneway void osenseClrCtrlData(String packageName);
    int osenseGetModeStatus(String packageName, int mode);
    long[] osenseGetPerfLimit(String packageName);
    int registerEventCallback(com.oplus.osense.eventinfo.IOsenseEventCallback callback, in com.oplus.osense.eventinfo.EventConfig config);
    int unregisterEventCallbackWithConfig(com.oplus.osense.eventinfo.IOsenseEventCallback callback, in com.oplus.osense.eventinfo.EventConfig config);
    int unregisterEventCallback(com.oplus.osense.eventinfo.IOsenseEventCallback callback);
    void notifyProcessTerminate(in int[] pids, String packageName);
    void notifyProcessTerminateFinish(com.oplus.osense.eventinfo.IOsenseEventCallback callback);
    oneway void requestSceneAction(in android.os.Bundle data);
    void requestSysResource(int resource, in android.os.Bundle data);
    void releaseSysResource(int resource);
    oneway void reportEvent(int event, in android.os.Bundle data);
    void registerScene(int scene, com.oplus.osense.uaf.ISceneListener listener);
    void unregisterScene(int scene, com.oplus.osense.uaf.ISceneListener listener);
    void reportKeyThread(String packageName, int tid, int type, in android.os.Bundle data);
    void removeKeyThread(String packageName, int tid, in android.os.Bundle data);
    void setHookKeyThread(String a, String b, int c, int d, in int[] e);
    boolean isUafKeyThreadEnabled();
    boolean isUafEnabled();
    oneway void requestFreezeDelay(String packageName, int a, int b, String c, com.oplus.osense.task.IFreezeDelayCallback callback);
    boolean cancelFreezeDelay(String packageName, int a, int b);
    long getRemainingFreezeTime(String packageName, int type);
    oneway void startBackgroundRunning(String packageName, int a, int b, int c, com.oplus.osense.task.IBgRunningCallback callback);
    boolean stopBackgroundRunning(String packageName, int a, int b);
    boolean requestExactWork(String packageName, int a, String b, int c);
    boolean cancelExactWork(String packageName, int a, int b);
    void requestInstantCpuLoad();
    void releaseInstantCpuLoad();
    boolean updateDozeWhitelist(String packageName, in List<String> list, boolean enabled);
    boolean requestSceneActionSync(in android.os.Bundle data);
    android.os.Bundle getOmqConfigAndRegisterListener();
    oneway void unregisterOmqConfigListener();
}
