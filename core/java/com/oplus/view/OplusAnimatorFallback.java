package com.oplus.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;

@android.annotation.Hide
public final class OplusAnimatorFallback extends ValueAnimator {
    public interface Target {
        void start();
        void cancel();
        void end();
        boolean isRunning();
        boolean doFrame(long frameTimeMillis);
        void animateToFinalPosition(float position);
    }

    private final Target mTarget;
    private boolean mFinished;

    public OplusAnimatorFallback(Target target) {
        mTarget = target;
        setFloatValues(0f, 1f);
        setRepeatCount(INFINITE);
        addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
                mFinished = false;
                if (!mTarget.isRunning()) {
                    mTarget.start();
                }
            }

            @Override
            public void onAnimationCancel(Animator animation) {
                mFinished = true;
                mTarget.cancel();
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (!mFinished) {
                    mFinished = true;
                    mTarget.end();
                }
            }
        });
        addUpdateListener(animation -> {
            if (!mFinished && mTarget.doFrame(AnimationUtils.currentAnimationTimeMillis())) {
                mFinished = true;
                end();
            }
        });
    }

    public void animateToFinalPosition(float position) {
        mTarget.animateToFinalPosition(position);
        if (!isStarted()) {
            start();
        }
    }
}
