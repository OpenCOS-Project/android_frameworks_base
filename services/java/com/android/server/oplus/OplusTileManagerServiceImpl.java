package com.android.server.oplus;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.service.quicksettings.Tile;

import com.oplus.quicksettings.IOplusTileService;

import java.util.HashMap;
import java.util.Map;

public class OplusTileManagerServiceImpl
        extends com.oplus.quicksettings.IOplusTileManagerService.Stub {
    private final RemoteCallbackList<IOplusTileService> mServices =
            new RemoteCallbackList<>();
    private final Map<ComponentName, Tile> mTiles = new HashMap<>();
    private final Map<ComponentName, IBinder> mTokens = new HashMap<>();

    @Override
    public void registerOplusTileService(IOplusTileService service) {
        if (service != null) {
            mServices.register(service);
        }
    }

    @Override
    public Tile getOplusTile(ComponentName component) {
        synchronized (mTiles) {
            return mTiles.get(component);
        }
    }

    @Override
    public void updateOplusTile(Tile tile, ComponentName component) {
        if (tile == null || component == null) {
            return;
        }
        synchronized (mTiles) {
            mTiles.put(component, tile);
        }
    }

    @Override
    public void updateRequest(Bundle bundle, ComponentName component) {
    }

    @Override
    public void setDeathRecipientToken(IBinder token, ComponentName component) {
        if (component == null) {
            return;
        }
        synchronized (mTokens) {
            if (token == null) {
                mTokens.remove(component);
            } else {
                mTokens.put(component, token);
            }
        }
    }
}
