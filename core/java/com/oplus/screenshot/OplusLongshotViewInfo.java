package com.oplus.screenshot;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public final class OplusLongshotViewInfo implements Parcelable {
    public static final Creator<OplusLongshotViewInfo> CREATOR =
            new Creator<OplusLongshotViewInfo>() {
        @Override
        public OplusLongshotViewInfo createFromParcel(Parcel in) {
            return new OplusLongshotViewInfo(in);
        }

        @Override
        public OplusLongshotViewInfo[] newArray(int size) {
            return new OplusLongshotViewInfo[size];
        }
    };

    private boolean mIsUnsupported;

    public OplusLongshotViewInfo() {
    }

    public OplusLongshotViewInfo(Parcel in) {
        readFromParcel(in);
    }

    public boolean isUnsupported() {
        return mIsUnsupported;
    }

    public void setUnsupported() {
        mIsUnsupported = true;
    }

    public void reset() {
        mIsUnsupported = false;
    }

    public void readFromParcel(Parcel in) {
        mIsUnsupported = in.readBoolean();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(mIsUnsupported);
    }
}
