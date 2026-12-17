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

    protected OplusMediaEventFilter(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public void addDeviceId(java.lang.String arg0) {
    }

    public void addEventType(int arg0) {
    }

    public void addPlayerId(java.lang.String arg0) {
    }

    public java.util.List getDeviceIds() {
        return mDeviceIds;
    }

    public java.util.List getEventTypes() {
        return mEventTypes;
    }

    public java.util.List getPlayerIds() {
        return mPlayerIds;
    }

    private java.util.List mDeviceIds;

    private java.util.List mEventTypes;

    private java.util.List mPlayerIds;
}
