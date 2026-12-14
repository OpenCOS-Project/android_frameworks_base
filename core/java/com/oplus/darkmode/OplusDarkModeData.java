package com.oplus.darkmode;

@android.annotation.Hide
public class OplusDarkModeData implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.oplus.darkmode.OplusDarkModeData> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.darkmode.OplusDarkModeData>() {
                @Override
                public com.oplus.darkmode.OplusDarkModeData createFromParcel(android.os.Parcel source) {
                    return new com.oplus.darkmode.OplusDarkModeData(source);
                }
                @Override
                public com.oplus.darkmode.OplusDarkModeData[] newArray(int size) {
                    return new com.oplus.darkmode.OplusDarkModeData[size];
                }
            };
    public boolean isNightMode;
    public boolean isRelayoutAsync;
    public boolean isRusApp;
    public boolean mAlreadyClickByUser;
    public int mCurType;
    public int mIsRecommend;
    public int mOldType;
    public boolean mOpenByUser;
    public java.lang.String mPackageName;
    public long mVersionCode;
    public OplusDarkModeData() {
    }
    private OplusDarkModeData(android.os.Parcel arg0) {
    }
    public OplusDarkModeData(java.lang.String arg0) {
    }
    public int describeContents() {
        return 0;
    }
    public void readFromParcel(android.os.Parcel arg0) {
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
