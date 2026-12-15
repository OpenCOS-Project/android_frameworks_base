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
    private android.os.Bundle mBundle = new android.os.Bundle();
    private float mContentRadius;
    private boolean mContinuousTransition;
    private boolean mDeferCommit;
    private android.os.Bundle mExtraBundle = new android.os.Bundle();
    private int mFinishTransitionHandlerType;
    private int mFlags;
    private java.util.HashMap mFlexibleTaskInfoList = new java.util.HashMap();
    private java.util.HashMap mFlexibleTaskRotateRadianMap = new java.util.HashMap();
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
        mBundle = arg0.readBundle();
        if (mBundle == null) {
            mBundle = new android.os.Bundle();
        }
        mExtraBundle = arg0.readBundle();
        if (mExtraBundle == null) {
            mExtraBundle = new android.os.Bundle();
        }
    }
    public void addExtraBundle(android.os.Bundle arg0) {
        if (arg0 != null) {
            mExtraBundle.putAll(arg0);
        }
    }
    public void addFlags(int arg0) {
        mFlags |= arg0;
    }
    public void addFlags(int arg0, int arg1) {
        mFlags = (mFlags & ~arg1) | (arg0 & arg1);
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
        if (mBundle == null) {
            mBundle = new android.os.Bundle();
        }
        return mBundle;
    }
    public float getContentRadius() {
        return mContentRadius;
    }
    public android.os.Bundle getExtraBundle() {
        if (mExtraBundle == null) {
            mExtraBundle = new android.os.Bundle();
        }
        return mExtraBundle;
    }
    public int getFinishTransitionHandlerType() {
        return mFinishTransitionHandlerType;
    }
    public int getFlags() {
        return mFlags;
    }
    public java.util.HashMap getFlexibleTaskInfoList() {
        if (mFlexibleTaskInfoList == null) {
            mFlexibleTaskInfoList = new java.util.HashMap();
        }
        return mFlexibleTaskInfoList;
    }
    public java.util.HashMap getFlexibleTaskRotateRadianMap() {
        if (mFlexibleTaskRotateRadianMap == null) {
            mFlexibleTaskRotateRadianMap = new java.util.HashMap();
        }
        return mFlexibleTaskRotateRadianMap;
    }
    public int getPanoramaTransitFinishType() {
        return mPanoramaTransitFinishType;
    }
    public int getPipOverlayTaskId() {
        return mPipOverlayTaskId;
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
        return mRemoteBackAnimContinuous;
    }
    public boolean getRemoteInterrupt() {
        return mRemoteInterrupt;
    }
    public float getScaleValue() {
        return mScaleValue;
    }
    public long getStartActivitySeq() {
        return mStartActivitySeqId;
    }
    public int getTriggerPreBootTransitionLimitSize() {
        return mTriggerPreBootTransitionLimitSize;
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
        return mIsEnterPIPTransition;
    }
    public boolean isFlexibleRotationAnimFinish() {
        return mIsFlexibleRotationAnimFinish;
    }
    public boolean isForceFinishRemote() {
        return mForceFinishRemote;
    }
    public boolean isInterruptTransition() {
        return mRemoteInterrupt;
    }
    public boolean isMinimizedToNormal() {
        return mMinimizedToNormal;
    }
    public boolean isPipBoundsChange() {
        return mPipBoundsChange;
    }
    public boolean isRecentFinishToHome() {
        return mRecentFinishToHome;
    }
    public boolean isRecentTransition() {
        return mIsRecentTransition;
    }
    public boolean isTaskViewBoundsChangeTransition() {
        return mTaskViewBoundsChangeTransition;
    }
    public void setAlpha(float alpha) {
        mAlpha = alpha;
    }
    public void setBackAnimContinuous(boolean continuous) {
        mBackAnimContinuous = continuous;
    }
    public void setBundle(android.os.Bundle arg0) {
        mBundle = arg0 != null ? arg0 : new android.os.Bundle();
    }
    public void setContentRadius(float radius) {
        mContentRadius = radius;
    }
    public void setDeferCommit(boolean defer) {
        mDeferCommit = defer;
    }
    public void setFinishTransitionHandlerType(int arg0) {
        mFinishTransitionHandlerType = arg0;
    }
    public void setFlexibleRotationAnimFinish(boolean arg0) {
        mIsFlexibleRotationAnimFinish = arg0;
    }
    public void setFlexibleTaskInfoList(java.util.HashMap arg0) {
        mFlexibleTaskInfoList = arg0 != null ? arg0 : new java.util.HashMap();
    }
    public void setFlexibleTaskRotateRadianMap(java.util.HashMap arg0) {
        mFlexibleTaskRotateRadianMap = arg0 != null ? arg0 : new java.util.HashMap();
    }
    public void setForceFinishRemote(boolean arg0) {
        mForceFinishRemote = arg0;
    }
    public void setInterruptTransition(boolean arg0) {
        mRemoteInterrupt = arg0;
    }
    public void setIsEnterPIPTransition(boolean arg0) {
        mIsEnterPIPTransition = arg0;
    }
    public void setMinimizedToNormal(boolean arg0) {
        mMinimizedToNormal = arg0;
    }
    public void setPanoramaTransitFinishType(int arg0) {
        mPanoramaTransitFinishType = arg0;
    }
    public void setPipBoundsChange(boolean arg0) {
        mPipBoundsChange = arg0;
    }
    public void setPipOverlayTaskId(int arg0) {
        mPipOverlayTaskId = arg0;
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
        mIsRecentTransition = arg0;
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
        mStartActivitySeqId = arg0;
    }
    public void setTaskViewBoundsChangeTransition(boolean arg0) {
        mTaskViewBoundsChangeTransition = arg0;
    }
    public void setTriggerPreBootTransitionLimitSize(int arg0) {
        mTriggerPreBootTransitionLimitSize = arg0;
    }
    public void setWeight(float weight) {
        mWeight = weight;
    }
    public void setWindowCrop(android.graphics.Rect crop) {
        mWindowCrop = crop;
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
        arg0.writeBundle(mBundle);
        arg0.writeBundle(mExtraBundle);
    }
}
