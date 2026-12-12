package com.android.server;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OPlusRefreshRateService extends com.oplus.vrr.IOPlusRefreshRate.Stub {
    @Override
    public void setExternalRefreshRateStatus(int status) throws RemoteException {
    }

    @Override
    public void updateDisplayModes(long modes) throws RemoteException {
    }

    @Override
    public int findDisplayModeIdByPolicy(int a, int b, int c) throws RemoteException {
        return 0;
    }

    @Override
    public void screenStateChange(int state, long a, int b) throws RemoteException {
    }

    @Override
    public void notifyNitsChange(float nits) throws RemoteException {
    }

    @Override
    public void notifyBrightnessChange(int brightness, long a, float b, float c) throws RemoteException {
    }

    @Override
    public void setRefreshRatePolicy(int policy, float rate, int a, boolean b) throws RemoteException {
    }

    @Override
    public int getRefreshRatePolicy(float rate) throws RemoteException {
        return 0;
    }

    @Override
    public boolean setVsyncConfig(int a, float b, float c, String d) throws RemoteException {
        return false;
    }

    @Override
    public int getModeType(int mode) throws RemoteException {
        return 0;
    }

    @Override
    public void setLowFreqVideo(boolean enabled) throws RemoteException {
    }

    @Override
    public float getPreferredFrameRate(String packageName, String activity) throws RemoteException {
        return 0f;
    }

    @Override
    public boolean hasFlickerRisk() throws RemoteException {
        return false;
    }

    @Override
    public void updateAccelerationPkgName(String packageName, int a, int b) throws RemoteException {
    }

    @Override
    public void setTgpaGameData(android.os.Bundle data) throws RemoteException {
    }

    @Override
    public boolean isGameAccelerationScene() throws RemoteException {
        return false;
    }

    @Override
    public boolean isWhiteListGame(String packageName) throws RemoteException {
        return false;
    }

    @Override
    public List<String> getList(int type) throws RemoteException {
        return new ArrayList<>();
    }

    @Override
    public boolean setFrameRate(float rate, String packageName, String activity, int mode) throws RemoteException {
        return false;
    }

    @Override
    public boolean setFrameRateTargetControl(float rate, String packageName, boolean a, String b) throws RemoteException {
        return false;
    }

    @Override
    public boolean setDisplayFrameRateControl(float rate, String packageName, int a, int b) throws RemoteException {
        return false;
    }

    @Override
    public boolean setSystemFrameRateControl(float rate, String packageName) throws RemoteException {
        return false;
    }

    @Override
    public void screenStateChangeWarning(int a, int b) throws RemoteException {
    }

    @Override
    public int getFRTCInfo(String packageName) throws RemoteException {
        return 0;
    }

    @Override
    public void notifyPWMode(boolean mode) throws RemoteException {
    }

    @Override
    public void notifyDisableAdfrOtiPwStatus(int status) throws RemoteException {
    }

    @Override
    public int setSrState(String state, int value) throws RemoteException {
        return 0;
    }

    @Override
    public int getSrState() throws RemoteException {
        return 0;
    }

    @Override
    public void registerOplusPixelWorksCallback(com.oplus.vrr.IOPlusPixelWorksCallback callback) throws RemoteException {
    }

    @Override
    public void unRegisterOplusPixelWorksCallback(com.oplus.vrr.IOPlusPixelWorksCallback callback) throws RemoteException {
    }

    @Override
    public void setFrameRateTargetControlAsynchronous(float rate, String packageName, boolean a, String b) throws RemoteException {
    }

    @Override
    public int getIrisCapability(String feature) throws RemoteException {
        return 0;
    }

    @Override
    public int setIrisFunctionState(String feature, int a, int b, int c) throws RemoteException {
        return 0;
    }

    @Override
    public void setAppFrameRate(int fps, String packageName, boolean a, String b) throws RemoteException {
    }

    @Override
    public void notifyLauncherEvent(int event) throws RemoteException {
    }

    @Override
    public boolean setOsyncTargetFps(int fps) throws RemoteException {
        return false;
    }

    @Override
    public void setDynamicAppVsyncEnable(boolean enabled) throws RemoteException {
    }

    @Override
    public int getDisplayFeature(String feature) throws RemoteException {
        return 0;
    }

    @Override
    public void registerDisplayEventCallback(com.oplus.vrr.IDisplayEventCallback callback) throws RemoteException {
    }

    @Override
    public void unRegisterDisplayEventCallback(com.oplus.vrr.IDisplayEventCallback callback) throws RemoteException {
    }

    @Override
    public void setSinglePulseStatus(int status) throws RemoteException {
    }

    @Override
    public boolean isInCVTBlackList(String packageName) throws RemoteException {
        return false;
    }

    @Override
    public void setGameLayerSpeedUpEnable(boolean enabled, String packageName, int mode) throws RemoteException {
    }

    @Override
    public int setOplusGameFeature(String feature, int a, int b, int c, int d) throws RemoteException {
        return 0;
    }

    @Override
    public boolean inFRCWhiteList(String packageName) throws RemoteException {
        return false;
    }

    @Override
    public void registerSfEvent(com.oplus.vrr.IOPlusInfoMonitorListener listener, int type, String packageName) throws RemoteException {
    }

    @Override
    public void unRegisterSfEvent(com.oplus.vrr.IOPlusInfoMonitorListener listener, int type, String packageName) throws RemoteException {
    }

    @Override
    public void setDirectorStates(int a, int b) throws RemoteException {
    }

    @Override
    public void registerDirectorStateCallback(com.oplus.vrr.IOPlusDirectorStateCallback callback) throws RemoteException {
    }

    @Override
    public void unregisterDirectorStateCallback(com.oplus.vrr.IOPlusDirectorStateCallback callback) throws RemoteException {
    }

    @Override
    public boolean inSrWhiteList(String packageName) throws RemoteException {
        return false;
    }

    @Override
    public boolean getAppLimitFpsCapability() throws RemoteException {
        return false;
    }

    @Override
    public boolean setFrameRateWithToken(float rate, String packageName, String activity, int mode, android.os.IBinder token) throws RemoteException {
        return false;
    }

    @Override
    public void setGamePkgName(String packageName) throws RemoteException {
    }

    @Override
    public void notifyUiMode(int mode) throws RemoteException {
    }

    @Override
    public void setActivePhysicalDisplayId(long id) throws RemoteException {
    }

    @Override
    public void notifyPanoramicAODMode(boolean mode) throws RemoteException {
    }

    @Override
    public boolean getDsrCapability(String feature) throws RemoteException {
        return false;
    }

    @Override
    public int setDsrState(String feature, boolean enabled) throws RemoteException {
        return 0;
    }

    @Override
    public void setPanelScaleUpState(int state) throws RemoteException {
    }

    @Override
    public void setDynamicTeStatus(int status) throws RemoteException {
    }

    @Override
    public boolean setFrameRateTargetControlWithToken(float rate, String packageName, boolean a, String b, android.os.IBinder token) throws RemoteException {
        return false;
    }

    @Override
    public boolean isCheckOplusTest(String packageName) throws RemoteException {
        return false;
    }

    @Override
    public void initSinglePulseOnSwitchUser() throws RemoteException {
    }

    @Override
    public void skipEnableSyntheticVsyncWithToken(boolean enabled, android.os.IBinder token) throws RemoteException {
    }

    @Override
    public void setTsSmoothProcInfoByCosa(String info) throws RemoteException {
    }

    @Override
    public void setGameFilterWithToken(int filter, android.os.IBinder token) throws RemoteException {
    }

    @Override
    public void setVsyncAppOffset(boolean enabled, int a, int b) throws RemoteException {
    }

    @Override
    public String getRefreshRateInfo() throws RemoteException {
        return "";
    }

    @Override
    public void setGameBattleStatusWithToken(boolean status, String packageName, android.os.IBinder token) throws RemoteException {
    }

    @Override
    public void setAbutmentModeWithToken(boolean mode, android.os.IBinder token) throws RemoteException {
    }

    @Override
    public String getICCapability(int type, String feature) throws RemoteException {
        return "";
    }

    @Override
    public int setICFunctionState(int type, String feature, int a, int b, String c) throws RemoteException {
        return 0;
    }

    @Override
    public void registerOplusICCallback(int type, String feature, com.oplus.vrr.IOPlusMEMCCallback callback) throws RemoteException {
    }

    @Override
    public void unRegisterOplusICCallback(int type, String feature, com.oplus.vrr.IOPlusMEMCCallback callback) throws RemoteException {
    }

    private static final int TRANSACTION_NOTIFY_LAUNCHER_EVENT =
            IBinder.FIRST_CALL_TRANSACTION + 34;

    @Override
    public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws RemoteException {
        if (code == TRANSACTION_NOTIFY_LAUNCHER_EVENT && (flags & IBinder.FLAG_ONEWAY) != 0) {
            data.enforceInterface(DESCRIPTOR);
            data.readInt();
            return true;
        }
        return super.onTransact(code, data, reply, flags);
    }

}
