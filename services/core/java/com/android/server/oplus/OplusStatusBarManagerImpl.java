package com.android.server.oplus;

import android.app.IOplusClickTopCallback;
import android.app.IOplusStatusBar;
import android.app.StatusBarManager;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ServiceManager;

import com.android.internal.statusbar.IStatusBarService;

public class OplusStatusBarManagerImpl extends android.app.IOplusStatusBarManager.Stub {
    private final Context mContext;
    private final RemoteCallbackList<IOplusClickTopCallback> mClickTopCallbacks =
            new RemoteCallbackList<>();
    private IOplusStatusBar mStatusBar;
    private boolean mTopIsFullscreen;
    private int mDisableFlags;
    private int mMultiWindowFocus;

    public OplusStatusBarManagerImpl(Context context) {
        mContext = context;
    }

    @Override
    public void registerOplusStatusBar(IOplusStatusBar statusBar) {
        mStatusBar = statusBar;
    }

    @Override
    public void registerOplusClickTopCallback(IOplusClickTopCallback callback) {
        if (callback != null) {
            mClickTopCallbacks.register(callback);
        }
    }

    @Override
    public void notifyClickTop() {
        int count = mClickTopCallbacks.beginBroadcast();
        try {
            for (int i = 0; i < count; i++) {
                try {
                    mClickTopCallbacks.getBroadcastItem(i).onClickTopCallback();
                } catch (RemoteException e) {
                }
            }
        } finally {
            mClickTopCallbacks.finishBroadcast();
        }
    }

    @Override
    public void unregisterOplusClickTopCallback(IOplusClickTopCallback callback) {
        if (callback != null) {
            mClickTopCallbacks.unregister(callback);
        }
    }

    @Override
    public boolean getTopIsFullscreen() {
        return mTopIsFullscreen;
    }

    @Override
    public void toggleSplitScreen(int mode) {
    }

    @Override
    public boolean setStatusBarFunction(int function, String pkg) {
        return false;
    }

    @Override
    public void topIsFullscreen(boolean fullscreen) {
        mTopIsFullscreen = fullscreen;
    }

    @Override
    public void notifyMultiWindowFocusChanged(int focus) {
        mMultiWindowFocus = focus;
    }

    @Override
    public boolean controlOneHandedMode(int mode, String pkg) {
        return false;
    }

    @Override
    public void collapsePanels() {
        StatusBarManager sbm = mContext.getSystemService(StatusBarManager.class);
        if (sbm != null) {
            sbm.collapsePanels();
        }
    }

    @Override
    public void disable(int flags, IBinder token, String pkg, int userId, String reason) {
        mDisableFlags = flags;
        try {
            IStatusBarService service = IStatusBarService.Stub.asInterface(
                    ServiceManager.getService(Context.STATUS_BAR_SERVICE));
            if (service != null && token != null) {
                service.disableForUser(flags, token, pkg, userId);
                return;
            }
        } catch (Exception ignored) {
        }
        StatusBarManager sbm = mContext.getSystemService(StatusBarManager.class);
        if (sbm != null) {
            sbm.disable(flags);
        }
    }

    @Override
    public void hideAuthenticationDialog(long sessionId) {
    }
}
