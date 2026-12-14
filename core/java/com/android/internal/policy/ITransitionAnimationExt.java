package com.android.internal.policy;

@android.annotation.Hide
public interface ITransitionAnimationExt {
    public interface IStaticExt {
        default android.view.animation.Animation hookLoadAnimationSafely(android.content.Context arg0, java.lang.String arg1, int arg2, android.view.animation.Animation arg3) {
            return null;
        }
    }
}
