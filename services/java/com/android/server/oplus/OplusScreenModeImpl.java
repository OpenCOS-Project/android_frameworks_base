package com.android.server.oplus;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteCallbackList;

import com.oplus.screenmode.IOplusScreenModeCallback;

import java.util.HashMap;
import java.util.Map;

public class OplusScreenModeImpl extends com.oplus.screenmode.IOplusScreenMode.Stub {
    private final RemoteCallbackList<IOplusScreenModeCallback> mCallbacks =
            new RemoteCallbackList<>();
    private final Map<String, Integer> mAppOverrideRates = new HashMap<>();
    private final Map<String, Float> mDownScales = new HashMap<>();
    private int mClientRefreshRate;
    private int mMaxRefreshRateInDc;
    private boolean mFollowFocusEnabled;
    private boolean mDcLowBrightnessMode;
    private boolean mPsMode;
    private boolean mMemcWorkStatus;

    @Override
    public void addCallback(int type, IOplusScreenModeCallback callback) {
        if (callback != null) {
            mCallbacks.register(callback);
        }
    }

    @Override
    public void remove(int type, IOplusScreenModeCallback callback) {
        if (callback != null) {
            mCallbacks.unregister(callback);
        }
    }

    @Override
    public void setClientRefreshRate(IBinder token, int rate) {
        mClientRefreshRate = rate;
    }

    @Override
    public boolean requestRefreshRate(boolean enable, int rate) {
        mClientRefreshRate = enable ? rate : 0;
        return true;
    }

    @Override
    public boolean supportDisplayCompat(String pkg, int mode) {
        return false;
    }

    @Override
    public boolean setHighTemperatureStatus(int status, int value) {
        return true;
    }

    @Override
    public void setFollowFocusEnable(boolean enable) {
        mFollowFocusEnabled = enable;
    }

    @Override
    public void enterDCAndLowBrightnessMode(boolean enter) {
        mDcLowBrightnessMode = enter;
    }

    @Override
    public boolean isDisplayCompat(String pkg, int mode) {
        return false;
    }

    @Override
    public void enterPSMode(boolean enter) {
        mPsMode = enter;
    }

    @Override
    public void enterPSModeOnRate(boolean enter, int rate) {
        mPsMode = enter;
        mClientRefreshRate = enter ? rate : 0;
    }

    @Override
    public boolean requestGameRefreshRate(String pkg, int rate) {
        return true;
    }

    @Override
    public boolean requestRefreshRateWithToken(boolean enable, int rate, IBinder token) {
        mClientRefreshRate = enable ? rate : 0;
        return true;
    }

    @Override
    public boolean getGameList(Bundle bundle) {
        return false;
    }

    @Override
    public String getDisableOverrideViewList(String pkg) {
        return null;
    }

    @Override
    public void enterPSModeOnRateWithToken(boolean enter, int rate, IBinder token) {
        enterPSModeOnRate(enter, rate);
    }

    @Override
    public void overrideWindowRefreshRate(IBinder token, int rate) {
        mClientRefreshRate = rate;
    }

    @Override
    public void keepHighRefreshRate(int rate) {
        mClientRefreshRate = rate;
    }

    @Override
    public void updateFpsWhenDcChange(boolean dc) {
    }

    @Override
    public void setMemcWorkStatus(boolean status) {
        mMemcWorkStatus = status;
    }

    @Override
    public boolean requestMemcRefreshRate(boolean enable, int rate) {
        return mMemcWorkStatus;
    }

    @Override
    public int setDownScale(String pkg, float scale, boolean z, boolean z2) {
        if (pkg != null) {
            synchronized (mDownScales) {
                mDownScales.put(pkg, scale);
            }
        }
        return 0;
    }

    @Override
    public Bundle getDownScale(String pkg) {
        Bundle bundle = new Bundle();
        synchronized (mDownScales) {
            Float scale = mDownScales.get(pkg);
            if (scale != null) {
                bundle.putFloat("down_scale", scale);
            }
        }
        return bundle;
    }

    @Override
    public void enterHighBrightnessMode(boolean enter, int value) {
    }

    @Override
    public boolean setAppOverrideRefreshRate(String pkg, int rate, int mode) {
        if (pkg == null) {
            return false;
        }
        synchronized (mAppOverrideRates) {
            mAppOverrideRates.put(pkg, rate);
        }
        return true;
    }

    @Override
    public int getAppOverrideRefreshRate(String pkg, int mode) {
        synchronized (mAppOverrideRates) {
            Integer rate = mAppOverrideRates.get(pkg);
            return rate != null ? rate : 0;
        }
    }

    @Override
    public Bundle getAppOverrideRefreshRateList() {
        Bundle bundle = new Bundle();
        synchronized (mAppOverrideRates) {
            for (Map.Entry<String, Integer> entry : mAppOverrideRates.entrySet()) {
                bundle.putInt(entry.getKey(), entry.getValue());
            }
        }
        return bundle;
    }

    @Override
    public boolean removeCustomizeRefreshRate(String pkg) {
        synchronized (mAppOverrideRates) {
            return mAppOverrideRates.remove(pkg) != null;
        }
    }

    @Override
    public boolean removeAllCustomizeRefreshRate() {
        synchronized (mAppOverrideRates) {
            mAppOverrideRates.clear();
        }
        return true;
    }

    @Override
    public boolean removeAllCustomizeRefreshRateByMode(int mode) {
        return removeAllCustomizeRefreshRate();
    }

    @Override
    public boolean requestNearFlashWithToken(boolean enable, int value, IBinder token) {
        return false;
    }

    @Override
    public void enterBrightnessChangeToFlicker(boolean enter, int value) {
    }

    @Override
    public boolean requestRefreshRateCommon(int type, int rate, float value, Bundle bundle) {
        mClientRefreshRate = rate;
        return true;
    }

    @Override
    public void setMaxRefreshRateInDC(int rate) {
        mMaxRefreshRateInDc = rate;
    }

    @Override
    public void setDualZoomWinLimit(int limit) {
    }

    @Override
    public Bundle getVoteInfo(int type) {
        Bundle bundle = new Bundle();
        bundle.putInt("client_refresh_rate", mClientRefreshRate);
        bundle.putInt("max_refresh_rate_dc", mMaxRefreshRateInDc);
        return bundle;
    }

    @Override
    public void syncBoostRateToHighTemp(String pkg, int rate) {
    }
}
