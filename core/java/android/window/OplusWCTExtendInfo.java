package android.window;

@android.annotation.Hide
public class OplusWCTExtendInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.window.OplusWCTExtendInfo> CREATOR =
            new android.os.Parcelable.Creator<android.window.OplusWCTExtendInfo>() {
                @Override
                public android.window.OplusWCTExtendInfo createFromParcel(android.os.Parcel source) {
                    return new android.window.OplusWCTExtendInfo(source);
                }
                @Override
                public android.window.OplusWCTExtendInfo[] newArray(int size) {
                    return new android.window.OplusWCTExtendInfo[size];
                }
            };
    private float mAlpha;
    private boolean mBackAnimContinuous;
    private android.os.Bundle mBundle;
    private float mContentRadius;
    private boolean mContinuousTransition;
    private boolean mDeferCommit;
    private android.os.Bundle mExtraBundle;
    private int mFinishTransitionHandlerType;
    private int mFlags;
    private java.util.HashMap mFlexibleTaskInfoList;
    private java.util.HashMap mFlexibleTaskRotateRadianMap;
    private boolean mForceFinishRemote;
    private boolean mIsEnterPIPTransition;
    private boolean mIsFlexibleRotationAnimFinish;
    private boolean mIsRecentTransition;
    private boolean mMinimizedToNormal;
    private int mPanoramaTransitFinishType;
    private boolean mPipBoundsChange;
    private int mPipOverlayTaskId;
    private float mRadius;
    private boolean mRecentFinishInputConsumerEnabled;
    private long mRecentFinishSeqId;
    private boolean mRecentFinishToHome;
    private android.graphics.RectF mRectF;
    private boolean mRemoteBackAnimContinuous;
    private boolean mRemoteContinuous;
    private float mScaleValue;
    private long mStartActivitySeqId;
    private boolean mTaskViewBoundsChangeTransition;
    private int mTriggerPreBootTransitionLimitSize;
    private float mWeight;
    private android.graphics.Rect mWindowCrop;
    public OplusWCTExtendInfo() {
    }
    protected OplusWCTExtendInfo(android.os.Parcel arg0) {
    }
    public void addExtraBundle(android.os.Bundle arg0) {
    }
    public void addFlags(int arg0) {
    }
    public void addFlags(int arg0, int arg1) {
    }
    public int describeContents() {
        return 0;
    }
    public float getAlpha() {
        return 0f;
    }
    public boolean getBackAnimContinuous() {
        return false;
    }
    public android.os.Bundle getBundle() {
        return null;
    }
    public float getContentRadius() {
        return 0f;
    }
    public android.os.Bundle getExtraBundle() {
        return null;
    }
    public int getFinishTransitionHandlerType() {
        return 0;
    }
    public int getFlags() {
        return 0;
    }
    public java.util.HashMap getFlexibleTaskInfoList() {
        return null;
    }
    public java.util.HashMap getFlexibleTaskRotateRadianMap() {
        return null;
    }
    public int getPanoramaTransitFinishType() {
        return 0;
    }
    public int getPipOverlayTaskId() {
        return 0;
    }
    public float getRadius() {
        return 0f;
    }
    public boolean getRecentFinishInputConsumerEnabled() {
        return false;
    }
    public long getRecentFinishSeq() {
        return 0L;
    }
    public android.graphics.RectF getRectF() {
        return null;
    }
    public boolean getRemoteBackAnimContinuous() {
        return false;
    }
    public boolean getRemoteInterrupt() {
        return false;
    }
    public float getScaleValue() {
        return 0f;
    }
    public long getStartActivitySeq() {
        return 0L;
    }
    public int getTriggerPreBootTransitionLimitSize() {
        return 0;
    }
    public float getWeight() {
        return 0f;
    }
    public android.graphics.Rect getWindowCrop() {
        return null;
    }
    public boolean isDeferCommit() {
        return false;
    }
    public boolean isEnterPIPTransition() {
        return false;
    }
    public boolean isFlexibleRotationAnimFinish() {
        return false;
    }
    public boolean isForceFinishRemote() {
        return false;
    }
    public boolean isInterruptTransition() {
        return false;
    }
    public boolean isMinimizedToNormal() {
        return false;
    }
    public boolean isPipBoundsChange() {
        return false;
    }
    public boolean isRecentFinishToHome() {
        return false;
    }
    public boolean isRecentTransition() {
        return false;
    }
    public boolean isTaskViewBoundsChangeTransition() {
        return false;
    }
    public void setAlpha(float arg0) {
    }
    public void setBackAnimContinuous(boolean arg0) {
    }
    public void setBundle(android.os.Bundle arg0) {
    }
    public void setContentRadius(float arg0) {
    }
    public void setDeferCommit(boolean arg0) {
    }
    public void setFinishTransitionHandlerType(int arg0) {
    }
    public void setFlexibleRotationAnimFinish(boolean arg0) {
    }
    public void setFlexibleTaskInfoList(java.util.HashMap arg0) {
    }
    public void setFlexibleTaskRotateRadianMap(java.util.HashMap arg0) {
    }
    public void setForceFinishRemote(boolean arg0) {
    }
    public void setInterruptTransition(boolean arg0) {
    }
    public void setIsEnterPIPTransition(boolean arg0) {
    }
    public void setMinimizedToNormal(boolean arg0) {
    }
    public void setPanoramaTransitFinishType(int arg0) {
    }
    public void setPipBoundsChange(boolean arg0) {
    }
    public void setPipOverlayTaskId(int arg0) {
    }
    public void setRadius(float arg0) {
    }
    public void setRecentFinishInputConsumerEnabled(boolean arg0) {
    }
    public void setRecentFinishSeq(long arg0) {
    }
    public void setRecentFinishToHome(boolean arg0) {
    }
    public void setRecentTransition(boolean arg0) {
    }
    public void setRectF(android.graphics.RectF arg0) {
    }
    public void setRemoteBackAnimContinuous(boolean arg0) {
    }
    public void setRemoteInterrupt(boolean arg0) {
    }
    public void setScaleValue(float arg0) {
    }
    public void setStartActivitySeq(long arg0) {
    }
    public void setTaskViewBoundsChangeTransition(boolean arg0) {
    }
    public void setTriggerPreBootTransitionLimitSize(int arg0) {
    }
    public void setWeight(float arg0) {
    }
    public void setWindowCrop(android.graphics.Rect arg0) {
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
