package android.graphics;

@android.annotation.Hide
public interface ITypefaceExt extends android.common.IOplusCommonFeature {
    android.graphics.ITypefaceExt DEFAULT = null;
    default java.util.ArrayList appendGlobalFontFallbackFamilies(java.util.ArrayList arg0, int arg1) {
        return null;
    }
    default void createIndividualTypefae() {
    }
    default boolean createTypefaceForCustom(java.util.Map arg0, java.util.Map.Entry arg1) {
        return false;
    }
    default android.graphics.Typeface getTypeface() {
        return null;
    }
    default android.common.OplusFeatureList.OplusIndex index() {
        return null;
    }
    default void initFontsForserializeFontMap() {
    }
    default boolean isSystemTypeface() {
        return false;
    }
    default android.graphics.Typeface replaceSysSans(android.graphics.Typeface arg0, java.lang.String arg1) {
        return null;
    }
    default void setSystemTypeface(boolean arg0) {
    }
}
