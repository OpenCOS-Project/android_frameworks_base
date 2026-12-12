package com.android.server.oplus;

import android.os.IBinder;

import com.oplus.media.OplusMediaEvent;
import com.oplus.media.OplusMediaEventFilter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OplusMediaControlManagerImpl
        extends com.oplus.media.IOplusMediaControlManager.Stub {
    private final Map<IBinder, OplusMediaEventFilter> mObservers = new HashMap<>();
    private List mDenyList = new ArrayList<>();
    private OplusMediaEvent mLastEvent;

    @Override
    public List getHistoryMediaPlayerInfoList() {
        return new ArrayList<>();
    }

    @Override
    public List getCurrentPlayerInfoList() {
        return new ArrayList<>();
    }

    @Override
    public void sendEvent(OplusMediaEvent event) {
        mLastEvent = event;
    }

    @Override
    public void registerEventObserver(IBinder token, OplusMediaEventFilter filter) {
        if (token == null) {
            return;
        }
        synchronized (mObservers) {
            mObservers.put(token, filter);
        }
    }

    @Override
    public void unregisterEventObserver(IBinder token) {
        if (token == null) {
            return;
        }
        synchronized (mObservers) {
            mObservers.remove(token);
        }
    }

    @Override
    public void setMediaControlDenyList(List denyList) {
        mDenyList = denyList != null ? denyList : new ArrayList<>();
    }

    @Override
    public boolean isOnMediaKeyListenerNull() {
        synchronized (mObservers) {
            return mObservers.isEmpty();
        }
    }
}
