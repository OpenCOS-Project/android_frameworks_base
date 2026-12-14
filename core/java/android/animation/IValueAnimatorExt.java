package android.animation;

@android.annotation.Hide
public interface IValueAnimatorExt {
    default android.view.animation.Animation getAnimation() {
        return null;
    }
    default boolean getIgnoreAnimatorUpdate() {
        return false;
    }
    default int getTransitionMode() {
        return 0;
    }
    default void setAnimation(android.view.animation.Animation arg0) {
    }
    default void setIgnoreAnimatorUpdate(boolean arg0) {
    }
    default void setTransitionMode(int arg0) {
    }
}
