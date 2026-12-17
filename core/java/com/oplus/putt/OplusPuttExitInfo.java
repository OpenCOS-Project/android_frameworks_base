package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusPuttExitInfo implements Parcelable {
    public static final Creator<OplusPuttExitInfo> CREATOR = new Creator<OplusPuttExitInfo>() {
        @Override
        public OplusPuttExitInfo createFromParcel(Parcel in) {
            return new OplusPuttExitInfo(in);
        }

        @Override
        public OplusPuttExitInfo[] newArray(int size) {
            return new OplusPuttExitInfo[size];
        }
    };

    public OplusPuttExitInfo() {
    }

    protected OplusPuttExitInfo(Parcel in) {
        action = in.readInt();
        cpnName = (java.lang.String) in.readValue(getClass().getClassLoader());
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        puttDisplayId = in.readInt();
        puttHash = (java.lang.String) in.readValue(getClass().getClassLoader());
        puttPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        returnToForeground = in.readBoolean();
        taskId = in.readInt();
        type = in.readInt();
        userId = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(action);
        dest.writeValue(cpnName);
        dest.writeValue(extension);
        dest.writeInt(puttDisplayId);
        dest.writeValue(puttHash);
        dest.writeValue(puttPkg);
        dest.writeBoolean(returnToForeground);
        dest.writeInt(taskId);
        dest.writeInt(type);
        dest.writeInt(userId);
    }

    public int action;

    public int c;

    public java.lang.String cpnName;

    public android.os.Bundle extension;

    public int puttDisplayId;

    public java.lang.String puttHash;

    public java.lang.String puttPkg;

    public boolean returnToForeground;

    public int taskId;

    public int type;

    public int userId;

    public OplusPuttExitInfo(com.oplus.putt.OplusPuttExitInfo arg0) {
        this.action = arg0.action;
        this.c = arg0.c;
        this.cpnName = arg0.cpnName;
        this.extension = arg0.extension;
        this.puttDisplayId = arg0.puttDisplayId;
        this.puttHash = arg0.puttHash;
        this.puttPkg = arg0.puttPkg;
        this.returnToForeground = arg0.returnToForeground;
        this.taskId = arg0.taskId;
        this.type = arg0.type;
        this.userId = arg0.userId;
    }
}
