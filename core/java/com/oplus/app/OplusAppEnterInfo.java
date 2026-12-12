package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppEnterInfo implements Parcelable {
    public static final Creator<OplusAppEnterInfo> CREATOR = new Creator<OplusAppEnterInfo>() {
        @Override
        public OplusAppEnterInfo createFromParcel(Parcel in) {
            return new OplusAppEnterInfo(in);
        }

        @Override
        public OplusAppEnterInfo[] newArray(int size) {
            return new OplusAppEnterInfo[size];
        }
    };

    public OplusAppEnterInfo() {
    }

    private OplusAppEnterInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
