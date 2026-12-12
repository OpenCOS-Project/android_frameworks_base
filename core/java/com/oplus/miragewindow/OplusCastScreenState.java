package com.oplus.miragewindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusCastScreenState implements Parcelable {
    public static final Creator<OplusCastScreenState> CREATOR = new Creator<OplusCastScreenState>() {
        @Override
        public OplusCastScreenState createFromParcel(Parcel in) {
            return new OplusCastScreenState(in);
        }

        @Override
        public OplusCastScreenState[] newArray(int size) {
            return new OplusCastScreenState[size];
        }
    };

    public OplusCastScreenState() {
    }

    private OplusCastScreenState(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
