package com.android.internal.app;

@android.annotation.Hide
public interface IChooserActivityWrapper {
    default android.view.ViewGroup getCreateContentPreviewView(android.view.ViewGroup arg0) {
        return null;
    }
    default java.lang.Object getNearbySharingTarget(android.content.Intent arg0) {
        return null;
    }
    default void hideStickyContentPreview() {
    }
    default boolean shouldNearbyShareBeFirstInRankedRow() {
        return false;
    }
}
