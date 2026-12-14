package android.graphics;

@android.annotation.Hide
public interface IOutlineExt {
    float WEIGHT_DEFAULT = 0f;
    default boolean getFullSmooth() {
        return false;
    }
    default boolean getSmooth() {
        return false;
    }
    default float getWeight() {
        return 0f;
    }
    default void reset() {
    }
    default void setSmoothRoundRect(int arg0, int arg1, int arg2, int arg3, float arg4) {
    }
    default void setSmoothRoundRect(int arg0, int arg1, int arg2, int arg3, float arg4, float arg5) {
    }
    default void setSmoothRoundRect16(int arg0, int arg1, int arg2, int arg3, float arg4, float arg5) {
    }
    default void setWeight(float arg0) {
    }
}
