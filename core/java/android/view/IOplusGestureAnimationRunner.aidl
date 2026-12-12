package android.view;

/** @hide */
interface IOplusGestureAnimationRunner {
    void onAnimationCanceled();
    void onAnimationStart(in android.view.IOplusGestureAnimationController arg0, in android.view.RemoteAnimationTarget[] arg1, in android.view.SurfaceControl[] arg2);
}
