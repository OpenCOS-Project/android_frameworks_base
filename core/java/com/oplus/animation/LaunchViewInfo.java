package com.oplus.animation;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class LaunchViewInfo implements Parcelable {
    public static final Creator<LaunchViewInfo> CREATOR = new Creator<LaunchViewInfo>() {
        @Override
        public LaunchViewInfo createFromParcel(Parcel in) {
            return new LaunchViewInfo(in);
        }

        @Override
        public LaunchViewInfo[] newArray(int size) {
            return new LaunchViewInfo[size];
        }
    };

    public LaunchViewInfo() {
    }

    protected LaunchViewInfo(Parcel in) {
        mLaunchPackage = (java.lang.String) in.readValue(getClass().getClassLoader());
        mViewLocation = (android.graphics.Point) in.readValue(getClass().getClassLoader());
        mViewSurface = (android.view.SurfaceControl) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(mLaunchPackage);
        dest.writeValue(mViewLocation);
        dest.writeValue(mViewSurface);
    }

    public java.lang.String mLaunchPackage;

    public android.graphics.Point mViewLocation;

    public android.view.SurfaceControl mViewSurface;

    public LaunchViewInfo(android.view.SurfaceControl arg0, android.graphics.Point arg1, java.lang.String arg2) {
        this.mViewSurface = arg0;
        this.mViewLocation = arg1;
        this.mLaunchPackage = arg2;
    }
}
