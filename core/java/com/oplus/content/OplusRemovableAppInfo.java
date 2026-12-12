package com.oplus.content;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusRemovableAppInfo implements Parcelable {
    public static final Creator<OplusRemovableAppInfo> CREATOR = new Creator<OplusRemovableAppInfo>() {
        @Override
        public OplusRemovableAppInfo createFromParcel(Parcel in) {
            return new OplusRemovableAppInfo(in);
        }

        @Override
        public OplusRemovableAppInfo[] newArray(int size) {
            return new OplusRemovableAppInfo[size];
        }
    };

    public OplusRemovableAppInfo() {
    }

    private OplusRemovableAppInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
