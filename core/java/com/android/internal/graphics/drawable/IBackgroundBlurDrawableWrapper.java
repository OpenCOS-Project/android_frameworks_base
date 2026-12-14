package com.android.internal.graphics.drawable;

@android.annotation.Hide
public interface IBackgroundBlurDrawableWrapper {
    IBackgroundBlurDrawableExt getExtImpl();

    default BackgroundBlurDrawable.Aggregator getAggregator() {
        return null;
    }

    default void updatePathWhenWeightChange() {
    }
}
