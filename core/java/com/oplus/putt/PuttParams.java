package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class PuttParams implements Parcelable {
    public static final Creator<PuttParams> CREATOR = new Creator<PuttParams>() {
        @Override
        public PuttParams createFromParcel(Parcel in) {
            return new PuttParams(in);
        }

        @Override
        public PuttParams[] newArray(int size) {
            return new PuttParams[size];
        }
    };

    public PuttParams() {
    }

    private PuttParams(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
