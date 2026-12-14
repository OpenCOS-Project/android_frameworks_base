package com.oplus.util;

@android.annotation.Hide
public final class OplusPackageFreezeData implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.oplus.util.OplusPackageFreezeData> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.util.OplusPackageFreezeData>() {
                @Override
                public com.oplus.util.OplusPackageFreezeData createFromParcel(android.os.Parcel source) {
                    return new com.oplus.util.OplusPackageFreezeData(source);
                }
                @Override
                public com.oplus.util.OplusPackageFreezeData[] newArray(int size) {
                    return new com.oplus.util.OplusPackageFreezeData[size];
                }
            };
    private int mCurAdj;
    private android.os.Bundle mExtras;
    private java.util.List mPackageList;
    private int mPid;
    private java.lang.String mProcessName;
    private int mUid;
    private int mUserId;
    public OplusPackageFreezeData() {
    }
    public OplusPackageFreezeData(android.os.Parcel arg0) {
    }
    public int describeContents() {
        return 0;
    }
    public int getCurAdj() {
        return 0;
    }
    public android.os.Bundle getExtras() {
        return null;
    }
    public java.util.List getPackageList() {
        return null;
    }
    public int getPid() {
        return 0;
    }
    public java.lang.String getProcessName() {
        return null;
    }
    public int getUid() {
        return 0;
    }
    public int getUserId() {
        return 0;
    }
    public void readFromParcel(android.os.Parcel arg0) {
    }
    public void setCurAdj(int arg0) {
    }
    public void setExtras(android.os.Bundle arg0) {
    }
    public void setPackageList(java.util.List arg0) {
    }
    public void setPid(int arg0) {
    }
    public void setProcessName(java.lang.String arg0) {
    }
    public void setUid(int arg0) {
    }
    public void setUserId(int arg0) {
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
