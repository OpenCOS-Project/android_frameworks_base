package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomTaskInfo implements Parcelable {
    public static final Creator<OplusZoomTaskInfo> CREATOR = new Creator<OplusZoomTaskInfo>() {
        @Override
        public OplusZoomTaskInfo createFromParcel(Parcel in) {
            return new OplusZoomTaskInfo(in);
        }

        @Override
        public OplusZoomTaskInfo[] newArray(int size) {
            return new OplusZoomTaskInfo[size];
        }
    };

    public OplusZoomTaskInfo() {
    }

    private OplusZoomTaskInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
