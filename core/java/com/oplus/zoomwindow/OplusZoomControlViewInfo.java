package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomControlViewInfo implements Parcelable {
    public static final Creator<OplusZoomControlViewInfo> CREATOR = new Creator<OplusZoomControlViewInfo>() {
        @Override
        public OplusZoomControlViewInfo createFromParcel(Parcel in) {
            return new OplusZoomControlViewInfo(in);
        }

        @Override
        public OplusZoomControlViewInfo[] newArray(int size) {
            return new OplusZoomControlViewInfo[size];
        }
    };

    public OplusZoomControlViewInfo() {
    }

    private OplusZoomControlViewInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
