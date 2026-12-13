package com.oplus.screenshot;

import android.content.Context;

/** @hide */
public interface OplusLongshotViewBase {
    boolean canLongScroll();

    int computeLongScrollExtent();

    int computeLongScrollOffset();

    int computeLongScrollRange();

    boolean findViewsLongshotInfo(OplusLongshotViewInfo info);

    Context getContext();

    boolean isLongshotVisibleToUser();
}
