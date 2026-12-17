package com.oplus.globaldrag;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusGlobalDragAndDropRUSConfig implements Parcelable {
    public static final Creator<OplusGlobalDragAndDropRUSConfig> CREATOR = new Creator<OplusGlobalDragAndDropRUSConfig>() {
        @Override
        public OplusGlobalDragAndDropRUSConfig createFromParcel(Parcel in) {
            return new OplusGlobalDragAndDropRUSConfig(in);
        }

        @Override
        public OplusGlobalDragAndDropRUSConfig[] newArray(int size) {
            return new OplusGlobalDragAndDropRUSConfig[size];
        }
    };

    public OplusGlobalDragAndDropRUSConfig() {
    }

    protected OplusGlobalDragAndDropRUSConfig(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public java.lang.String getFilterName() {
        return mFilterName;
    }

    public boolean getGlobalDragShareSwitch() {
        return false;
    }

    public java.util.List getSupportDragPkgList() {
        return mSupportDragPkgList;
    }

    public java.util.List getSupportDropPkgList() {
        return mSupportDropPkgList;
    }

    public java.util.List getUnSupportCpnList() {
        return mUnSupportCpnList;
    }

    public int getVersion() {
        return mVersion;
    }

    public void setFilterName(java.lang.String arg0) {
        this.mFilterName = arg0;
    }

    public void setGlobalDragShareSwitch(boolean arg0) {
    }

    public void setSupportDragPkgList(java.util.List arg0) {
        this.mSupportDragPkgList = arg0;
    }

    public void setSupportDropPkgList(java.util.List arg0) {
        this.mSupportDropPkgList = arg0;
    }

    public void setUnSupportCpnList(java.util.List arg0) {
        this.mUnSupportCpnList = arg0;
    }

    public void setVersion(int arg0) {
        this.mVersion = arg0;
    }

    private java.lang.String mFilterName;

    private java.util.List mSupportDragPkgList;

    private java.util.List mSupportDropPkgList;

    private java.util.List mUnSupportCpnList;

    private int mVersion;
}
