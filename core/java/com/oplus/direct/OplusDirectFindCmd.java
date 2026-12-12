package com.oplus.direct;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusDirectFindCmd implements Parcelable {
    public static final Creator<OplusDirectFindCmd> CREATOR = new Creator<OplusDirectFindCmd>() {
        @Override
        public OplusDirectFindCmd createFromParcel(Parcel in) {
            return new OplusDirectFindCmd(in);
        }

        @Override
        public OplusDirectFindCmd[] newArray(int size) {
            return new OplusDirectFindCmd[size];
        }
    };

    public OplusDirectFindCmd() {
    }

    private OplusDirectFindCmd(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
