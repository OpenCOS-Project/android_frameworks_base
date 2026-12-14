package android.animation;

@android.annotation.Hide
public interface IAnimatorExt {
    default boolean isAllowWithoutLooper() {
        return false;
    }
    default void setAllowWithoutLooper(boolean arg0) {
    }
}
