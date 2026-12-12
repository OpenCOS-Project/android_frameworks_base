package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppExitInfo implements Parcelable {
    public static final Creator<OplusAppExitInfo> CREATOR = new Creator<OplusAppExitInfo>() {
        @Override
        public OplusAppExitInfo createFromParcel(Parcel in) {
            return new OplusAppExitInfo(in);
        }

        @Override
        public OplusAppExitInfo[] newArray(int size) {
            return new OplusAppExitInfo[size];
        }
    };

    public OplusAppExitInfo() {
    }

    private OplusAppExitInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
