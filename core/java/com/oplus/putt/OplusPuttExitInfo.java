package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusPuttExitInfo implements Parcelable {
    public static final Creator<OplusPuttExitInfo> CREATOR = new Creator<OplusPuttExitInfo>() {
        @Override
        public OplusPuttExitInfo createFromParcel(Parcel in) {
            return new OplusPuttExitInfo(in);
        }

        @Override
        public OplusPuttExitInfo[] newArray(int size) {
            return new OplusPuttExitInfo[size];
        }
    };

    public OplusPuttExitInfo() {
    }

    private OplusPuttExitInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
