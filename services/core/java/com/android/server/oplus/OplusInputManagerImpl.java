package com.android.server.oplus;

import android.hardware.input.IOplusInputFilterObserver;
import android.hardware.input.IOplusInputJitterObserver;
import android.hardware.input.IOplusInputManager;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Slog;
import android.view.IInputFilter;
import android.view.InputEvent;
import android.view.MotionEvent;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class OplusInputManagerImpl extends IOplusInputManager.Stub {
    private static final String TAG = "OplusInputManagerImpl";

    private boolean writeDoubleTapNode(int requestType, String info) {
        boolean enable = info == null || !info.contains("state=0");
        Slog.i(TAG, "writeDoubleTapEnableNode requestType=" + requestType
                + " info=" + info + " enable=" + enable);
        File[] devices = new File("/sys/class/touchscreen").listFiles();
        if (devices == null) {
            return false;
        }
        boolean written = false;
        for (File device : devices) {
            File node = new File(device, "double_tap_enabled");
            if (!node.exists()) {
                continue;
            }
            try {
                Files.write(node.toPath(),
                        (enable ? "1" : "0").getBytes(StandardCharsets.UTF_8));
                written = true;
            } catch (Exception e) {
                Slog.e(TAG, "Failed to write " + node, e);
            }
        }
        return written;
    }

    @Override
    public void injectShoulderTouchEvent(MotionEvent event, int action) {
    }

    @Override
    public void setNeedMergeTouchEvent(boolean needMerge) {
    }

    @Override
    public boolean setShoulderTouchInfo(Bundle info) {
        return false;
    }

    @Override
    public void registerAppDeathListener(IBinder listener) {
    }

    @Override
    public void unRegisterAppDeathListener(IBinder listener) {
    }

    @Override
    public boolean setInputReportingThreshold(String device, String axis, float threshold,
            float rate) {
        return false;
    }

    @Override
    public boolean resetInputReportingThreshold() {
        return false;
    }

    @Override
    public void registerOplusInputJitterObserver(IOplusInputJitterObserver observer) {
    }

    @Override
    public void unregisterOplusInputJitterObserver(IOplusInputJitterObserver observer) {
    }

    @Override
    public void setNumberByInput(String number) {
    }

    @Override
    public boolean setQuickTouchOptimization(int mode) {
        return false;
    }

    @Override
    public boolean injectInputEvent(InputEvent event, int mode) {
        return false;
    }

    @Override
    public boolean setOplusInputFilter(IInputFilter filter, Bundle info) {
        return false;
    }

    @Override
    public void sendOplusInputEvent(InputEvent event, int mode) {
    }

    @Override
    public void setCursorPosition(int displayId, float x, float y) {
    }

    @Override
    public void setPointerIconVisibility(int displayId, boolean visible) {
    }

    @Override
    public void tryPointerSpeed(int speed) {
    }

    @Override
    public int getMousePointerSpeed() {
        return 0;
    }

    @Override
    public void notifyWebviewFlutterActivity(boolean active, int pid) {
    }

    @Override
    public boolean writeDoubleTapEnableNodeByDevice(int deviceId, int requestType,
            String info) {
        return writeDoubleTapNode(requestType, info);
    }

    @Override
    public boolean writeDoubleTapEnableNode(int requestType, String info) {
        return writeDoubleTapNode(requestType, info);
    }

    @Override
    public void setLingXiKeyMode(int mode, int type, String info, IBinder token) {
    }

    @Override
    public void uploadTransActivity(String info) {
    }

    @Override
    public boolean registerOplusInputFilterObserver(IOplusInputFilterObserver observer) {
        return false;
    }

    @Override
    public boolean unregisterOplusInputFilterObserver(IOplusInputFilterObserver observer) {
        return false;
    }

    @Override
    public String getCurrentInputFilterType() {
        return null;
    }

    @Override
    public boolean setInputBypass(boolean bypass, int displayId, int mode, IBinder token) {
        return false;
    }

    @Override
    public void notifyOimInputCallback(boolean active) {
    }

    @Override
    public void notifyOimGlobalCallback(boolean active) {
    }
}
