package com.oplus.miragewindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMirageDisplayCastInfo implements Parcelable {
    public static final Creator<OplusMirageDisplayCastInfo> CREATOR = new Creator<OplusMirageDisplayCastInfo>() {
        @Override
        public OplusMirageDisplayCastInfo createFromParcel(Parcel in) {
            return new OplusMirageDisplayCastInfo(in);
        }

        @Override
        public OplusMirageDisplayCastInfo[] newArray(int size) {
            return new OplusMirageDisplayCastInfo[size];
        }
    };

    public OplusMirageDisplayCastInfo() {
    }

    private OplusMirageDisplayCastInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
