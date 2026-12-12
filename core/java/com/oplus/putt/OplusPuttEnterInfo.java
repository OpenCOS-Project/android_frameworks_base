package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusPuttEnterInfo implements Parcelable {
    public static final Creator<OplusPuttEnterInfo> CREATOR = new Creator<OplusPuttEnterInfo>() {
        @Override
        public OplusPuttEnterInfo createFromParcel(Parcel in) {
            return new OplusPuttEnterInfo(in);
        }

        @Override
        public OplusPuttEnterInfo[] newArray(int size) {
            return new OplusPuttEnterInfo[size];
        }
    };

    public OplusPuttEnterInfo() {
    }

    private OplusPuttEnterInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
