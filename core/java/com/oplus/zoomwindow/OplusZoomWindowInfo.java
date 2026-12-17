package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomWindowInfo implements Parcelable {
    public static final Creator<OplusZoomWindowInfo> CREATOR = new Creator<OplusZoomWindowInfo>() {
        @Override
        public OplusZoomWindowInfo createFromParcel(Parcel in) {
            return new OplusZoomWindowInfo(in);
        }

        @Override
        public OplusZoomWindowInfo[] newArray(int size) {
            return new OplusZoomWindowInfo[size];
        }
    };

    public OplusZoomWindowInfo() {
    }

    protected OplusZoomWindowInfo(Parcel in) {
        cpnName = (java.lang.String) in.readValue(getClass().getClassLoader());
        cvActionFlag = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        inputMethodType = in.readInt();
        inputShow = in.readBoolean();
        lastExitMethod = in.readInt();
        leftScaleOfFloatHandleCenter = in.readFloat();
        lockPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        lockUserId = in.readInt();
        rightScaleOfFloatHandleCenter = in.readFloat();
        rotation = in.readInt();
        scale = in.readFloat();
        sideOfFloatHandle = in.readInt();
        systemRotation = in.readInt();
        windowShown = in.readBoolean();
        windowType = in.readInt();
        zoomPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        zoomRect = (android.graphics.Rect) in.readValue(getClass().getClassLoader());
        zoomUserId = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(cpnName);
        dest.writeInt(cvActionFlag);
        dest.writeValue(extension);
        dest.writeInt(inputMethodType);
        dest.writeBoolean(inputShow);
        dest.writeInt(lastExitMethod);
        dest.writeFloat(leftScaleOfFloatHandleCenter);
        dest.writeValue(lockPkg);
        dest.writeInt(lockUserId);
        dest.writeFloat(rightScaleOfFloatHandleCenter);
        dest.writeInt(rotation);
        dest.writeFloat(scale);
        dest.writeInt(sideOfFloatHandle);
        dest.writeInt(systemRotation);
        dest.writeBoolean(windowShown);
        dest.writeInt(windowType);
        dest.writeValue(zoomPkg);
        dest.writeValue(zoomRect);
        dest.writeInt(zoomUserId);
    }

    public java.lang.String cpnName;

    public int cvActionFlag;

    public android.os.Bundle extension;

    public int inputMethodType;

    public boolean inputShow;

    public int lastExitMethod;

    public float leftScaleOfFloatHandleCenter;

    public java.lang.String lockPkg;

    public int lockUserId;

    public float rightScaleOfFloatHandleCenter;

    public int rotation;

    public float scale;

    public int sideOfFloatHandle;

    public int systemRotation;

    public boolean windowShown;

    public int windowType;

    public java.lang.String zoomPkg;

    public android.graphics.Rect zoomRect;

    public int zoomUserId;

    public OplusZoomWindowInfo(com.oplus.zoomwindow.OplusZoomWindowInfo arg0) {
        this.cpnName = arg0.cpnName;
        this.cvActionFlag = arg0.cvActionFlag;
        this.extension = arg0.extension;
        this.inputMethodType = arg0.inputMethodType;
        this.inputShow = arg0.inputShow;
        this.lastExitMethod = arg0.lastExitMethod;
        this.leftScaleOfFloatHandleCenter = arg0.leftScaleOfFloatHandleCenter;
        this.lockPkg = arg0.lockPkg;
        this.lockUserId = arg0.lockUserId;
        this.rightScaleOfFloatHandleCenter = arg0.rightScaleOfFloatHandleCenter;
        this.rotation = arg0.rotation;
        this.scale = arg0.scale;
        this.sideOfFloatHandle = arg0.sideOfFloatHandle;
        this.systemRotation = arg0.systemRotation;
        this.windowShown = arg0.windowShown;
        this.windowType = arg0.windowType;
        this.zoomPkg = arg0.zoomPkg;
        this.zoomRect = arg0.zoomRect;
        this.zoomUserId = arg0.zoomUserId;
    }
}
