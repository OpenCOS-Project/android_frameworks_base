package com.oplus.animation;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class LaunchViewInfo implements Parcelable {
    public static final Creator<LaunchViewInfo> CREATOR = new Creator<LaunchViewInfo>() {
        @Override
        public LaunchViewInfo createFromParcel(Parcel in) {
            return new LaunchViewInfo(in);
        }

        @Override
        public LaunchViewInfo[] newArray(int size) {
            return new LaunchViewInfo[size];
        }
    };

    public LaunchViewInfo() {
    }

    private LaunchViewInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
