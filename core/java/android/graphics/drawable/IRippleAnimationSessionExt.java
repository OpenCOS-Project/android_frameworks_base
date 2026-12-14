package android.graphics.drawable;

@android.annotation.Hide
public interface IRippleAnimationSessionExt {
    int ENTER_ANIM_DURATION = 450;
    int EXIT_ANIM_DURATION = 375;
    float INTERPOLATOR_ENTER_X1 = 0f;
    float INTERPOLATOR_ENTER_X2 = 0f;
    float INTERPOLATOR_ENTER_Y1 = 0f;
    float INTERPOLATOR_ENTER_Y2 = 0f;
    default int getEnterAnimationDuration() {
        return 0;
    }
    default android.view.animation.Interpolator getEnterAnimationInterpolator() {
        return null;
    }
    default int getExitAnimationDuration() {
        return 0;
    }
    default android.view.animation.Interpolator getExitAnimationInterpolator() {
        return null;
    }
}
