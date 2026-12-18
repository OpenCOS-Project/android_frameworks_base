package android.hardware.input;

import android.hardware.input.IOplusInputFilterObserver;
import android.hardware.input.IOplusInputJitterObserver;
import android.os.Bundle;
import android.view.IInputFilter;
import android.view.InputEvent;
import android.view.MotionEvent;

/** @hide */
interface IOplusInputManager {
    void injectShoulderTouchEvent(in MotionEvent event, int action);
    void setNeedMergeTouchEvent(boolean needMerge);
    boolean setShoulderTouchInfo(in Bundle info);
    void registerAppDeathListener(IBinder listener);
    void unRegisterAppDeathListener(IBinder listener);
    boolean setInputReportingThreshold(String device, String axis, float threshold, float rate);
    boolean resetInputReportingThreshold();
    void registerOplusInputJitterObserver(IOplusInputJitterObserver observer);
    void unregisterOplusInputJitterObserver(IOplusInputJitterObserver observer);
    void setNumberByInput(String number);
    boolean setQuickTouchOptimization(int mode);
    boolean injectInputEvent(in InputEvent event, int mode);
    boolean setOplusInputFilter(IInputFilter filter, in Bundle info);
    void sendOplusInputEvent(in InputEvent event, int mode);
    void setCursorPosition(int displayId, float x, float y);
    void setPointerIconVisibility(int displayId, boolean visible);
    void tryPointerSpeed(int speed);
    int getMousePointerSpeed();
    void notifyWebviewFlutterActivity(boolean active, int pid);
    boolean writeDoubleTapEnableNodeByDevice(int deviceId, int requestType, String info);
    boolean writeDoubleTapEnableNode(int requestType, String info);
    void setLingXiKeyMode(int mode, int type, String info, IBinder token);
    void uploadTransActivity(String info);
    boolean registerOplusInputFilterObserver(IOplusInputFilterObserver observer);
    boolean unregisterOplusInputFilterObserver(IOplusInputFilterObserver observer);
    String getCurrentInputFilterType();
    boolean setInputBypass(boolean bypass, int displayId, int mode, IBinder token);
    void notifyOimInputCallback(boolean active);
    void notifyOimGlobalCallback(boolean active);
}
