package com.oplus.ota;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusSystemUpdateInfo implements Parcelable {
    public static final Creator<OplusSystemUpdateInfo> CREATOR = new Creator<OplusSystemUpdateInfo>() {
        @Override
        public OplusSystemUpdateInfo createFromParcel(Parcel in) {
            return new OplusSystemUpdateInfo(in);
        }

        @Override
        public OplusSystemUpdateInfo[] newArray(int size) {
            return new OplusSystemUpdateInfo[size];
        }
    };

    public OplusSystemUpdateInfo() {
    }

    protected OplusSystemUpdateInfo(Parcel in) {
        mUpdated = in.readBoolean();
        mUpdateType = in.readInt();
        mUpdateSucc = in.readBoolean();
        mFailedType = in.readInt();
        mFailedMsg = in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(mUpdated);
        dest.writeInt(mUpdateType);
        dest.writeBoolean(mUpdateSucc);
        dest.writeInt(mFailedType);
        dest.writeString(mFailedMsg);
    }

    public static final int TYPE_NO_UPDATE = 0;

    public static final int TYPE_OTA_UPDATE = 1;

    public static final int TYPE_RECOVERY_UPDATE = 3;

    public static final int TYPE_SAU_UPDATE = 2;

    public OplusSystemUpdateInfo(int arg0, boolean arg1, int arg2, java.lang.String arg3) {
        this.mUpdateType = arg0;
        this.mUpdateSucc = arg1;
        this.mUpdated = true;
        this.mFailedType = arg2;
        this.mFailedMsg = arg3;
    }

    public java.lang.String getFailedMsg() {
        return mFailedMsg;
    }

    public int getFailedType() {
        return mFailedType;
    }

    public int getUpdateType() {
        return mUpdateType;
    }

    public boolean isUpdateSucc() {
        return mUpdateSucc;
    }

    public boolean isUpdated() {
        return mUpdated;
    }

    public void setUpdateType(int updateType) {
        mUpdateType = updateType;
        mUpdated = true;
    }

    public void setUpdateSucc(boolean updateSucc) {
        mUpdateSucc = updateSucc;
        mUpdated = true;
    }

    public void setFailedType(int failedType) {
        mFailedType = failedType;
    }

    public void setFailedMsg(java.lang.String failedMsg) {
        mFailedMsg = failedMsg;
    }

    @Override
    public java.lang.String toString() {
        return "OplusSystemUpdateInfo{mUpdated=" + mUpdated
                + ", mUpdateType=" + mUpdateType
                + ", mUpdateSucc=" + mUpdateSucc
                + ", mFailedType=" + mFailedType
                + ", mFailedMsg=" + mFailedMsg + "}";
    }

    private java.lang.String mFailedMsg = "";

    private int mFailedType;

    private boolean mUpdateSucc;

    private int mUpdateType;

    private boolean mUpdated;
}
