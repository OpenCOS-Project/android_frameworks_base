package android.graphics.drawable;

@android.annotation.Hide
public interface IAdaptiveIconDrawableExt {
    default void buildAdaptiveIconDrawable(android.content.res.Resources arg0, int arg1, int arg2, android.graphics.Path arg3, boolean arg4, boolean arg5) {
    }
    default android.graphics.drawable.AdaptiveIconDrawable getAdaptiveIconDrawable() {
        return null;
    }
    default android.graphics.drawable.Drawable.ConstantState getConstantState() {
        return null;
    }
    default float getForegroundScalePercent() {
        return 0f;
    }
    default boolean hookDraw(android.graphics.Canvas arg0) {
        return false;
    }
    default android.graphics.Path hookGetIconMask() {
        return null;
    }
    default boolean hookGetIntrinsicHeight() {
        return false;
    }
    default boolean hookGetIntrinsicWidth() {
        return false;
    }
    default boolean hookOnBoundsChange(android.graphics.Rect arg0) {
        return false;
    }
    default void init() {
    }
    default boolean shouldHookGetConstantState() {
        return false;
    }
}
