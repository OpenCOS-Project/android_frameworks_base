package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomTaskInfo implements Parcelable {
    public static final Creator<OplusZoomTaskInfo> CREATOR = new Creator<OplusZoomTaskInfo>() {
        @Override
        public OplusZoomTaskInfo createFromParcel(Parcel in) {
            return new OplusZoomTaskInfo(in);
        }

        @Override
        public OplusZoomTaskInfo[] newArray(int size) {
            return new OplusZoomTaskInfo[size];
        }
    };

    public OplusZoomTaskInfo() {
    }

    protected OplusZoomTaskInfo(Parcel in) {
        callPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        landScape = in.readBoolean();
        launchFrom = in.readInt();
        pkgName = (java.lang.String) in.readValue(getClass().getClassLoader());
        rotation = in.readInt();
        scale = in.readFloat();
        scaleRect = (android.graphics.Rect) in.readValue(getClass().getClassLoader());
        state = in.readInt();
        taskId = in.readInt();
        token = (android.window.WindowContainerToken) in.readValue(getClass().getClassLoader());
        topChildTaskId = in.readInt();
        userId = in.readInt();
        windowCrop = (android.graphics.Rect) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(callPkg);
        dest.writeValue(extension);
        dest.writeBoolean(landScape);
        dest.writeInt(launchFrom);
        dest.writeValue(pkgName);
        dest.writeInt(rotation);
        dest.writeFloat(scale);
        dest.writeValue(scaleRect);
        dest.writeInt(state);
        dest.writeInt(taskId);
        dest.writeValue(token);
        dest.writeInt(topChildTaskId);
        dest.writeInt(userId);
        dest.writeValue(windowCrop);
    }

    public boolean A;

    public int B;

    public android.os.Bundle C;

    public android.window.WindowContainerToken c;

    public java.lang.String callPkg;

    public android.os.Bundle extension;

    public boolean landScape;

    public int launchFrom;

    public java.lang.String pkgName;

    public int q;

    public int r;

    public int rotation;

    public int s;

    public float scale;

    public android.graphics.Rect scaleRect;

    public int state;

    public java.lang.String t;

    public int taskId;

    public android.window.WindowContainerToken token;

    public int topChildTaskId;

    public java.lang.String u;

    public int userId;

    public int v;

    public int w;

    public android.graphics.Rect windowCrop;

    public android.graphics.Rect x;

    public float y;

    public android.graphics.Rect z;

    public OplusZoomTaskInfo(com.oplus.zoomwindow.OplusZoomTaskInfo arg0) {
        this.A = arg0.A;
        this.B = arg0.B;
        this.C = arg0.C;
        this.c = arg0.c;
        this.callPkg = arg0.callPkg;
        this.extension = arg0.extension;
        this.landScape = arg0.landScape;
        this.launchFrom = arg0.launchFrom;
        this.pkgName = arg0.pkgName;
        this.q = arg0.q;
        this.r = arg0.r;
        this.rotation = arg0.rotation;
        this.s = arg0.s;
        this.scale = arg0.scale;
        this.scaleRect = arg0.scaleRect;
        this.state = arg0.state;
        this.t = arg0.t;
        this.taskId = arg0.taskId;
        this.token = arg0.token;
        this.topChildTaskId = arg0.topChildTaskId;
        this.u = arg0.u;
        this.userId = arg0.userId;
        this.v = arg0.v;
        this.w = arg0.w;
        this.windowCrop = arg0.windowCrop;
        this.x = arg0.x;
        this.y = arg0.y;
        this.z = arg0.z;
    }

    public void copy(com.oplus.zoomwindow.OplusZoomTaskInfo arg0) {
    }
}
