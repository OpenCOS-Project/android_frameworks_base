package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomInputEventInfo implements Parcelable {
    public static final Creator<OplusZoomInputEventInfo> CREATOR = new Creator<OplusZoomInputEventInfo>() {
        @Override
        public OplusZoomInputEventInfo createFromParcel(Parcel in) {
            return new OplusZoomInputEventInfo(in);
        }

        @Override
        public OplusZoomInputEventInfo[] newArray(int size) {
            return new OplusZoomInputEventInfo[size];
        }
    };

    public OplusZoomInputEventInfo() {
    }

    protected OplusZoomInputEventInfo(Parcel in) {
        boundCallback = (android.os.IBinder) in.readValue(getClass().getClassLoader());
        callPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        evActionFlag = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        point = (android.graphics.Point) in.readValue(getClass().getClassLoader());
        who = (android.os.IBinder) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(boundCallback);
        dest.writeValue(callPkg);
        dest.writeInt(evActionFlag);
        dest.writeValue(extension);
        dest.writeValue(point);
        dest.writeValue(who);
    }

    public android.os.IBinder boundCallback;

    public java.lang.String callPkg;

    public int evActionFlag;

    public android.os.Bundle extension;

    public android.graphics.Point point;

    public android.os.IBinder who;
}
