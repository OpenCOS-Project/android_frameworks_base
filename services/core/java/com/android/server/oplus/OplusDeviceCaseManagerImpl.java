package com.android.server.oplus;

import android.os.RemoteCallbackList;

import com.oplus.hardware.devicecase.IOplusDeviceCaseStateCallback;

import java.util.ArrayList;
import java.util.List;

public class OplusDeviceCaseManagerImpl
        extends com.oplus.hardware.devicecase.IOplusDeviceCaseManager.Stub {
    private final RemoteCallbackList<IOplusDeviceCaseStateCallback> mCallbacks =
            new RemoteCallbackList<>();

    @Override
    public boolean isSupported() {
        return false;
    }

    @Override
    public boolean isEnabled() {
        return false;
    }

    @Override
    public List getViewPorts() {
        return new ArrayList<>();
    }

    @Override
    public void registerCallback(IOplusDeviceCaseStateCallback callback) {
        if (callback != null) {
            mCallbacks.register(callback);
        }
    }

    @Override
    public void unregisterCallback(IOplusDeviceCaseStateCallback callback) {
        if (callback != null) {
            mCallbacks.unregister(callback);
        }
    }
}
