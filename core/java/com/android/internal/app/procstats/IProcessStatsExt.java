package com.android.internal.app.procstats;

@android.annotation.Hide
public interface IProcessStatsExt {
    default void updateTrackingAdjActiveLocked(long arg0, com.android.internal.app.procstats.AssociationState.SourceState arg1) {
    }
}
