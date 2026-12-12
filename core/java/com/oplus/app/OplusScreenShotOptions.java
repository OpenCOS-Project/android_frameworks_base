package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusScreenShotOptions implements Parcelable {
    public static final Creator<OplusScreenShotOptions> CREATOR = new Creator<OplusScreenShotOptions>() {
        @Override
        public OplusScreenShotOptions createFromParcel(Parcel in) {
            return new OplusScreenShotOptions(in);
        }

        @Override
        public OplusScreenShotOptions[] newArray(int size) {
            return new OplusScreenShotOptions[size];
        }
    };

    public OplusScreenShotOptions() {
    }

    private OplusScreenShotOptions(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
