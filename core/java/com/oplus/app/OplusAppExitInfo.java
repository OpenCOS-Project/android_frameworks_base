package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppExitInfo implements Parcelable {
    public static final Creator<OplusAppExitInfo> CREATOR = new Creator<OplusAppExitInfo>() {
        @Override
        public OplusAppExitInfo createFromParcel(Parcel in) {
            return new OplusAppExitInfo(in);
        }

        @Override
        public OplusAppExitInfo[] newArray(int size) {
            return new OplusAppExitInfo[size];
        }
    };

    public OplusAppExitInfo() {
    }

    protected OplusAppExitInfo(Parcel in) {
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        hasResumingActivity = in.readBoolean();
        isResumingFirstStart = in.readBoolean();
        isResumingMultiApp = in.readBoolean();
        resumingActivityName = (java.lang.String) in.readValue(getClass().getClassLoader());
        resumingPackageName = (java.lang.String) in.readValue(getClass().getClassLoader());
        resumingWindowMode = in.readInt();
        targetName = (java.lang.String) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(extension);
        dest.writeBoolean(hasResumingActivity);
        dest.writeBoolean(isResumingFirstStart);
        dest.writeBoolean(isResumingMultiApp);
        dest.writeValue(resumingActivityName);
        dest.writeValue(resumingPackageName);
        dest.writeInt(resumingWindowMode);
        dest.writeValue(targetName);
    }

    public static final int APP_SWITCH_VERSION = 1;

    public static final int SWITCH_TYPE_ACTIVITY = 1;

    public static final int SWITCH_TYPE_APP = 2;

    public android.os.Bundle extension;

    public boolean hasResumingActivity;

    public boolean isResumingFirstStart;

    public boolean isResumingMultiApp;

    public java.lang.String resumingActivityName;

    public java.lang.String resumingPackageName;

    public int resumingWindowMode;

    public java.lang.String targetName;
}
