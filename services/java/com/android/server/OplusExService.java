package com.android.server;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OplusExService extends android.os.IOplusExService.Stub {
    @Override
    public boolean registerInputEvent(android.os.IOplusExInputCallBack callback) throws RemoteException {
        return false;
    }

    @Override
    public boolean registerRawInputEvent(android.os.IOplusExInputCallBack callback) throws RemoteException {
        return false;
    }

    @Override
    public void unregisterInputEvent(android.os.IOplusExInputCallBack callback) throws RemoteException {
    }

    @Override
    public void pauseExInputEvent() throws RemoteException {
    }

    @Override
    public void resumeExInputEvent() throws RemoteException {
    }

    @Override
    public boolean registerScreenoffGesture(android.os.IOplusGestureCallBack callback) throws RemoteException {
        return false;
    }

    @Override
    public void unregisterScreenoffGesture(android.os.IOplusGestureCallBack callback) throws RemoteException {
    }

    @Override
    public void dealScreenoffGesture(int gesture) throws RemoteException {
    }

    @Override
    public void setGestureState(int gesture, boolean enabled) throws RemoteException {
    }

    @Override
    public boolean getGestureState(int gesture) throws RemoteException {
        return false;
    }

    @Override
    public void pilferPointers() throws RemoteException {
    }

    @Override
    public boolean registerGlobalGestureObserver(com.oplus.globalgesture.IOplusGlobalGestureObserver observer, String packageName, int type, List<android.graphics.RectF> rects) throws RemoteException {
        return false;
    }

    @Override
    public boolean unregisterGlobalGestureObserver(com.oplus.globalgesture.IOplusGlobalGestureObserver observer) throws RemoteException {
        return false;
    }

    @Override
    public boolean updateGlobalGestureObserver(com.oplus.globalgesture.IOplusGlobalGestureObserver observer, String packageName, int type, List<android.graphics.RectF> rects) throws RemoteException {
        return false;
    }

    @Override
    public boolean registerScreenoffGestureWithCoords(android.os.IOplusGestureWithCoordsCallback callback) throws RemoteException {
        return false;
    }

    @Override
    public void unregisterScreenoffGestureWithCoords(android.os.IOplusGestureWithCoordsCallback callback) throws RemoteException {
    }

}
