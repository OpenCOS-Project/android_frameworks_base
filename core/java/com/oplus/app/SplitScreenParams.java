package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class SplitScreenParams implements Parcelable {
    public static final Creator<SplitScreenParams> CREATOR = new Creator<SplitScreenParams>() {
        @Override
        public SplitScreenParams createFromParcel(Parcel in) {
            return new SplitScreenParams(in);
        }

        @Override
        public SplitScreenParams[] newArray(int size) {
            return new SplitScreenParams[size];
        }
    };

    public SplitScreenParams() {
    }

    protected SplitScreenParams(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
