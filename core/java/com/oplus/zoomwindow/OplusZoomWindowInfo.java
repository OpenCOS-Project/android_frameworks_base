package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomWindowInfo implements Parcelable {
    public static final Creator<OplusZoomWindowInfo> CREATOR = new Creator<OplusZoomWindowInfo>() {
        @Override
        public OplusZoomWindowInfo createFromParcel(Parcel in) {
            return new OplusZoomWindowInfo(in);
        }

        @Override
        public OplusZoomWindowInfo[] newArray(int size) {
            return new OplusZoomWindowInfo[size];
        }
    };

    public OplusZoomWindowInfo() {
    }

    private OplusZoomWindowInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
