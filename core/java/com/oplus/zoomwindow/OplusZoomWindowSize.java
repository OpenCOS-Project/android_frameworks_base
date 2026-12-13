package com.oplus.zoomwindow;

/** @hide */
public class OplusZoomWindowSize implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new android.os.Parcelable.Creator() {
        public Object createFromParcel(android.os.Parcel in) {
            return null;
        }

        public Object[] newArray(int size) {
            return new Object[size];
        }
    };

    private int mLandScapeHeight;

    private int mLandScapeWidth;

    private int mPortraitHeight;

    private int mPortraitWidth;

    public OplusZoomWindowSize() {
    }

    protected OplusZoomWindowSize(android.os.Parcel arg0) {
    }

    public int describeContents() {
        return 0;
    }

    public int getLandScapeHeight() {
        return mLandScapeHeight;
    }

    public int getLandScapeWidth() {
        return mLandScapeWidth;
    }

    public int getPortraitHeight() {
        return mPortraitHeight;
    }

    public int getPortraitWidth() {
        return mPortraitWidth;
    }

    public void setZoomWindowLandScapeWidth(int arg0) {
    }

    public void setZoomWindowPortraitHeight(int arg0) {
    }

    public void setZoomWindowPortraitWidth(int arg0) {
    }

    public void setZoomWindowSize(int arg0, int arg1, int arg2, int arg3) {
    }

    public void setZoomWindowlandScapeHeight(int arg0) {
    }

    public java.lang.String toString() {
        return "";
    }

    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
