package android.view;

@android.annotation.Hide
public interface IInsetsSourceConsumerExt {
    default boolean interruptAnimationForTaskbar(android.view.InsetsSource arg0) {
        return false;
    }
    default boolean interruptNotifyVisibility(android.view.InsetsSource arg0) {
        return false;
    }
    default boolean isTaskbar(android.view.InsetsSource arg0) {
        return false;
    }
    default boolean isVisible(android.view.InsetsSourceControl arg0, android.view.InsetsController arg1, android.view.InsetsState arg2, int arg3) {
        return false;
    }
    default void updateLeashPositionIfNeeded(android.view.InsetsSourceControl arg0, android.view.InsetsSourceControl arg1, boolean arg2, boolean arg3, java.util.function.Supplier arg4) {
    }
}
