package android.window;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;

/** @hide */
public class OplusStartingWindowExtendedInfo implements Parcelable {
    private IBinder mAppToken;
    private Bitmap mPreviewBitmap;
    private Bitmap mSplitPairPreviewBitmap;
    private SurfaceControl mQuickStartingSurface;
    private boolean mSupportSplashScreenPreview;
    private boolean mIsSystemApp;
    private boolean mIsExceptionListApp;
    private boolean mShouldDrawBackground;
    private boolean mForceSolidColorSplash;
    private boolean mForceLightMode;
    private boolean mForceNightMode;
    private boolean mNotSupportNightMode;
    private boolean mForcePreview;
    private boolean mForceBigIcon;

    public OplusStartingWindowExtendedInfo() {
    }

    private OplusStartingWindowExtendedInfo(Parcel in) {
        mAppToken = in.readStrongBinder();
        mSupportSplashScreenPreview = in.readBoolean();
        mIsSystemApp = in.readBoolean();
        mPreviewBitmap = in.readParcelable(Bitmap.class.getClassLoader());
        mSplitPairPreviewBitmap = in.readParcelable(Bitmap.class.getClassLoader());
        mIsExceptionListApp = in.readBoolean();
        mShouldDrawBackground = in.readBoolean();
        mForceSolidColorSplash = in.readBoolean();
        mForceLightMode = in.readBoolean();
        mForceNightMode = in.readBoolean();
        mNotSupportNightMode = in.readBoolean();
        mForcePreview = in.readBoolean();
        mForceBigIcon = in.readBoolean();
        mQuickStartingSurface = in.readParcelable(SurfaceControl.class.getClassLoader());
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeStrongBinder(mAppToken);
        dest.writeBoolean(mSupportSplashScreenPreview);
        dest.writeBoolean(mIsSystemApp);
        dest.writeParcelable(mPreviewBitmap, flags);
        dest.writeParcelable(mSplitPairPreviewBitmap, flags);
        dest.writeBoolean(mIsExceptionListApp);
        dest.writeBoolean(mShouldDrawBackground);
        dest.writeBoolean(mForceSolidColorSplash);
        dest.writeBoolean(mForceLightMode);
        dest.writeBoolean(mForceNightMode);
        dest.writeBoolean(mNotSupportNightMode);
        dest.writeBoolean(mForcePreview);
        dest.writeBoolean(mForceBigIcon);
        dest.writeParcelable(mQuickStartingSurface, flags);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<OplusStartingWindowExtendedInfo> CREATOR =
            new Creator<OplusStartingWindowExtendedInfo>() {
                @Override
                public OplusStartingWindowExtendedInfo createFromParcel(Parcel in) {
                    return new OplusStartingWindowExtendedInfo(in);
                }

                @Override
                public OplusStartingWindowExtendedInfo[] newArray(int size) {
                    return new OplusStartingWindowExtendedInfo[size];
                }
            };

    public IBinder getAppToken() {
        return mAppToken;
    }

    public Bitmap getPreviewBitmap() {
        return mPreviewBitmap;
    }

    public Bitmap getSplitPairPreviewBitmap() {
        return mSplitPairPreviewBitmap;
    }

    public SurfaceControl getQuickStartingSurface() {
        return mQuickStartingSurface;
    }

    public boolean isSupportSplashScreenPreview() {
        return mSupportSplashScreenPreview;
    }

    public boolean isSystemApp() {
        return mIsSystemApp;
    }

    public boolean isExceptionListApp() {
        return mIsExceptionListApp;
    }

    public boolean shouldDrawBackground() {
        return mShouldDrawBackground;
    }

    public boolean isForceSolidColorSplash() {
        return mForceSolidColorSplash;
    }

    public boolean isForceLightMode() {
        return mForceLightMode;
    }

    public boolean isForceNightMode() {
        return mForceNightMode;
    }

    public boolean isNotSupportNightMode() {
        return mNotSupportNightMode;
    }

    public boolean isForcePreview() {
        return mForcePreview;
    }

    public boolean isForceBigIcon() {
        return mForceBigIcon;
    }

    public void setAppToken(IBinder appToken) {
        mAppToken = appToken;
    }

    public void setPreviewBitmap(Bitmap previewBitmap) {
        mPreviewBitmap = previewBitmap;
    }

    public void setSplitPairPreviewBitmap(Bitmap splitPairPreviewBitmap) {
        mSplitPairPreviewBitmap = splitPairPreviewBitmap;
    }

    public void setQuickStartingSurface(SurfaceControl quickStartingSurface) {
        mQuickStartingSurface = quickStartingSurface;
    }

    public void setSupportSplashScreenPreview(boolean supportSplashScreenPreview) {
        mSupportSplashScreenPreview = supportSplashScreenPreview;
    }

    public void setSystemApp(boolean systemApp) {
        mIsSystemApp = systemApp;
    }

    public void setExceptionListApp(boolean exceptionListApp) {
        mIsExceptionListApp = exceptionListApp;
    }

    public void setShouldDrawBackground(boolean shouldDrawBackground) {
        mShouldDrawBackground = shouldDrawBackground;
    }

    public void setForceSolidColorSplash(boolean forceSolidColorSplash) {
        mForceSolidColorSplash = forceSolidColorSplash;
    }

    public void setForceLightMode(boolean forceLightMode) {
        mForceLightMode = forceLightMode;
    }

    public void setForceNightMode(boolean forceNightMode) {
        mForceNightMode = forceNightMode;
    }

    public void setNotSupportNightMode(boolean notSupportNightMode) {
        mNotSupportNightMode = notSupportNightMode;
    }

    public void setForcePreview(boolean forcePreview) {
        mForcePreview = forcePreview;
    }

    public void setForceBigIcon(boolean forceBigIcon) {
        mForceBigIcon = forceBigIcon;
    }

    @Override
    public String toString() {
        return "OplusStartingWindowExtendedInfo{supportSplashScreenPreview="
                + mSupportSplashScreenPreview
                + ", isSystemApp=" + mIsSystemApp
                + ", isExceptionListApp=" + mIsExceptionListApp
                + ", shouldDrawBackground=" + mShouldDrawBackground
                + ", forceSolidColorSplash=" + mForceSolidColorSplash
                + ", forceLightMode=" + mForceLightMode
                + ", forceNightMode=" + mForceNightMode
                + ", notSupportNightMode=" + mNotSupportNightMode
                + ", forcePreview=" + mForcePreview
                + ", forceBigIcon=" + mForceBigIcon + "}";
    }

    public final android.view.SurfaceControl A = null;

    public final android.os.IBinder c = null;

    public final boolean q = false;

    public final boolean r = false;

    public final android.graphics.Bitmap s = null;

    public final boolean t = false;

    public final boolean u = false;

    public final boolean v = false;

    public final boolean w = false;

    public final boolean x = false;

    public final boolean y = false;

    public final boolean z = false;
}
