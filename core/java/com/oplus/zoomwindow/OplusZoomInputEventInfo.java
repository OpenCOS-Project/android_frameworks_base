package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomInputEventInfo implements Parcelable {
    public static final Creator<OplusZoomInputEventInfo> CREATOR = new Creator<OplusZoomInputEventInfo>() {
        @Override
        public OplusZoomInputEventInfo createFromParcel(Parcel in) {
            return new OplusZoomInputEventInfo(in);
        }

        @Override
        public OplusZoomInputEventInfo[] newArray(int size) {
            return new OplusZoomInputEventInfo[size];
        }
    };

    public OplusZoomInputEventInfo() {
    }

    private OplusZoomInputEventInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
