package com.oplus.compactwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusCompactWindowInfo implements Parcelable {
    public static final Creator<OplusCompactWindowInfo> CREATOR = new Creator<OplusCompactWindowInfo>() {
        @Override
        public OplusCompactWindowInfo createFromParcel(Parcel in) {
            return new OplusCompactWindowInfo(in);
        }

        @Override
        public OplusCompactWindowInfo[] newArray(int size) {
            return new OplusCompactWindowInfo[size];
        }
    };

    public OplusCompactWindowInfo() {
    }

    private OplusCompactWindowInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
