package com.oplus.media;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMediaEvent implements Parcelable {
    public static final Creator<OplusMediaEvent> CREATOR = new Creator<OplusMediaEvent>() {
        @Override
        public OplusMediaEvent createFromParcel(Parcel in) {
            return new OplusMediaEvent(in);
        }

        @Override
        public OplusMediaEvent[] newArray(int size) {
            return new OplusMediaEvent[size];
        }
    };

    public OplusMediaEvent() {
    }

    private OplusMediaEvent(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
