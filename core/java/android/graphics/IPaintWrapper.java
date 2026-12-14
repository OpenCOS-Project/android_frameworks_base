package android.graphics;

@android.annotation.Hide
public interface IPaintWrapper {
    default android.graphics.IPaintExt getExt() {
        return null;
    }
    default java.lang.String getFontVariationSettings() {
        return null;
    }
    default void getSetTypeface(long arg0, long arg1) {
    }
    default android.graphics.Typeface getTypeface() {
        return null;
    }
    default void setFontVariationSettings(java.lang.String arg0) {
    }
    default void setTypeface(android.graphics.Typeface arg0) {
    }
}
