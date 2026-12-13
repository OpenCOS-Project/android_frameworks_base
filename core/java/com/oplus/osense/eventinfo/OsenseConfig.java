package com.oplus.osense.eventinfo;

/** @hide */
public class OsenseConfig implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new android.os.Parcelable.Creator() {
        public Object createFromParcel(android.os.Parcel in) {
            return null;
        }

        public Object[] newArray(int size) {
            return new Object[size];
        }
    };

    private static final java.lang.String TAG = "OsenseConfig";

    private int mEventType;

    private android.os.Bundle mExtra;

    public OsenseConfig(int arg0, android.os.Bundle arg1) {
        this.mEventType = arg0;
        this.mExtra = arg1;
    }

    public OsenseConfig(android.os.Parcel arg0) {
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        return false;
    }

    public int getEventType() {
        return mEventType;
    }

    public android.os.Bundle getExtra() {
        return mExtra;
    }

    public int hashCode() {
        return 0;
    }

    public java.lang.String toString() {
        return "";
    }

    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
