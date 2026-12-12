package oplus.content.res;

/** @hide */
public class OplusExtraConfiguration {
    public float mDarkModeBackgroundMaxL = -1f;
    public int mFlipFont;
    public String mIconPackName = "";
    public long mMaterialColor = -1L;
    public int mThemeChanged = 0;
    public long mThemeChangedFlags;
    public int mUserId = -1;
    public long mUxIconConfig;

    public OplusExtraConfiguration() {
    }

    public int getFlag() {
        return 0;
    }
}
