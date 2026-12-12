package com.oplus.screenmode;

/** @hide */
interface IOplusScreenMode {
    void addCallback(int arg0, in com.oplus.screenmode.IOplusScreenModeCallback arg1);
    void remove(int arg0, in com.oplus.screenmode.IOplusScreenModeCallback arg1);
    void setClientRefreshRate(IBinder arg0, int arg1);
    boolean requestRefreshRate(boolean arg0, int arg1);
    boolean supportDisplayCompat(String arg0, int arg1);
    boolean setHighTemperatureStatus(int arg0, int arg1);
    void setFollowFocusEnable(boolean arg0);
    void enterDCAndLowBrightnessMode(boolean arg0);
    boolean isDisplayCompat(String arg0, int arg1);
    void enterPSMode(boolean arg0);
    void enterPSModeOnRate(boolean arg0, int arg1);
    boolean requestGameRefreshRate(String arg0, int arg1);
    boolean requestRefreshRateWithToken(boolean arg0, int arg1, IBinder arg2);
    boolean getGameList(in android.os.Bundle arg0);
    String getDisableOverrideViewList(String arg0);
    void enterPSModeOnRateWithToken(boolean arg0, int arg1, IBinder arg2);
    void overrideWindowRefreshRate(IBinder arg0, int arg1);
    void keepHighRefreshRate(int arg0);
    void updateFpsWhenDcChange(boolean arg0);
    void setMemcWorkStatus(boolean arg0);
    boolean requestMemcRefreshRate(boolean arg0, int arg1);
    int setDownScale(String arg0, float arg1, boolean arg2, boolean arg3);
    android.os.Bundle getDownScale(String arg0);
    void enterHighBrightnessMode(boolean arg0, int arg1);
    boolean setAppOverrideRefreshRate(String arg0, int arg1, int arg2);
    int getAppOverrideRefreshRate(String arg0, int arg1);
    android.os.Bundle getAppOverrideRefreshRateList();
    boolean removeCustomizeRefreshRate(String arg0);
    boolean removeAllCustomizeRefreshRate();
    boolean removeAllCustomizeRefreshRateByMode(int arg0);
    boolean requestNearFlashWithToken(boolean arg0, int arg1, IBinder arg2);
    void enterBrightnessChangeToFlicker(boolean arg0, int arg1);
    boolean requestRefreshRateCommon(int arg0, int arg1, float arg2, in android.os.Bundle arg3);
    void setMaxRefreshRateInDC(int arg0);
    void setDualZoomWinLimit(int arg0);
    android.os.Bundle getVoteInfo(int arg0);
    void syncBoostRateToHighTemp(String arg0, int arg1);
}
