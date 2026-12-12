package com.oplus.screenshot;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusLongshotDump implements Parcelable {
    public static final Creator<OplusLongshotDump> CREATOR = new Creator<OplusLongshotDump>() {
        @Override
        public OplusLongshotDump createFromParcel(Parcel in) {
            return new OplusLongshotDump(in);
        }

        @Override
        public OplusLongshotDump[] newArray(int size) {
            return new OplusLongshotDump[size];
        }
    };

    public OplusLongshotDump() {
    }

    private OplusLongshotDump(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
