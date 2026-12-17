package com.oplus.zoomwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusZoomControlViewInfo implements Parcelable {
    public static final Creator<OplusZoomControlViewInfo> CREATOR = new Creator<OplusZoomControlViewInfo>() {
        @Override
        public OplusZoomControlViewInfo createFromParcel(Parcel in) {
            return new OplusZoomControlViewInfo(in);
        }

        @Override
        public OplusZoomControlViewInfo[] newArray(int size) {
            return new OplusZoomControlViewInfo[size];
        }
    };

    public OplusZoomControlViewInfo() {
    }

    protected OplusZoomControlViewInfo(Parcel in) {
        cvActionFlag = in.readInt();
        cvRectMap = (java.util.Map) in.readValue(getClass().getClassLoader());
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(cvActionFlag);
        dest.writeValue(cvRectMap);
        dest.writeValue(extension);
    }

    public int cvActionFlag;

    public java.util.Map cvRectMap;

    public android.os.Bundle extension;

    public void clear() {
    }

    public void copyFrom(com.oplus.zoomwindow.OplusZoomControlViewInfo arg0) {
    }

    public boolean isEmpty() {
        return false;
    }
}
