package com.oplus.screenshot;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusLongshotEvent implements Parcelable {
    public static final Creator<OplusLongshotEvent> CREATOR = new Creator<OplusLongshotEvent>() {
        @Override
        public OplusLongshotEvent createFromParcel(Parcel in) {
            return new OplusLongshotEvent(in);
        }

        @Override
        public OplusLongshotEvent[] newArray(int size) {
            return new OplusLongshotEvent[size];
        }
    };

    public OplusLongshotEvent() {
    }

    protected OplusLongshotEvent(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public OplusLongshotEvent(java.lang.String arg0, int arg1, boolean arg2) {
        this.mSource = arg0;
        this.mOffset = arg1;
        this.mIsOverScroll = arg2;
    }

    public void readFromParcel(android.os.Parcel arg0) {
    }

    private boolean mIsOverScroll;

    private int mOffset;

    private java.lang.String mSource;
}
