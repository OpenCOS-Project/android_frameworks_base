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

    private OplusAccessControlInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
