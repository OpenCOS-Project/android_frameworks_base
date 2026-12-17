package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusPuttEnterInfo implements Parcelable {
    public static final Creator<OplusPuttEnterInfo> CREATOR = new Creator<OplusPuttEnterInfo>() {
        @Override
        public OplusPuttEnterInfo createFromParcel(Parcel in) {
            return new OplusPuttEnterInfo(in);
        }

        @Override
        public OplusPuttEnterInfo[] newArray(int size) {
            return new OplusPuttEnterInfo[size];
        }
    };

    public OplusPuttEnterInfo() {
    }

    protected OplusPuttEnterInfo(Parcel in) {
        cpnName = (java.lang.String) in.readValue(getClass().getClassLoader());
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        intent = (android.content.Intent) in.readValue(getClass().getClassLoader());
        launchTime = in.readLong();
        mEnterAction = in.readInt();
        puttDisplayId = in.readInt();
        puttHash = (java.lang.String) in.readValue(getClass().getClassLoader());
        puttPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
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
        dest.writeValue(cpnName);
        dest.writeValue(extension);
        dest.writeValue(intent);
        dest.writeLong(launchTime);
        dest.writeInt(mEnterAction);
        dest.writeInt(puttDisplayId);
        dest.writeValue(puttHash);
        dest.writeValue(puttPkg);
        dest.writeInt(taskId);
        dest.writeInt(type);
        dest.writeInt(userId);
    }

    public int c;

    public java.lang.String cpnName;

    public android.os.Bundle extension;

    public android.content.Intent intent;

    public long launchTime;

    public int mEnterAction;

    public int puttDisplayId;

    public java.lang.String puttHash;

    public java.lang.String puttPkg;

    public int taskId;

    public int type;

    public int userId;

    public OplusPuttEnterInfo(com.oplus.putt.OplusPuttEnterInfo arg0) {
        this.c = arg0.c;
        this.cpnName = arg0.cpnName;
        this.extension = arg0.extension;
        this.intent = arg0.intent;
        this.launchTime = arg0.launchTime;
        this.mEnterAction = arg0.mEnterAction;
        this.puttDisplayId = arg0.puttDisplayId;
        this.puttHash = arg0.puttHash;
        this.puttPkg = arg0.puttPkg;
        this.taskId = arg0.taskId;
        this.type = arg0.type;
        this.userId = arg0.userId;
    }
}
