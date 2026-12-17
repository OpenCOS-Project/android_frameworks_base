package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppearanceRegion implements Parcelable {
    public static final Creator<OplusAppearanceRegion> CREATOR = new Creator<OplusAppearanceRegion>() {
        @Override
        public OplusAppearanceRegion createFromParcel(Parcel in) {
            return new OplusAppearanceRegion(in);
        }

        @Override
        public OplusAppearanceRegion[] newArray(int size) {
            return new OplusAppearanceRegion[size];
        }
    };

    public OplusAppearanceRegion() {
    }

    protected OplusAppearanceRegion(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
