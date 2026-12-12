package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomFloatHandleViewInfo implements Parcelable {
    public static final Creator<OplusZoomFloatHandleViewInfo> CREATOR = new Creator<OplusZoomFloatHandleViewInfo>() {
        @Override
        public OplusZoomFloatHandleViewInfo createFromParcel(Parcel in) {
            return new OplusZoomFloatHandleViewInfo(in);
        }

        @Override
        public OplusZoomFloatHandleViewInfo[] newArray(int size) {
            return new OplusZoomFloatHandleViewInfo[size];
        }
    };

    public OplusZoomFloatHandleViewInfo() {
    }

    private OplusZoomFloatHandleViewInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
