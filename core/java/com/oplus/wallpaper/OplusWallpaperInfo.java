package com.oplus.wallpaper;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusWallpaperInfo implements Parcelable {
    public static final Creator<OplusWallpaperInfo> CREATOR = new Creator<OplusWallpaperInfo>() {
        @Override
        public OplusWallpaperInfo createFromParcel(Parcel in) {
            return new OplusWallpaperInfo(in);
        }

        @Override
        public OplusWallpaperInfo[] newArray(int size) {
            return new OplusWallpaperInfo[size];
        }
    };

    public OplusWallpaperInfo() {
    }

    protected OplusWallpaperInfo(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
