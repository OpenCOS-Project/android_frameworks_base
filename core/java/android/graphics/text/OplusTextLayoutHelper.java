package android.graphics.text;

@android.annotation.Hide
public class OplusTextLayoutHelper {
    private static final boolean DEBUG_PANIC = false;
    static final java.lang.String LOG_TAG = "TextLayoutHelper";
    private static final libcore.util.NativeAllocationRegistry NATIVE_ALLOCATION_REGISTRY = null;
    static final java.util.ArrayList PUNCTUATION_SQUEEZE_BLACKLIST = null;
    private static final java.lang.String TAG_FLAYOUT_BLACK_LIST = "text-flayout-blackList";
    private static final java.lang.String TAG_FLAYOUT_WHITE_LIST = "text-flayout-whiteList";
    private static final java.lang.String TAG_JUSTIFIED_BLACK_LIST = "force-justified-blackList";
    private static final java.lang.String TAG_PUNCTUATION_BLACK_LIST = "punctuation-squeeze-blackList";
    static final java.util.ArrayList TEXT_FLAYOUT_BLACKLIST = null;
    static final java.util.ArrayList TEXT_FLAYOUT_WHITELIST = null;
    private static final int TEXT_NEED_DO_FBORING_LAYOUT_LENGTH = 50;
    private static boolean sEnableBig5PunctuationSqueeze = false;
    private static boolean sEnableCnPunctuationSqueeze = false;
    private static java.util.ArrayList sForceJustifiedBlackList = null;
    private static boolean sIsInWhiteList = false;
    private static java.util.ArrayList sPunctuationSqueezeBlackList = null;
    private static boolean sSwitchIsEnable = false;
    private static java.util.ArrayList sTextFlayoutBlackList = null;
    private static java.util.ArrayList sTextFlayoutWhiteList = null;
    private boolean mFLayoutEnable;
    private long mNativePtr;
    private int mTextSize;
    private OplusTextLayoutHelper(android.graphics.text.OplusTextLayoutHelper.Builder arg0) {
    }
    public static boolean checkTextNeedDoFBoringLayout(java.lang.CharSequence arg0) {
        return false;
    }
    public static void init(java.lang.String arg0) {
    }
    private static void initDataFromActivityThread(java.lang.String arg0) {
    }
    public static boolean isAppEnableBig5PunctuationSqueeze() {
        return false;
    }
    public static boolean isAppEnableCnPunctuationSqueeze() {
        return false;
    }
    public static boolean isAppInWhiteList() {
        return false;
    }
    public static boolean isEnableLayout() {
        return false;
    }
    private static boolean nCheckTextNeedDoFBoringLayout(char[] arg0, int arg1) {
        return false;
    }
    private static boolean nGetEnableBig5PunctuationSqueeze(long arg0) {
        return false;
    }
    private static boolean nGetEnableCnEnMixLayout(long arg0) {
        return false;
    }
    private static boolean nGetEnableCnEnMixSpaceSqueeze(long arg0) {
        return false;
    }
    private static boolean nGetEnableCnPunctuationSqueeze(long arg0) {
        return false;
    }
    private static boolean nGetEnableGlyphStretch(long arg0) {
        return false;
    }
    private static boolean nGetEnableJustified(long arg0) {
        return false;
    }
    private static long nGetReleaseFunc() {
        return 0L;
    }
    private static float nGetRunAdvanceAddWidth(long arg0, int arg1, int arg2) {
        return 0f;
    }
    private static long nInit(int arg0) {
        return 0L;
    }
    private static void nSetCnEnNumberSpaceWidthRatio(float arg0) {
    }
    private static void nSetCnPunctuationSqueezeWidthRatio(float arg0) {
    }
    private static void nSetCrtIsFirstParagraph(long arg0, boolean arg1) {
    }
    private static void nSetCrtWghtOpszValue(long arg0, int arg1, int arg2) {
    }
    private static void nSetEnableBig5PunctuationSqueeze(long arg0, boolean arg1) {
    }
    private static void nSetEnableCnEnMixLayout(long arg0, boolean arg1) {
    }
    private static void nSetEnableCnEnMixSpaceSqueeze(long arg0, boolean arg1) {
    }
    private static void nSetEnableCnPunctuationSqueeze(long arg0, boolean arg1) {
    }
    private static void nSetEnableGlyphStretch(long arg0, boolean arg1) {
    }
    private static void nSetEnableJustified(long arg0, boolean arg1) {
    }
    private static void nSetEnableLayout(boolean arg0) {
    }
    private static void nSetGlyphStretchMaxWidthRatio(float arg0) {
    }
    private static void nSetIsEnablePrintLogs(boolean arg0) {
    }
    private static void nSetIsForceJustified(boolean arg0) {
    }
    private static void nSetIsGlobalEnableBig5PunctuationSqueeze(boolean arg0) {
    }
    private static void nSetIsGlobalEnableCnPunctuationSqueeze(boolean arg0) {
    }
    private static void nSetMaxLines(long arg0, int arg1) {
    }
    private static void nSetParagraphLength(long arg0, int arg1) {
    }
    private static void nSetTextSize(long arg0, float arg1) {
    }
    private static void nStaticLayoutEllipsisClearFLayoutData(long arg0, int arg1, int arg2) {
    }
    private static void nTextChangedFlushHelperData(long arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    public static void setAppEnableBig5PunctuationSqueeze(boolean arg0) {
    }
    public static void setAppEnableCnPunctuationSqueeze(boolean arg0) {
    }
    public static void setCnEnNumberSpaceWidthRatio(float arg0) {
    }
    public static void setCnPunctuationSqueezeWidthRatio(float arg0) {
    }
    public static void setEnableLayout(boolean arg0) {
    }
    public static void setForceJustified(boolean arg0) {
    }
    public static void setGlyphStretchMaxWidthRatio(float arg0) {
    }
    public static void setIsEnablePrintLogs(boolean arg0) {
    }
    public boolean getEnableCnEnMixLayout() {
        return false;
    }
    public boolean getEnableCnEnMixSpaceSqueeze() {
        return false;
    }
    public long getNativePtr() {
        return 0L;
    }
    public float getRunAdvanceAddWidth(int arg0, int arg1) {
        return 0f;
    }
    public int getTextSize() {
        return 0;
    }
    public boolean isEnableBig5PunctuationSqueeze() {
        return false;
    }
    public boolean isEnableCnPunctuationSqueeze() {
        return false;
    }
    public boolean isEnableGlyphStretch() {
        return false;
    }
    public boolean isEnableJustified() {
        return false;
    }
    public boolean isFLayoutEnable() {
        return false;
    }
    public void setCrtIsFirstParagraph(boolean arg0) {
    }
    public void setCrtWghtOpszValue(int arg0, int arg1) {
    }
    public void setEnableBig5PunctuationSqueeze(boolean arg0) {
    }
    public void setEnableCnEnMixLayout(boolean arg0) {
    }
    public void setEnableCnEnMixSpaceSqueeze(boolean arg0) {
    }
    public void setEnableCnPunctuationSqueeze(boolean arg0) {
    }
    public void setEnableGlyphStretch(boolean arg0) {
    }
    public void setEnableJustified(boolean arg0) {
    }
    public void setFLayoutEnable(boolean arg0) {
    }
    public void setMaxLines(int arg0) {
    }
    public void setParagraphLength(int arg0) {
    }
    public void setTextSize(float arg0) {
    }
    public void staticLayoutEllipsisClearFLayoutData(int arg0, int arg1) {
    }
    public void textChangedFlushHelperData(int arg0, int arg1, int arg2, int arg3) {
    }
    public static final class Builder {
        private int mEnd;
        private int mStart;
        private java.lang.CharSequence mText;
        public Builder() {
        }
        public android.graphics.text.OplusTextLayoutHelper build() {
            return null;
        }
        public android.graphics.text.OplusTextLayoutHelper.Builder setText(java.lang.CharSequence arg0, int arg1, int arg2) {
            return this;
        }
    }
}
