package android.os;

import android.graphics.RectF;
import com.oplus.globalgesture.IOplusGlobalGestureObserver;

/** @hide */
interface IOplusExService {
    boolean registerInputEvent(android.os.IOplusExInputCallBack callback);
    boolean registerRawInputEvent(android.os.IOplusExInputCallBack callback);
    void unregisterInputEvent(android.os.IOplusExInputCallBack callback);
    void pauseExInputEvent();
    void resumeExInputEvent();
    boolean registerScreenoffGesture(android.os.IOplusGestureCallBack callback);
    void unregisterScreenoffGesture(android.os.IOplusGestureCallBack callback);
    void dealScreenoffGesture(int gesture);
    void setGestureState(int gesture, boolean enabled);
    boolean getGestureState(int gesture);
    void pilferPointers();
    boolean registerGlobalGestureObserver(com.oplus.globalgesture.IOplusGlobalGestureObserver observer, String packageName, int type, in List<android.graphics.RectF> rects);
    boolean unregisterGlobalGestureObserver(com.oplus.globalgesture.IOplusGlobalGestureObserver observer);
    boolean updateGlobalGestureObserver(com.oplus.globalgesture.IOplusGlobalGestureObserver observer, String packageName, int type, in List<android.graphics.RectF> rects);
    boolean registerScreenoffGestureWithCoords(android.os.IOplusGestureWithCoordsCallback callback);
    void unregisterScreenoffGestureWithCoords(android.os.IOplusGestureWithCoordsCallback callback);
}
