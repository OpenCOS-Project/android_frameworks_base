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
    private float mAlpha = 1f;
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
    private boolean mRemoteInterrupt;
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
        return mAlpha;
    }
    public boolean getBackAnimContinuous() {
        return mBackAnimContinuous;
    }
    public android.os.Bundle getBundle() {
        return null;
    }
    public float getContentRadius() {
        return mContentRadius;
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
        return mRadius;
    }
    public boolean getRecentFinishInputConsumerEnabled() {
        return mRecentFinishInputConsumerEnabled;
    }
    public long getRecentFinishSeq() {
        return mRecentFinishSeqId;
    }
    public android.graphics.RectF getRectF() {
        return mRectF;
    }
    public boolean getRemoteBackAnimContinuous() {
        return false;
    }
    public boolean getRemoteInterrupt() {
        return mRemoteInterrupt;
    }
    public float getScaleValue() {
        return mScaleValue;
    }
    public long getStartActivitySeq() {
        return 0L;
    }
    public int getTriggerPreBootTransitionLimitSize() {
        return 0;
    }
    public float getWeight() {
        return mWeight;
    }
    public android.graphics.Rect getWindowCrop() {
        return mWindowCrop;
    }
    public boolean isDeferCommit() {
        return mDeferCommit;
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
        return mRecentFinishToHome;
    }
    public boolean isRecentTransition() {
        return false;
    }
    public boolean isTaskViewBoundsChangeTransition() {
        return false;
    }
    public void setAlpha(float alpha) {
        mAlpha = alpha;
    }
    public void setBackAnimContinuous(boolean continuous) {
        mBackAnimContinuous = continuous;
    }
    public void setBundle(android.os.Bundle arg0) {
    }
    public void setContentRadius(float radius) {
        mContentRadius = radius;
    }
    public void setDeferCommit(boolean defer) {
        mDeferCommit = defer;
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
    public void setRadius(float radius) {
        mRadius = radius;
    }
    public void setRecentFinishInputConsumerEnabled(boolean enabled) {
        mRecentFinishInputConsumerEnabled = enabled;
    }
    public void setRecentFinishSeq(long seq) {
        mRecentFinishSeqId = seq;
    }
    public void setRecentFinishToHome(boolean toHome) {
        mRecentFinishToHome = toHome;
    }
    public void setRecentTransition(boolean arg0) {
    }
    public void setRectF(android.graphics.RectF rect) {
        mRectF = rect;
    }
    public void setRemoteBackAnimContinuous(boolean arg0) {
    }
    public void setRemoteInterrupt(boolean interrupt) {
        mRemoteInterrupt = interrupt;
    }
    public void setScaleValue(float scale) {
        mScaleValue = scale;
    }
    public void setStartActivitySeq(long arg0) {
    }
    public void setTaskViewBoundsChangeTransition(boolean arg0) {
    }
    public void setTriggerPreBootTransitionLimitSize(int arg0) {
    }
    public void setWeight(float weight) {
        mWeight = weight;
    }
    public void setWindowCrop(android.graphics.Rect crop) {
        mWindowCrop = crop;
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
