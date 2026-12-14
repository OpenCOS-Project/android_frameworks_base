package android.window;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusTransitionExtendedInfo implements Parcelable, ITransitionInfoExt {
    private int[] mAnimStartingPosition = new int[0];
    private int mFlags;
    private boolean mIsLaunchFromSpruce;
    private android.os.IBinder mShellApplyToken;

    public OplusTransitionExtendedInfo() {
    }

    private OplusTransitionExtendedInfo(Parcel in) {
    }

    @Override
    public Object getExtendedInfo() {
        return this;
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
        return mShellApplyToken != null ? mShellApplyToken
                : android.view.SurfaceControl.Transaction.getDefaultApplyToken();
    }

    public void setShellApplyToken(android.os.IBinder token) {
        mShellApplyToken = token;
    }

    public Integer getAbortTransitionOnShellReason() {
        return 0;
    }

    public boolean getMergeSecondTaskAnimation() {
        return false;
    }

    public boolean hasFlag(int flag) {
        return (mFlags & flag) != 0;
    }

    public int getEndFixedRotationForInfo() {
        return android.app.WindowConfiguration.ROTATION_UNDEFINED;
    }

    public int getPromoteTaskWhenKeyguard() {
        return android.app.ActivityTaskManager.INVALID_TASK_ID;
    }

    public int getRequestTransitionTaskId() {
        return android.app.ActivityTaskManager.INVALID_TASK_ID;
    }

    public int getTaskIdStartFromRecents() {
        return 0;
    }

    public int getTransitionLaunchFrom() {
        return 0;
    }

    public int getUserIdTransition() {
        return android.os.UserHandle.myUserId();
    }

    public boolean getAvoidInterceptKeyEventToHome() {
        return false;
    }

    public boolean getIsBalAllow() {
        return false;
    }

    public boolean getIsFromHome() {
        return false;
    }

    public boolean getIsFromKeyguardStartActivity() {
        return false;
    }

    public boolean getIsNeedApplyStartTForEmbedded() {
        return false;
    }

    public boolean getIsTranslucentActivityToHome() {
        return false;
    }

    public boolean getLaunchUnityStart() {
        return false;
    }

    public boolean getTaskNotInRecent() {
        return false;
    }

    public boolean getUseOriginalAnimRes() {
        return false;
    }

    public boolean isAssistScreenShowing() {
        return false;
    }

    public boolean isClickHomeKey() {
        return false;
    }

    public boolean isOplusAnimRes() {
        return false;
    }

    public boolean isStartFromShortcut() {
        return false;
    }

    public boolean isSwipeUpBrowserScreenShowing() {
        return false;
    }

    public boolean lsConvertToTranslucent() {
        return false;
    }

    public int getTransitionContinuousType() {
        return 0;
    }

    public void setTransitionContinuousType(int type) {
    }
}
