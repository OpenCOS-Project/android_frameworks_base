package com.oplus.globaldrag;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusGlobalDragAndDropRUSConfig implements Parcelable {
    public static final Creator<OplusGlobalDragAndDropRUSConfig> CREATOR = new Creator<OplusGlobalDragAndDropRUSConfig>() {
        @Override
        public OplusGlobalDragAndDropRUSConfig createFromParcel(Parcel in) {
            return new OplusGlobalDragAndDropRUSConfig(in);
        }

        @Override
        public OplusGlobalDragAndDropRUSConfig[] newArray(int size) {
            return new OplusGlobalDragAndDropRUSConfig[size];
        }
    };

    public OplusGlobalDragAndDropRUSConfig() {
    }

    private OplusGlobalDragAndDropRUSConfig(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
