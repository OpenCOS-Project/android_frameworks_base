package com.oplus.content;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusRemovableAppInfo implements Parcelable {
    public static final Creator<OplusRemovableAppInfo> CREATOR = new Creator<OplusRemovableAppInfo>() {
        @Override
        public OplusRemovableAppInfo createFromParcel(Parcel in) {
            return new OplusRemovableAppInfo(in);
        }

        @Override
        public OplusRemovableAppInfo[] newArray(int size) {
            return new OplusRemovableAppInfo[size];
        }
    };

    public OplusRemovableAppInfo() {
    }

    protected OplusRemovableAppInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public OplusRemovableAppInfo(java.lang.String arg0) {
    }

    public java.lang.String getBaseCodePath() {
        return baseCodePath;
    }

    public java.lang.String getCodePath() {
        return codePath;
    }

    public long getFileSize() {
        return fileSize;
    }

    public java.lang.String getPackageName() {
        return packageName;
    }

    public long getVersionCode() {
        return versionCode;
    }

    public java.lang.String getVersionName() {
        return versionName;
    }

    public boolean isUninstalled() {
        return uninstalled;
    }

    public void setBaseCodePath(java.lang.String arg0) {
        this.baseCodePath = arg0;
    }

    public void setCodePath(java.lang.String arg0) {
        this.codePath = arg0;
    }

    public void setFileSize(long arg0) {
        this.fileSize = arg0;
    }

    public void setUninstalled(boolean arg0) {
        this.uninstalled = arg0;
    }

    public void setVersionCode(long arg0) {
        this.versionCode = arg0;
    }

    public void setVersionName(java.lang.String arg0) {
        this.versionName = arg0;
    }

    private java.lang.String baseCodePath;

    private java.lang.String codePath;

    private long fileSize;

    private java.lang.String packageName;

    private boolean uninstalled;

    private long versionCode;

    private java.lang.String versionName;
}
