package com.oplus.zoomwindow;

/** @hide */
public class OplusZoomWindowRegion implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new android.os.Parcelable.Creator() {
        public Object createFromParcel(android.os.Parcel in) {
            return null;
        }

        public Object[] newArray(int size) {
            return new Object[size];
        }
    };

    private java.util.List mRectList;

    public OplusZoomWindowRegion() {
    }

    public OplusZoomWindowRegion(android.os.Parcel arg0) {
    }

    public int describeContents() {
        return 0;
    }

    public java.util.List getRectList() {
        return mRectList;
    }

    public android.graphics.Region getRegion() {
        return null;
    }

    public java.lang.String toString() {
        return "";
    }

    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
