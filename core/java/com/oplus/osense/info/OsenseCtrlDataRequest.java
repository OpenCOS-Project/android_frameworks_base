package com.oplus.osense.info;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OsenseCtrlDataRequest implements Parcelable {
    public static final Creator<OsenseCtrlDataRequest> CREATOR =
            new Creator<OsenseCtrlDataRequest>() {
        @Override
        public OsenseCtrlDataRequest createFromParcel(Parcel in) {
            return new OsenseCtrlDataRequest(in);
        }

        @Override
        public OsenseCtrlDataRequest[] newArray(int size) {
            return new OsenseCtrlDataRequest[size];
        }
    };

    public OsenseCtrlDataRequest() {
    }

    private OsenseCtrlDataRequest(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
