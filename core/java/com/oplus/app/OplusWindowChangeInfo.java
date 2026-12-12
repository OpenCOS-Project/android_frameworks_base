package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusWindowChangeInfo implements Parcelable {
    public static final Creator<OplusWindowChangeInfo> CREATOR = new Creator<OplusWindowChangeInfo>() {
        @Override
        public OplusWindowChangeInfo createFromParcel(Parcel in) {
            return new OplusWindowChangeInfo(in);
        }

        @Override
        public OplusWindowChangeInfo[] newArray(int size) {
            return new OplusWindowChangeInfo[size];
        }
    };

    public OplusWindowChangeInfo() {
    }

    private OplusWindowChangeInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
