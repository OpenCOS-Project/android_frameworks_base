package com.oplus.osense.eventinfo;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OsenseEventResult implements Parcelable {
    public static final Creator<OsenseEventResult> CREATOR =
            new Creator<OsenseEventResult>() {
        @Override
        public OsenseEventResult createFromParcel(Parcel in) {
            return new OsenseEventResult(in);
        }

        @Override
        public OsenseEventResult[] newArray(int size) {
            return new OsenseEventResult[size];
        }
    };

    public OsenseEventResult() {
    }

    private OsenseEventResult(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
