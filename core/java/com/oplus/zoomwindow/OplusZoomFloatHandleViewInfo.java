package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomFloatHandleViewInfo implements Parcelable {
    public static final Creator<OplusZoomFloatHandleViewInfo> CREATOR = new Creator<OplusZoomFloatHandleViewInfo>() {
        @Override
        public OplusZoomFloatHandleViewInfo createFromParcel(Parcel in) {
            return new OplusZoomFloatHandleViewInfo(in);
        }

        @Override
        public OplusZoomFloatHandleViewInfo[] newArray(int size) {
            return new OplusZoomFloatHandleViewInfo[size];
        }
    };

    public OplusZoomFloatHandleViewInfo() {
    }

    protected OplusZoomFloatHandleViewInfo(Parcel in) {
        actionFlag = in.readInt();
        cpnName = (java.lang.String) in.readValue(getClass().getClassLoader());
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        floatHandleState = in.readInt();
        iConRect = (android.graphics.Rect) in.readValue(getClass().getClassLoader());
        lockPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        lockUserId = in.readInt();
        scaleLeftY = in.readFloat();
        scaleRightY = in.readFloat();
        side = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(actionFlag);
        dest.writeValue(cpnName);
        dest.writeValue(extension);
        dest.writeInt(floatHandleState);
        dest.writeValue(iConRect);
        dest.writeValue(lockPkg);
        dest.writeInt(lockUserId);
        dest.writeFloat(scaleLeftY);
        dest.writeFloat(scaleRightY);
        dest.writeInt(side);
    }

    public int actionFlag;

    public java.lang.String cpnName;

    public android.os.Bundle extension;

    public int floatHandleState;

    public android.graphics.Rect iConRect;

    public java.lang.String lockPkg;

    public int lockUserId;

    public float scaleLeftY;

    public float scaleRightY;

    public int side;

    public OplusZoomFloatHandleViewInfo(com.oplus.zoomwindow.OplusZoomFloatHandleViewInfo arg0) {
        this.actionFlag = arg0.actionFlag;
        this.cpnName = arg0.cpnName;
        this.extension = arg0.extension;
        this.floatHandleState = arg0.floatHandleState;
        this.iConRect = arg0.iConRect;
        this.lockPkg = arg0.lockPkg;
        this.lockUserId = arg0.lockUserId;
        this.scaleLeftY = arg0.scaleLeftY;
        this.scaleRightY = arg0.scaleRightY;
        this.side = arg0.side;
    }
}
