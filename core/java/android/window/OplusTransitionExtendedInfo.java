package android.window;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusTransitionExtendedInfo implements Parcelable {
    private int[] mAnimStartingPosition = new int[0];
    private int mFlags;
    private boolean mIsLaunchFromSpruce;

    public OplusTransitionExtendedInfo() {
    }

    private OplusTransitionExtendedInfo(Parcel in) {
    }

    public int[] getAnimStartingPosition() {
        return mAnimStartingPosition;
    }

    public int getFlags() {
        return mFlags;
    }

    public boolean getIsLaunchFromSpruce() {
        return mIsLaunchFromSpruce;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public static final Creator<OplusTransitionExtendedInfo> CREATOR =
            new Creator<OplusTransitionExtendedInfo>() {
                @Override
                public OplusTransitionExtendedInfo createFromParcel(Parcel in) {
                    return new OplusTransitionExtendedInfo(in);
                }

                @Override
                public OplusTransitionExtendedInfo[] newArray(int size) {
                    return new OplusTransitionExtendedInfo[size];
                }
            };

    public android.os.IBinder getShellApplyToken() {
        return android.view.SurfaceControl.Transaction.getDefaultApplyToken();
    }

    public Integer getAbortTransitionOnShellReason() {
        return 0;
    }

    public int getTransitionContinuousType() {
        return 0;
    }

    public void setTransitionContinuousType(int type) {
    }
}
