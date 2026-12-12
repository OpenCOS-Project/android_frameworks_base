package com.oplus.ota;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusSystemUpdateInfo implements Parcelable {
    public static final Creator<OplusSystemUpdateInfo> CREATOR = new Creator<OplusSystemUpdateInfo>() {
        @Override
        public OplusSystemUpdateInfo createFromParcel(Parcel in) {
            return new OplusSystemUpdateInfo(in);
        }

        @Override
        public OplusSystemUpdateInfo[] newArray(int size) {
            return new OplusSystemUpdateInfo[size];
        }
    };

    public OplusSystemUpdateInfo() {
    }

    private OplusSystemUpdateInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
