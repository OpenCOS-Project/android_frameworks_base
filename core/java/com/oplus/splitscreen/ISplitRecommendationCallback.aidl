package com.oplus.splitscreen;

/** @hide */
interface ISplitRecommendationCallback {
    oneway void onConfirmed();
    void onCanceled();
}
