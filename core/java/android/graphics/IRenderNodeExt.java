package android.graphics;

@android.annotation.Hide
public interface IRenderNodeExt {
    default float getBackdropAlpha() {
        return 0f;
    }
    default boolean setBackdropAlpha(float arg0) {
        return false;
    }
    default boolean setBackdropRenderEffectWithMode(android.graphics.RenderEffect arg0, int arg1) {
        return false;
    }
    default void setUsageForceDarkAlgorithmType(int arg0) {
    }
}
