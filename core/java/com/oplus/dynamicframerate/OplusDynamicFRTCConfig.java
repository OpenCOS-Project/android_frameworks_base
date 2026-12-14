package com.oplus.dynamicframerate;

@android.annotation.Hide
public class OplusDynamicFRTCConfig implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFRTCConfig> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFRTCConfig>() {
                @Override
                public com.oplus.dynamicframerate.OplusDynamicFRTCConfig createFromParcel(android.os.Parcel source) {
                    return new com.oplus.dynamicframerate.OplusDynamicFRTCConfig(source);
                }
                @Override
                public com.oplus.dynamicframerate.OplusDynamicFRTCConfig[] newArray(int size) {
                    return new com.oplus.dynamicframerate.OplusDynamicFRTCConfig[size];
                }
            };
    public java.lang.String mFrameRateLevelListFor120;
    public java.lang.String mFrameRateLevelListFor144;
    public java.lang.String mFrameRateLevelListFor165;
    public java.lang.String mFrameRateLevelListFor90;
    public int mFrtcInfoFlag;
    public java.lang.String mLevelThresholdFor120;
    public java.lang.String mLevelThresholdFor144;
    public java.lang.String mLevelThresholdFor165;
    public java.lang.String mLevelThresholdFor90;
    public int mTargetRateOutputMode;
    public OplusDynamicFRTCConfig() {
    }
    protected OplusDynamicFRTCConfig(android.os.Parcel arg0) {
    }
    public void cloneConfig(com.oplus.dynamicframerate.OplusDynamicFRTCConfig arg0) {
    }
    public int describeContents() {
        return 0;
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
