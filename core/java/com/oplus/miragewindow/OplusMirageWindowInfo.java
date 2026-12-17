package com.oplus.miragewindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMirageWindowInfo implements Parcelable {
    public static final Creator<OplusMirageWindowInfo> CREATOR = new Creator<OplusMirageWindowInfo>() {
        @Override
        public OplusMirageWindowInfo createFromParcel(Parcel in) {
            return new OplusMirageWindowInfo(in);
        }

        @Override
        public OplusMirageWindowInfo[] newArray(int size) {
            return new OplusMirageWindowInfo[size];
        }
    };

    public OplusMirageWindowInfo() {
    }

    protected OplusMirageWindowInfo(Parcel in) {
        castFlag = in.readInt();
        castMode = in.readInt();
        cpnName = (android.content.ComponentName) in.readValue(getClass().getClassLoader());
        displayId = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        flag = in.readInt();
        height = in.readInt();
        pkgName = (java.lang.String) in.readValue(getClass().getClassLoader());
        stackId = in.readInt();
        taskId = in.readInt();
        width = in.readInt();
        windowShown = in.readBoolean();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(castFlag);
        dest.writeInt(castMode);
        dest.writeValue(cpnName);
        dest.writeInt(displayId);
        dest.writeValue(extension);
        dest.writeInt(flag);
        dest.writeInt(height);
        dest.writeValue(pkgName);
        dest.writeInt(stackId);
        dest.writeInt(taskId);
        dest.writeInt(width);
        dest.writeBoolean(windowShown);
    }

    public int castFlag;

    public int castMode;

    public android.content.ComponentName cpnName;

    public int displayId;

    public android.os.Bundle extension;

    public int flag;

    public int height;

    public java.lang.String pkgName;

    public int stackId;

    public int taskId;

    public int width;

    public boolean windowShown;
}
