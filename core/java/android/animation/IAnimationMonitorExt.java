package android.animation;

@android.annotation.Hide
public interface IAnimationMonitorExt {
    String getAnimatorDebugInformation(int type);
    void hookAfterUpdateProperty(long frameTime);
    void hookAnimationEnd();
    void hookAnimationStart();
    void hookAnimator();
    void hookObjectAnimationStart(ObjectAnimator animator);
    void hookSpringAnimationEnd(int id);
    void hookSpringAnimationStart(int id);
    void notifyEndAnimation(ValueAnimator animator);
    void setAnimatorDebug(boolean enabled);
}
