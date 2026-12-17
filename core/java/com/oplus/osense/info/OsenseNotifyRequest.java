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

    protected OsenseNotifyRequest(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public OsenseNotifyRequest(int arg0, int arg1) {
    }

    public OsenseNotifyRequest(int arg0, int arg1, int arg2, int arg3, int arg4, java.lang.String arg5) {
        this.mParam4 = arg5;
    }

    public int getMsgSrc() {
        return mMsgSrc;
    }

    public int getMsgType() {
        return mMsgType;
    }

    public int getParam1() {
        return mParam1;
    }

    public int getParam2() {
        return mParam2;
    }

    public int getParam3() {
        return mParam3;
    }

    public java.lang.String getParam4() {
        return mParam4;
    }

    public void readFromParcel(android.os.Parcel arg0) {
    }

    private int mMsgSrc;

    private int mMsgType;

    private int mParam1;

    private int mParam2;

    private int mParam3;

    private java.lang.String mParam4;
}
