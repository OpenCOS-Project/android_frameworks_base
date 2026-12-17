package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusScreenShotOptions implements Parcelable {
    public static final Creator<OplusScreenShotOptions> CREATOR = new Creator<OplusScreenShotOptions>() {
        @Override
        public OplusScreenShotOptions createFromParcel(Parcel in) {
            return new OplusScreenShotOptions(in);
        }

        @Override
        public OplusScreenShotOptions[] newArray(int size) {
            return new OplusScreenShotOptions[size];
        }
    };

    public OplusScreenShotOptions() {
    }

    protected OplusScreenShotOptions(Parcel in) {
        mDisplayId = in.readInt();
        mExcludeLayers = (android.view.SurfaceControl[]) in.readValue(getClass().getClassLoader());
        mExcludeWindows = (android.os.IBinder[]) in.readValue(getClass().getClassLoader());
        mFullDisplay = in.readBoolean();
        mLayer = (android.view.SurfaceControl) in.readValue(getClass().getClassLoader());
        mScaleIndex = in.readFloat();
        mSourceCrop = (android.graphics.Rect) in.readValue(getClass().getClassLoader());
        mTasks = (int[]) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(mDisplayId);
        dest.writeValue(mExcludeLayers);
        dest.writeValue(mExcludeWindows);
        dest.writeBoolean(mFullDisplay);
        dest.writeValue(mLayer);
        dest.writeFloat(mScaleIndex);
        dest.writeValue(mSourceCrop);
        dest.writeValue(mTasks);
    }

    public int mDisplayId;

    public android.view.SurfaceControl[] mExcludeLayers;

    public android.os.IBinder[] mExcludeWindows;

    public boolean mFullDisplay;

    public android.view.SurfaceControl mLayer;

    public float mScaleIndex;

    public android.graphics.Rect mSourceCrop;

    public int[] mTasks;

    public OplusScreenShotOptions(com.oplus.app.OplusScreenShotOptions arg0) {
        this.mDisplayId = arg0.mDisplayId;
        this.mExcludeLayers = arg0.mExcludeLayers;
        this.mExcludeWindows = arg0.mExcludeWindows;
        this.mFullDisplay = arg0.mFullDisplay;
        this.mLayer = arg0.mLayer;
        this.mScaleIndex = arg0.mScaleIndex;
        this.mSourceCrop = arg0.mSourceCrop;
        this.mTasks = arg0.mTasks;
    }
}
