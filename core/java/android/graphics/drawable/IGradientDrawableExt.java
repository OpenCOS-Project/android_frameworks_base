package android.graphics.drawable;

@android.annotation.Hide
public interface IGradientDrawableExt {
    default boolean checkElementsName(java.lang.String arg0) {
        return false;
    }
    default void drawRoundRect(boolean arg0, int arg1, android.graphics.Canvas arg2, android.graphics.RectF arg3, float arg4, float arg5, boolean arg6, android.graphics.Paint arg7, android.graphics.Paint arg8) {
    }
    default void drawRoundRect(boolean arg0, android.graphics.Canvas arg1, android.graphics.RectF arg2, float arg3, boolean arg4, android.graphics.Paint arg5, android.graphics.Paint arg6) {
    }
    default boolean getGradientStateSmoothRoundStyle() {
        return false;
    }
    default int getGradientStateSmoothWeightStyle() {
        return 0;
    }
    default boolean getSmoothRoundStyle() {
        return false;
    }
    default float getSmoothWeight() {
        return 0f;
    }
    default void inflateChildElements(java.lang.String arg0, android.content.res.Resources arg1, android.content.res.Resources.Theme arg2, android.util.AttributeSet arg3) {
    }
    default boolean isG2SmoothType(int arg0) {
        return false;
    }
    default boolean isSmoothOn() {
        return false;
    }
    default float[] reverseNoWeightRadius(float[] arg0, float arg1) {
        return null;
    }
    default void setSmoothRoundStyle(boolean arg0) {
    }
    default void setSmoothRoundStyle(boolean arg0, float arg1, int arg2) {
    }
}
