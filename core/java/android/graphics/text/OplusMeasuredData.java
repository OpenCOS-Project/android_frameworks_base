package android.graphics.text;

@android.annotation.Hide
public class OplusMeasuredData {
    private static final float DEFAULT_LAYOUT_WIDTH = 0f;
    private static final libcore.util.NativeAllocationRegistry NATIVE_ALLOCATION_REGISTRY = null;
    private long mNativePtr;
    private boolean mNeedDoFBoringLayout;
    public OplusMeasuredData() {
    }
    private static float nBoringLayoutGetFLayoutAllGlyphWidth(long arg0, float[] arg1, int arg2, boolean arg3) {
        return 0f;
    }
    private static float nBoringLayoutUseMeasuredDataDoFLayout(long arg0, char[] arg1, int arg2, float arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, int arg9, int arg10) {
        return 0f;
    }
    private static float nComputeAddLayoutWidth(long arg0, char[] arg1, int arg2, int arg3, int arg4, boolean arg5, float arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        return 0f;
    }
    private static long nGetReleaseFunc() {
        return 0L;
    }
    private static long nInit() {
        return 0L;
    }
    private static void nMoveFLayoutDataToTextLayoutHelper(long arg0, long arg1) {
    }
    private static void nSetTextLength(long arg0, int arg1) {
    }
    public float boringLayoutGetFLayoutAllGlyphWidth(float[] arg0, int arg1, boolean arg2) {
        return 0f;
    }
    public float boringLayoutUseMeasuredDataDoFLayout(java.lang.CharSequence arg0, float arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, int arg7, int arg8) {
        return 0f;
    }
    public void clearTextLength() {
    }
    public float computeAddLayoutWidth(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, float arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9) {
        return 0f;
    }
    public long getNativePtr() {
        return 0L;
    }
    public boolean isNeedDoFBoringLayout() {
        return false;
    }
    public void moveFLayoutDataToTextLayoutHelper(android.graphics.text.OplusTextLayoutHelper arg0) {
    }
    public void setNeedDoFBoringLayout(boolean arg0) {
    }
    public void setTextLength(int arg0) {
    }
}
