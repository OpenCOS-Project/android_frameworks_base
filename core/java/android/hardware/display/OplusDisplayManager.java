package android.hardware.display;

import android.os.Bundle;
import android.os.IBinder;

/** @hide */
public class OplusDisplayManager {
    private static final OplusDisplayManager INSTANCE = new OplusDisplayManager();

    public static final int DEFAULT_BACKLIGHT = 125;

    public OplusDisplayManager() {
    }

    public static OplusDisplayManager getInstance() {
        return INSTANCE;
    }

    public int getBacklightFromNit(int displayId, float nit) {
        return Math.max(0, Math.min(255, Math.round(nit)));
    }

    public float getBrightnessFromNit(int displayId, float nit) {
        return nit;
    }

    public float[] getBrightnessArrayByNit(float nit) {
        return new float[] {nit};
    }

    public int getCurrentScreenBrightness(int displayId) {
        return DEFAULT_BACKLIGHT;
    }

    public float getDefaultDisplayBrightness(int displayId) {
        return 0.5f;
    }

    public float getMinDisplayBrightness(int displayId) {
        return 0.0f;
    }

    public float getNitFromBrightness(int displayId, float brightness) {
        return brightness;
    }

    public float getNormalMaxDisplayBrightness(int displayId) {
        return 1.0f;
    }

    public float getShakeRangeMaxLux(int displayId) {
        return 0.0f;
    }

    public float getValueByCurve(int displayId, String curve, float value) {
        return value;
    }

    public IBinder getPhysicalDisplayToken(long physicalDisplayId) {
        return null;
    }

    public Bundle getScreenMultiBitsSupport() {
        return new Bundle();
    }

    public Bundle getScreenProductionTime() {
        return new Bundle();
    }

    public void connectWifiDisplay(String address) {
    }

    public void startWifiDisplayScan() {
    }

    public void stopWifiDisplayScan() {
    }

    public boolean registerClient(IBinder client) {
        return false;
    }

    public boolean setAutoBrightnessAdj(float adj) {
        return false;
    }

    public boolean setCameraBrightnessCurveEnabled(boolean enabled) {
        return false;
    }

    public void setDisplayPowerMode(int mode) {
    }

    public void setFakeCct(int displayId, boolean enable, int cct) {
    }

    public void setFakeLut(int displayId, boolean enable, float lut, float value) {
    }

    public void setFakeLux(int displayId, boolean enable, int lux, int value) {
    }

    public void setFatigueStatus(int status) {
    }

    public void setGameColorSpaceData(String packageName, int mode, int value, String data) {
    }

    public void setGameEyeProtState(String packageName, int state) {
    }

    public void setSpecBrightness(int displayId, String spec, int brightness) {
    }

    public void setTemporaryAutoBrightnessAdjustment(float adj) {
    }

    public void setTemporaryBrightness(int displayId, float brightness) {
    }

    public boolean isEyeProtBlackListGame(String packageName) {
        return false;
    }

    public boolean isGameColorSpaceBlackList(String packageName) {
        return false;
    }

    public boolean isGameSceneBeautifyWhiteList(String packageName) {
        return false;
    }

    public boolean isSupportCameraBrightnessCurve() {
        return false;
    }

    public boolean isSupportLiveBrightness() {
        return false;
    }

    public boolean isSupportSinglePulseDimming() {
        return false;
    }

    public boolean isSupportSinglePulseDimmingInEyeProtect() {
        return false;
    }

    public boolean isSupportUpgradeUIDevices() {
        return false;
    }
}
