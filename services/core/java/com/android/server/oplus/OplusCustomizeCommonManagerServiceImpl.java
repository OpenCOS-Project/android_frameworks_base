package com.android.server.oplus;

import android.app.PropertyInvalidatedCache;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Slog;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class OplusCustomizeCommonManagerServiceImpl extends android.os.customize.IOplusCustomizeCommonManagerService.Stub {
    private static final String TAG = "OplusCustomizeCommonManagerServiceImpl";
    private static final String CACHE_PREFIX = "cache_key.system_server.common_customize_cache";
    private static final int[] KNOWN_CMDS = {
            10001, 10003, 10007, 10008, 10011, 11001, 11006, 11008, 11009, 11010,
            11011, 11012, 13001, 16005, 17000, 18000, 18002, 18006, 18008, 18010,
            18012, 18013, 18014, 18015, 18016, 18017, 18018, 18020, 18022, 18024,
            18025, 18026, 18027, 18028, 18029, 18030, 20000, 21001, 21003, 21005,
            21007
    };
    private final Set<Integer> mPrimedCmds = new HashSet<>();
    private final Map<Integer, Long> mLastInvalidateMs = new HashMap<>();

    private static boolean isKnownCmd(int cmd) {
        for (int known : KNOWN_CMDS) {
            if (known == cmd) {
                return true;
            }
        }
        return false;
    }

    private static int cacheCmd(int cmd) {
        switch (cmd) {
            case 11000:
                return 11001;
            case 11005:
                return 11006;
            case 11007:
                return 11008;
            case 18001:
                return 18000;
            case 18003:
                return 18002;
            case 18005:
                return 18006;
            case 18007:
                return 18008;
            case 18009:
                return 18010;
            case 18011:
                return 18012;
            default:
                return cmd;
        }
    }

    private void invalidate(int cmd) {
        long now = SystemClock.elapsedRealtime();
        synchronized (mLastInvalidateMs) {
            Long last = mLastInvalidateMs.get(cacheCmd(cmd));
            if (last != null && now - last < 1000) {
                return;
            }
            mLastInvalidateMs.put(cacheCmd(cmd), now);
        }
        try {
            PropertyInvalidatedCache.invalidateCache(CACHE_PREFIX + cacheCmd(cmd));
        } catch (RuntimeException e) {
            Slog.w(TAG, "invalidateCache failed cmd=" + cmd, e);
        }
    }

    private void primeCache(int cmd) {
        if (!isKnownCmd(cmd)) {
            return;
        }
        synchronized (mPrimedCmds) {
            if (!mPrimedCmds.add(cmd)) {
                return;
            }
        }
        try {
            PropertyInvalidatedCache.invalidateCache(CACHE_PREFIX + cacheCmd(cmd));
        } catch (RuntimeException e) {
            synchronized (mPrimedCmds) {
                mPrimedCmds.remove(cmd);
            }
            Slog.w(TAG, "primeCache failed cmd=" + cmd, e);
        }
    }

    @Override
    public Bundle getPolicy(int cmd, Bundle param) {
        primeCache(cmd);
        return new Bundle();
    }

    @Override
    public void handleCmd(int cmd, Bundle param) {
        if (isKnownCmd(cacheCmd(cmd))) {
            invalidate(cmd);
        }
    }

    @Override
    public Bundle handleCmdExt(int cmd, Bundle param) {
        if (isKnownCmd(cacheCmd(cmd))) {
            invalidate(cmd);
        }
        return new Bundle();
    }
}
