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

    protected OplusWindowChangeInfo(Parcel in) {
        mActivityList = (java.util.ArrayList) in.readValue(getClass().getClassLoader());
        mExtentsion = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        mTaskInfoList = (java.util.ArrayList) in.readValue(getClass().getClassLoader());
        mWindowList = (java.util.ArrayList) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(mActivityList);
        dest.writeValue(mExtentsion);
        dest.writeValue(mTaskInfoList);
        dest.writeValue(mWindowList);
    }

    public java.util.ArrayList mActivityList;

    public android.os.Bundle mExtentsion;

    public java.util.ArrayList mTaskInfoList;

    public java.util.ArrayList mWindowList;
}
