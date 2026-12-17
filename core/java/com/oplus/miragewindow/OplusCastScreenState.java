package com.oplus.miragewindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusCastScreenState implements Parcelable {
    public static final Creator<OplusCastScreenState> CREATOR = new Creator<OplusCastScreenState>() {
        @Override
        public OplusCastScreenState createFromParcel(Parcel in) {
            return new OplusCastScreenState(in);
        }

        @Override
        public OplusCastScreenState[] newArray(int size) {
            return new OplusCastScreenState[size];
        }
    };

    public OplusCastScreenState() {
    }

    protected OplusCastScreenState(Parcel in) {
        castName = (java.lang.String) in.readValue(getClass().getClassLoader());
        castState = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(castName);
        dest.writeInt(castState);
        dest.writeValue(extension);
    }

    public static final int FINISHED = 3;

    public static final int INITIALIZING = 1;

    public static final int RUNNING = 2;

    public java.lang.String castName;

    public int castState;

    public android.os.Bundle extension;
}
