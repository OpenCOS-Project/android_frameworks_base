package com.oplus.uifirst;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.concurrent.ConcurrentHashMap;

@android.annotation.Hide
public class OplusUIFirstManager implements IOplusUIFirstManager {
    private static final String BINDER_UX_FLAG_PATH = "/proc/oplus_binder/ux_flag";
    private static final String UX_IM_FLAG_PATH = "/proc/oplus_scheduler/sched_assist/im_flag";
    private static volatile OplusUIFirstManager sInstance;

    private final ConcurrentHashMap<Integer, Integer> mUxThreadValues =
            new ConcurrentHashMap<>();
    private volatile String mSchedAssistScene = "";
    private volatile String mResumedApp = "";
    private volatile int mBinderThreadUxFlag;

    public OplusUIFirstManager() {
    }

    public static OplusUIFirstManager getInstance() {
        OplusUIFirstManager instance = sInstance;
        if (instance == null) {
            synchronized (OplusUIFirstManager.class) {
                instance = sInstance;
                if (instance == null) {
                    instance = new OplusUIFirstManager();
                    sInstance = instance;
                }
            }
        }
        return instance;
    }

    private static boolean writeNode(String path, String value) {
        File file = new File(path);
        if (!file.exists() || !file.canWrite()) {
            return false;
        }
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(value);
            return true;
        } catch (IOException | SecurityException e) {
            return false;
        }
    }

    @Override
    public void setBinderThreadUxFlag(int pid, int flag) {
        mBinderThreadUxFlag = flag;
        writeNode(BINDER_UX_FLAG_PATH, pid + " " + flag);
    }

    @Override
    public int setBinderThreadUxFlagByIoctl(int pid, int flag) {
        setBinderThreadUxFlag(pid, flag);
        return 0;
    }

    @Override
    public void setUxThreadValue(int tid, int value, String name) {
        if (tid > 0) {
            mUxThreadValues.put(tid, value);
        }
    }

    @Override
    public void setUxThreadValueByFile(int tid, int value, int type) {
        setUxThreadValue(tid, value, null);
    }

    @Override
    public void setProcessUxValue(int pid, int value) {
        if (pid > 0) {
            mUxThreadValues.put(pid, value);
        }
    }

    @Override
    public void setSchedAssistScene(String scene) {
        mSchedAssistScene = scene == null ? "" : scene;
    }

    @Override
    public void setImFlag(int pid, int flag) {
        writeNode(UX_IM_FLAG_PATH, pid + " " + flag);
    }

    @Override
    public void setUxImFlag(int pid, int flag) {
        setImFlag(pid, flag);
    }

    @Override
    public void setResumedApp(String packageName, int pid, int uid) {
        mResumedApp = packageName == null ? "" : packageName;
    }

    @Override
    public String readProcNode(String path) {
        if (path == null) {
            return "";
        }
        try {
            return new String(Files.readAllBytes(new File(path).toPath())).trim();
        } catch (IOException | SecurityException e) {
            return "";
        }
    }

    @Override
    public void writeProcNode(String path, String value) {
        if (path != null && value != null) {
            writeNode(path, value);
        }
    }

    @Override
    public int[] getUxAppTids() {
        int[] tids = new int[mUxThreadValues.size()];
        int index = 0;
        for (Integer tid : mUxThreadValues.keySet()) {
            tids[index++] = tid;
        }
        return tids;
    }

    @Override
    public void serviceReady() {
    }

    @Override
    public void windowsReady() {
    }
}
