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

    protected OsenseEventResult(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public OsenseEventResult(int arg0, int arg1, android.os.Bundle arg2) {
        this.mExtraData = arg2;
    }

    public int getEventStateType() {
        return mEventStateType;
    }

    public int getEventType() {
        return mEventType;
    }

    public android.os.Bundle getExtraData() {
        return mExtraData;
    }

    private int mEventStateType;

    private int mEventType;

    private android.os.Bundle mExtraData;
}
