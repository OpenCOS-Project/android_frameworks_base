package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusWindowChangeRegisterParam implements Parcelable {
    public static final Creator<OplusWindowChangeRegisterParam> CREATOR = new Creator<OplusWindowChangeRegisterParam>() {
        @Override
        public OplusWindowChangeRegisterParam createFromParcel(Parcel in) {
            return new OplusWindowChangeRegisterParam(in);
        }

        @Override
        public OplusWindowChangeRegisterParam[] newArray(int size) {
            return new OplusWindowChangeRegisterParam[size];
        }
    };

    public OplusWindowChangeRegisterParam() {
    }

    protected OplusWindowChangeRegisterParam(Parcel in) {
        mActivityList = (java.util.ArrayList) in.readValue(getClass().getClassLoader());
        mTaskList = (java.util.ArrayList) in.readValue(getClass().getClassLoader());
        mType = in.readInt();
        mWindowList = (java.util.ArrayList) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(mActivityList);
        dest.writeValue(mTaskList);
        dest.writeInt(mType);
        dest.writeValue(mWindowList);
    }

    public static final int FLAG_TYPE_ACTIVITY = 2;

    public static final int FLAG_TYPE_TASK = 4;

    public static final int FLAG_TYPE_WINDOW = 1;

    public java.util.ArrayList mActivityList;

    public java.util.ArrayList mTaskList;

    public int mType;

    public java.util.ArrayList mWindowList;
}
