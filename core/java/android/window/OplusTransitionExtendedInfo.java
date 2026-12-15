package android.window;

import android.os.Parcel;
import android.os.Parcelable;

@android.annotation.Hide
public class OplusTransitionExtendedInfo implements Parcelable, ITransitionInfoExt {
    private int[] mAnimStartingPosition = new int[0];
    private int mFlags;
    private boolean mGlobalSearchPageSwitch;
    private boolean mHasCloseWallpaperRemoved;
    private boolean mIsLaunchFromSpruce;
    private boolean mKeepBgForContinuous;
    private int mMergeSecondTaskId = android.app.ActivityTaskManager.INVALID_TASK_ID;
    private boolean mPreemptedByRecents;
    private android.os.IBinder mShellApplyToken;
    private boolean mSwipeUpBrowserScreenShowing;
    private int mTransitionContinuousType;
    private WindowContainerTransaction mWct;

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
        return mSwipeUpBrowserScreenShowing;
    }

    public void setSwipeUpBrowserScreenShowing(boolean showing) {
        mSwipeUpBrowserScreenShowing = showing;
    }

    public boolean lsConvertToTranslucent() {
        return false;
    }

    public int getTransitionContinuousType() {
        return mTransitionContinuousType;
    }

    public void setTransitionContinuousType(int type) {
        mTransitionContinuousType = type;
    }

    public WindowContainerTransaction getWCT() {
        return mWct;
    }

    public void setWCT(WindowContainerTransaction wct) {
        mWct = wct;
    }

    public int getMergeSecondTaskId() {
        return mMergeSecondTaskId;
    }

    public void setMergeSecondTaskId(int taskId) {
        mMergeSecondTaskId = taskId;
    }

    public boolean getHasCloseWallpaperRemoved() {
        return mHasCloseWallpaperRemoved;
    }

    public void setHasCloseWallpaperRemoved(boolean removed) {
        mHasCloseWallpaperRemoved = removed;
    }

    public boolean isPreemptedByRecents() {
        return mPreemptedByRecents;
    }

    public void setPreemptedByRecents(boolean preempted) {
        mPreemptedByRecents = preempted;
    }

    public boolean needKeepBgForContinuous() {
        return mKeepBgForContinuous;
    }

    public void keepBgForContinuous(boolean keep) {
        mKeepBgForContinuous = keep;
    }

    public boolean isGlobalSearchPageSwitch() {
        return mGlobalSearchPageSwitch;
    }

    public void setGlobalSearchPageSwitch(boolean switching) {
        mGlobalSearchPageSwitch = switching;
    }

    public int getPreReadyActivityRotation() {
        return android.app.WindowConfiguration.ROTATION_UNDEFINED;
    }

    public int getRemovedTaskId() {
        return android.app.ActivityTaskManager.INVALID_TASK_ID;
    }

    public int getRootLeashLayer(int index) {
        return -1;
    }

    public int getRootLayerZOrder(int displayId) {
        return 0;
    }

    public int getExitingMiniTaskId() {
        return android.app.ActivityTaskManager.INVALID_TASK_ID;
    }

    public int getFlexibleSeamlessRotationAnim() {
        return 0;
    }

    public int getFoldChangeType() {
        return -1;
    }

    public boolean getCanUseSpringSlideAnim() {
        return false;
    }

    public boolean getInPreReady() {
        return false;
    }

    public boolean getIsAvoidDelegateToRemote() {
        return false;
    }

    public boolean getIsLaunchFromDrive() {
        return false;
    }

    public boolean getIsOpeningStkDialogActivity() {
        return false;
    }

    public boolean getLaunchFromAssistantByDefault() {
        return false;
    }

    public boolean getNeedCanvasExitAnim() {
        return false;
    }

    public boolean getPreStart() {
        return false;
    }

    public boolean getSkipRemoteTransition() {
        return false;
    }

    public boolean inOplusCompatMode() {
        return false;
    }

    public boolean isAbortByRemoteFromHome() {
        return false;
    }

    public boolean isForceUseBackgroundColor() {
        return false;
    }

    public boolean isGlobalSearchPageSwitchToHomeCollect() {
        return false;
    }

    public boolean isInPreReadyOfRecents() {
        return false;
    }

    public boolean isMatchRemoteFilter() {
        return false;
    }

    public boolean isMergedWithPredictive() {
        return false;
    }

    public boolean isRecentFinishToHomeWhenCollecting() {
        return false;
    }

    public boolean isSecondaryHomeToFrontWhenUnFolding() {
        return false;
    }

    public boolean isStartAheadSpruce() {
        return false;
    }

    public boolean needNoAlphaGlobalSearchScene() {
        return false;
    }
}
