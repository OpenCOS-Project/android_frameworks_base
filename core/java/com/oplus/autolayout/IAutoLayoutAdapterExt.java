package com.oplus.autolayout;

@android.annotation.Hide
public interface IAutoLayoutAdapterExt {
    default void attachViewPagerToWindow(android.view.View view) {
    }

    default boolean checkFindItemPositions(Object manager, int[] positions) {
        return false;
    }

    default int[] findFirstCompletelyVisibleItemPositions(Object manager, int[] positions) {
        return positions;
    }

    default int[] findFirstVisibleItemPositions(Object manager, int[] positions) {
        return positions;
    }

    default int[] findLastCompletelyVisibleItemPositions(Object manager, int[] positions) {
        return positions;
    }

    default int[] findLastVisibleItemPositions(Object manager, int[] positions) {
        return positions;
    }

    default void getItemOffsets(android.graphics.Rect outRect, android.view.View view,
            android.view.View parent, Object state) {
    }

    default int getSpanSize(Object manager, int spanSize) {
        return spanSize;
    }

    default void onAttachedToWindow(android.view.View view, Object adapter) {
    }

    default void onTinkerSuccess(Object context) {
    }

    default android.util.DisplayMetrics setDisplayMetrics(android.util.DisplayMetrics metrics) {
        return metrics;
    }
}
