package com.oplus.miragewindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMirageWindowInfo implements Parcelable {
    public static final Creator<OplusMirageWindowInfo> CREATOR = new Creator<OplusMirageWindowInfo>() {
        @Override
        public OplusMirageWindowInfo createFromParcel(Parcel in) {
            return new OplusMirageWindowInfo(in);
        }

        @Override
        public OplusMirageWindowInfo[] newArray(int size) {
            return new OplusMirageWindowInfo[size];
        }
    };

    public OplusMirageWindowInfo() {
    }

    private OplusMirageWindowInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
