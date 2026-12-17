package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppEnterInfo implements Parcelable {
    public static final Creator<OplusAppEnterInfo> CREATOR = new Creator<OplusAppEnterInfo>() {
        @Override
        public OplusAppEnterInfo createFromParcel(Parcel in) {
            return new OplusAppEnterInfo(in);
        }

        @Override
        public OplusAppEnterInfo[] newArray(int size) {
            return new OplusAppEnterInfo[size];
        }
    };

    public OplusAppEnterInfo() {
    }

    protected OplusAppEnterInfo(Parcel in) {
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        firstStart = in.readBoolean();
        intent = (android.content.Intent) in.readValue(getClass().getClassLoader());
        launchedFromPackage = (java.lang.String) in.readValue(getClass().getClassLoader());
        multiApp = in.readBoolean();
        targetName = (java.lang.String) in.readValue(getClass().getClassLoader());
        windowMode = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(extension);
        dest.writeBoolean(firstStart);
        dest.writeValue(intent);
        dest.writeValue(launchedFromPackage);
        dest.writeBoolean(multiApp);
        dest.writeValue(targetName);
        dest.writeInt(windowMode);
    }

    public static final int SWITCH_TYPE_ACTIVITY = 1;

    public static final int SWITCH_TYPE_APP = 2;

    public android.os.Bundle extension;

    public boolean firstStart;

    public android.content.Intent intent;

    public java.lang.String launchedFromPackage;

    public boolean multiApp;

    public java.lang.String targetName;

    public int windowMode;
}
