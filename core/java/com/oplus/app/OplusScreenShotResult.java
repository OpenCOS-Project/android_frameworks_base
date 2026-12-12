package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusScreenShotResult implements Parcelable {
    public static final Creator<OplusScreenShotResult> CREATOR = new Creator<OplusScreenShotResult>() {
        @Override
        public OplusScreenShotResult createFromParcel(Parcel in) {
            return new OplusScreenShotResult(in);
        }

        @Override
        public OplusScreenShotResult[] newArray(int size) {
            return new OplusScreenShotResult[size];
        }
    };

    public OplusScreenShotResult() {
    }

    private OplusScreenShotResult(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
