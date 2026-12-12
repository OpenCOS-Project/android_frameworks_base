package com.oplus.media;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMediaEventFilter implements Parcelable {
    public static final Creator<OplusMediaEventFilter> CREATOR = new Creator<OplusMediaEventFilter>() {
        @Override
        public OplusMediaEventFilter createFromParcel(Parcel in) {
            return new OplusMediaEventFilter(in);
        }

        @Override
        public OplusMediaEventFilter[] newArray(int size) {
            return new OplusMediaEventFilter[size];
        }
    };

    public OplusMediaEventFilter() {
    }

    private OplusMediaEventFilter(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
