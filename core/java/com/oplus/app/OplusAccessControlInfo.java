package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAccessControlInfo implements Parcelable {
    public static final Creator<OplusAccessControlInfo> CREATOR =
            new Creator<OplusAccessControlInfo>() {
        @Override
        public OplusAccessControlInfo createFromParcel(Parcel in) {
            return new OplusAccessControlInfo(in);
        }

        @Override
        public OplusAccessControlInfo[] newArray(int size) {
            return new OplusAccessControlInfo[size];
        }
    };

    public OplusAccessControlInfo() {
    }

    protected OplusAccessControlInfo(Parcel in) {
        isEncrypted = in.readBoolean();
        isHideIcon = in.readBoolean();
        isHideInRecent = in.readBoolean();
        isHideNotice = in.readBoolean();
        mName = (java.lang.String) in.readValue(getClass().getClassLoader());
        userId = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(isEncrypted);
        dest.writeBoolean(isHideIcon);
        dest.writeBoolean(isHideInRecent);
        dest.writeBoolean(isHideNotice);
        dest.writeValue(mName);
        dest.writeInt(userId);
    }

    public boolean isEncrypted;

    public boolean isHideIcon;

    public boolean isHideInRecent;

    public boolean isHideNotice;

    public java.lang.String mName;

    public int userId;
}
