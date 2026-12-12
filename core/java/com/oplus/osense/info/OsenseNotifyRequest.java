package com.oplus.osense.info;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OsenseNotifyRequest implements Parcelable {
    public static final Creator<OsenseNotifyRequest> CREATOR =
            new Creator<OsenseNotifyRequest>() {
        @Override
        public OsenseNotifyRequest createFromParcel(Parcel in) {
            return new OsenseNotifyRequest(in);
        }

        @Override
        public OsenseNotifyRequest[] newArray(int size) {
            return new OsenseNotifyRequest[size];
        }
    };

    public OsenseNotifyRequest() {
    }

    private OsenseNotifyRequest(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
