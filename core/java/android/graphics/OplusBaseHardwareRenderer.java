package android.graphics;

@android.annotation.Hide
public abstract class OplusBaseHardwareRenderer {
    private float mBackgroundMaxL;
    private float mDialogBgMaxL;
    private float mForegroundMinL;
    private int mViewCount;
    public OplusBaseHardwareRenderer() {
    }
    public void addView() {
    }
    public float getDarkModeDialogMaxBgMaxL() {
        return 0f;
    }
    public long getNativeProxy() {
        return 0L;
    }
    public int getViewCount() {
        return 0;
    }
    public void resetViewCount() {
    }
    public boolean setForceDarkArgs(float arg0, float arg1, float arg2) {
        return false;
    }
    public boolean setUsageForceDarkArgs(float arg0, float arg1, float arg2) {
        return false;
    }
}
