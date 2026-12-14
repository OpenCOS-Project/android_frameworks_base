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

    private OplusSystemUpdateInfo(Parcel in) {
        mUpdateType = in.readInt();
        mUpdated = in.readBoolean();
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
        dest.writeInt(mUpdateType);
        dest.writeBoolean(mUpdated);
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
        this.mUpdated = arg0 != TYPE_NO_UPDATE;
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

    private java.lang.String mFailedMsg;

    private int mFailedType;

    private boolean mUpdateSucc;

    private int mUpdateType;

    private boolean mUpdated;
}
