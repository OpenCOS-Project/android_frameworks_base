package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomWindowRUSConfig implements Parcelable {
    public static final Creator<OplusZoomWindowRUSConfig> CREATOR = new Creator<OplusZoomWindowRUSConfig>() {
        @Override
        public OplusZoomWindowRUSConfig createFromParcel(Parcel in) {
            return new OplusZoomWindowRUSConfig(in);
        }

        @Override
        public OplusZoomWindowRUSConfig[] newArray(int size) {
            return new OplusZoomWindowRUSConfig[size];
        }
    };

    public OplusZoomWindowRUSConfig() {
    }

    protected OplusZoomWindowRUSConfig(Parcel in) {
        mCornerRadius = in.readFloat();
        mCpnList = (java.util.List) in.readValue(getClass().getClassLoader());
        mForcedRelaunchCpnList = (java.util.List) in.readValue(getClass().getClassLoader());
        mForcedShowToastPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mNotShowToastPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mOnlySupportPkgListSwitch = in.readBoolean();
        mOplusZoomWindowRegion = (com.oplus.zoomwindow.OplusZoomWindowRegion) in.readValue(getClass().getClassLoader());
        mOplusZoomWindowSize = (com.oplus.zoomwindow.OplusZoomWindowSize) in.readValue(getClass().getClassLoader());
        mPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mReplyPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mShowToastSwitch = in.readBoolean();
        mSupportStartZoomOnNewTaskSwitch = in.readBoolean();
        mUnRelaunchCpnList = (java.util.List) in.readValue(getClass().getClassLoader());
        mUnReusedCpnList = (java.util.List) in.readValue(getClass().getClassLoader());
        mUnSupportCallerPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mUnSupportCpnList = (java.util.List) in.readValue(getClass().getClassLoader());
        mUnSupportPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mUnusedZoomDisplayInfoPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mVersion = in.readInt();
        mVersionLimitPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mVersionLimitReplyPkgList = (java.util.List) in.readValue(getClass().getClassLoader());
        mZoomWindowSwitch = in.readBoolean();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(mCornerRadius);
        dest.writeValue(mCpnList);
        dest.writeValue(mForcedRelaunchCpnList);
        dest.writeValue(mForcedShowToastPkgList);
        dest.writeValue(mNotShowToastPkgList);
        dest.writeBoolean(mOnlySupportPkgListSwitch);
        dest.writeValue(mOplusZoomWindowRegion);
        dest.writeValue(mOplusZoomWindowSize);
        dest.writeValue(mPkgList);
        dest.writeValue(mReplyPkgList);
        dest.writeBoolean(mShowToastSwitch);
        dest.writeBoolean(mSupportStartZoomOnNewTaskSwitch);
        dest.writeValue(mUnRelaunchCpnList);
        dest.writeValue(mUnReusedCpnList);
        dest.writeValue(mUnSupportCallerPkgList);
        dest.writeValue(mUnSupportCpnList);
        dest.writeValue(mUnSupportPkgList);
        dest.writeValue(mUnusedZoomDisplayInfoPkgList);
        dest.writeInt(mVersion);
        dest.writeValue(mVersionLimitPkgList);
        dest.writeValue(mVersionLimitReplyPkgList);
        dest.writeBoolean(mZoomWindowSwitch);
    }

    private float mCornerRadius;

    private java.util.List mCpnList;

    private java.util.List mForcedRelaunchCpnList;

    private java.util.List mForcedShowToastPkgList;

    private java.util.List mNotShowToastPkgList;

    private boolean mOnlySupportPkgListSwitch;

    private com.oplus.zoomwindow.OplusZoomWindowRegion mOplusZoomWindowRegion;

    private com.oplus.zoomwindow.OplusZoomWindowSize mOplusZoomWindowSize;

    private java.util.List mPkgList;

    private java.util.List mReplyPkgList;

    private boolean mShowToastSwitch;

    private boolean mSupportStartZoomOnNewTaskSwitch;

    private java.util.List mUnRelaunchCpnList;

    private java.util.List mUnReusedCpnList;

    private java.util.List mUnSupportCallerPkgList;

    private java.util.List mUnSupportCpnList;

    private java.util.List mUnSupportPkgList;

    private java.util.List mUnusedZoomDisplayInfoPkgList;

    private int mVersion;

    private java.util.List mVersionLimitPkgList;

    private java.util.List mVersionLimitReplyPkgList;

    private boolean mZoomWindowSwitch;

    public float getCornerRadius() {
        return mCornerRadius;
    }

    public java.util.List getCpnList() {
        return mCpnList;
    }

    public java.util.List getDismissZoomWindowPkgList() {
        return mDismissZoomWindowPkgList;
    }

    public java.util.List getForcedRelaunchCpnList() {
        return mForcedRelaunchCpnList;
    }

    public java.util.List getForcedShowToastPkgList() {
        return mForcedShowToastPkgList;
    }

    public java.util.List getNotShowToastPkgList() {
        return mNotShowToastPkgList;
    }

    public boolean getOnlySupportPkgListSwitch() {
        return mOnlySupportPkgListSwitch;
    }

    public com.oplus.zoomwindow.OplusZoomWindowRegion getOplusZoomWindowRegion() {
        return mOplusZoomWindowRegion;
    }

    public com.oplus.zoomwindow.OplusZoomWindowSize getOplusZoomWindowSize() {
        return mOplusZoomWindowSize;
    }

    public java.util.List getPkgList() {
        return mPkgList;
    }

    public java.util.List getReplyPkgList() {
        return mReplyPkgList;
    }

    public boolean getShowToastSwitch() {
        return mShowToastSwitch;
    }

    public java.util.List getUnRelaunchCpnList() {
        return mUnRelaunchCpnList;
    }

    public java.util.List getUnReusedCpnList() {
        return mUnReusedCpnList;
    }

    public java.util.List getUnSupportCallerPkgList() {
        return mUnSupportCallerPkgList;
    }

    public java.util.List getUnSupportCpnList() {
        return mUnSupportCpnList;
    }

    public java.util.List getUnSupportPkgList() {
        return mUnSupportPkgList;
    }

    public java.util.List getUnusedZoomDisplayInfoPkgList() {
        return mUnusedZoomDisplayInfoPkgList;
    }

    public int getVersion() {
        return mVersion;
    }

    public java.util.List getVersionLimitPkgList() {
        return mVersionLimitPkgList;
    }

    public java.util.List getVersionLimitReplyPkgList() {
        return mVersionLimitReplyPkgList;
    }

    public boolean getZoomWindowSwitch() {
        return mZoomWindowSwitch;
    }

    public boolean isSupportStartZoomOnNewTaskSwitch() {
        return mSupportStartZoomOnNewTaskSwitch;
    }

    public void setCornerRadius(float arg0) {
        this.mCornerRadius = arg0;
    }

    public void setCpnList(java.util.List arg0) {
        this.mCpnList = arg0;
    }

    public void setDismissZoomWindowPkgList(java.util.List arg0) {
        this.mDismissZoomWindowPkgList = arg0;
    }

    public void setForcedRelaunchCpnList(java.util.List arg0) {
        this.mForcedRelaunchCpnList = arg0;
    }

    public void setForcedShowToastPkgList(java.util.List arg0) {
        this.mForcedShowToastPkgList = arg0;
    }

    public void setNotShowToastPkgList(java.util.List arg0) {
        this.mNotShowToastPkgList = arg0;
    }

    public void setOnlySupportPkgListSwitch(boolean arg0) {
        this.mOnlySupportPkgListSwitch = arg0;
    }

    public void setOplusZoomWindowRegion(com.oplus.zoomwindow.OplusZoomWindowRegion arg0) {
        this.mOplusZoomWindowRegion = arg0;
    }

    public void setOplusZoomWindowSize(com.oplus.zoomwindow.OplusZoomWindowSize arg0) {
        this.mOplusZoomWindowSize = arg0;
    }

    public void setPkgList(java.util.List arg0) {
        this.mPkgList = arg0;
    }

    public void setReplyPkgList(java.util.List arg0) {
        this.mReplyPkgList = arg0;
    }

    public void setShowToastSwitch(boolean arg0) {
        this.mShowToastSwitch = arg0;
    }

    public void setSupportStartZoomOnNewTaskSwitch(boolean arg0) {
        this.mSupportStartZoomOnNewTaskSwitch = arg0;
    }

    public void setUnRelaunchCpnList(java.util.List arg0) {
        this.mUnRelaunchCpnList = arg0;
    }

    public void setUnReusedCpnList(java.util.List arg0) {
        this.mUnReusedCpnList = arg0;
    }

    public void setUnSupportCallerPkgList(java.util.List arg0) {
        this.mUnSupportCallerPkgList = arg0;
    }

    public void setUnSupportCpnList(java.util.List arg0) {
        this.mUnSupportCpnList = arg0;
    }

    public void setUnSupportPkgList(java.util.List arg0) {
        this.mUnSupportPkgList = arg0;
    }

    public void setUnusedZoomDisplayInfoPkgList(java.util.List arg0) {
        this.mUnusedZoomDisplayInfoPkgList = arg0;
    }

    public void setVersion(int arg0) {
        this.mVersion = arg0;
    }

    public void setVersionLimitPkgList(java.util.List arg0) {
        this.mVersionLimitPkgList = arg0;
    }

    public void setVersionLimitReplyPkgList(java.util.List arg0) {
        this.mVersionLimitReplyPkgList = arg0;
    }

    public void setZoomWindowSwitch(boolean arg0) {
        this.mZoomWindowSwitch = arg0;
    }

    private java.util.List mDismissZoomWindowPkgList;
}
