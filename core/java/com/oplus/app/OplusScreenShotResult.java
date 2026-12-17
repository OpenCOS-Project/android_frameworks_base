package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusScreenShotResult implements Parcelable {
    public static final Creator<OplusScreenShotResult> CREATOR = new Creator<OplusScreenShotResult>() {
        @Override
        public OplusScreenShotResult createFromParcel(Parcel in) {
            return new OplusScreenShotResult(in);
        }

        @Override
        public OplusScreenShotResult[] newArray(int size) {
            return new OplusScreenShotResult[size];
        }
    };

    public OplusScreenShotResult() {
    }

    protected OplusScreenShotResult(Parcel in) {
        mColorSpaceNamed = in.readInt();
        mContainsSecureLayers = in.readBoolean();
        mHardwareBuffer = (android.hardware.HardwareBuffer) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(mColorSpaceNamed);
        dest.writeBoolean(mContainsSecureLayers);
        dest.writeValue(mHardwareBuffer);
    }

    public int mColorSpaceNamed;

    public boolean mContainsSecureLayers;

    public android.hardware.HardwareBuffer mHardwareBuffer;

    public OplusScreenShotResult(com.oplus.app.OplusScreenShotResult arg0) {
        this.mColorSpaceNamed = arg0.mColorSpaceNamed;
        this.mContainsSecureLayers = arg0.mContainsSecureLayers;
        this.mHardwareBuffer = arg0.mHardwareBuffer;
    }
}
