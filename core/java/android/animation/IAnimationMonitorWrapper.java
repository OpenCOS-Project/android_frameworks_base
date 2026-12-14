package android.animation;

@android.annotation.Hide
public interface IAnimationMonitorWrapper {
    default android.animation.IAnimationMonitorExt getAnimationMonitorExt() {
        return null;
    }
}
