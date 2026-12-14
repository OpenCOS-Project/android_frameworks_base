package android.view;

@android.annotation.Hide
public interface IInsetsAnimationControlImplExt {
    default boolean adjustThreeButtonInsetsHintForAnimation(android.view.InsetsSourceControl arg0, int arg1) {
        return false;
    }
    default void setInsetsAnimationDurationMS(long arg0) {
    }
    default boolean skipControlWithoutLeashIfNeeded(android.view.InsetsSourceControl arg0) {
        return false;
    }
}
