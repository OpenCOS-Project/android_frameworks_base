package android.graphics;

@android.annotation.Hide
public interface IPaintExt {
    default float boringLayoutGetFLayoutAllGlyphWidth(float[] arg0, int arg1, boolean arg2) {
        return 0f;
    }
    default float boringLayoutUseMeasuredDataDoFLayout(java.lang.CharSequence arg0, float arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, int arg7, int arg8) {
        return 0f;
    }
    default float computeAddLayoutWidth(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, float arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9) {
        return 0f;
    }
    default android.graphics.Typeface flipTypeface(android.graphics.Typeface arg0) {
        return arg0;
    }
    default boolean getEnableCnEnMixLayout() {
        return false;
    }
    default boolean getEnableCnEnMixSpaceSqueeze() {
        return false;
    }
    default boolean getEnableGlyphStretch() {
        return false;
    }
    default boolean getIsEnableBig5PunctuationSqueeze() {
        return false;
    }
    default boolean getIsEnableCnPunctuationSqueeze() {
        return false;
    }
    default boolean getIsMeasureBeforeLayout() {
        return false;
    }
    default android.graphics.text.OplusMeasuredData getMeasuredData() {
        return null;
    }
    default int getOpszValue() {
        return 0;
    }
    default int getWghtValue() {
        return 0;
    }
    default boolean getZgFlag() {
        return false;
    }
    default java.lang.String hookOnFontVariationSettingsChanged(java.lang.String arg0) {
        return arg0;
    }
    default void hookOnSetTextSize(float arg0) {
    }
    default void injectedByOemOS(android.graphics.Typeface arg0, long arg1, android.graphics.Paint arg2) {
    }
    default boolean isCurrentTextNeedDoFBoringLayout() {
        return false;
    }
    default boolean isEnableBoringLayoutEllipUseFLayout() {
        return false;
    }
    default boolean isFLayoutEnable() {
        return false;
    }
    default boolean isTextLineMeasureForBoringLayout() {
        return false;
    }
    default void moveFLayoutDataToTextLayoutHelper(android.graphics.text.OplusTextLayoutHelper arg0) {
    }
    default android.graphics.Typeface replaceTypefaceWithVariation(android.graphics.Typeface arg0, android.graphics.Paint arg1) {
        return arg0;
    }
    default void resetOplusTextLayoutHelper() {
    }
    default void setCurrentMeasuredDataTextLength(int arg0) {
    }
    default void setCurrentTextNeedDoFBoringLayout(boolean arg0) {
    }
    default void setDisplayMetrics(android.util.DisplayMetrics arg0) {
    }
    default void setEnableBoringLayoutEllipUseFLayout(boolean arg0) {
    }
    default void setEnableCnEnMixLayout(boolean arg0) {
    }
    default void setEnableCnEnMixSpaceSqueeze(boolean arg0) {
    }
    default void setEnableGlyphStretch(boolean arg0) {
    }
    default void setFLayoutEnable(boolean arg0) {
    }
    default void setForOplusTextLayoutHelperClassVariablesFrom(android.graphics.Paint arg0) {
    }
    default void setForceZgFont(long arg0) {
    }
    default void setIsEnableBig5PunctuationSqueeze(boolean arg0) {
    }
    default void setIsEnableCnPunctuationSqueeze(boolean arg0) {
    }
    default void setIsMeasureBeforeLayout(boolean arg0) {
    }
    default void setMeasuredData(android.graphics.text.OplusMeasuredData arg0) {
    }
    default void setTextLineMeasureForBoringLayout(boolean arg0) {
    }
}
