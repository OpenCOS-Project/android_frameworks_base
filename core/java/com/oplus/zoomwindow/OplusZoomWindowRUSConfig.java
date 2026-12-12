package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomWindowRUSConfig implements Parcelable {
    public static final Creator<OplusZoomWindowRUSConfig> CREATOR = new Creator<OplusZoomWindowRUSConfig>() {
        @Override
        public OplusZoomWindowRUSConfig createFromParcel(Parcel in) {
            return new OplusZoomWindowRUSConfig(in);
        }

        @Override
        public OplusZoomWindowRUSConfig[] newArray(int size) {
            return new OplusZoomWindowRUSConfig[size];
        }
    };

    public OplusZoomWindowRUSConfig() {
    }

    private OplusZoomWindowRUSConfig(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
