package com.android.internal.app.procstats;

@android.annotation.Hide
public interface IAssociationStateExt {
    default void commitStateTime(long arg0) {
    }
    default void dump(java.io.PrintWriter arg0) {
    }
    default java.lang.String getAdjDurationsSummary() {
        return null;
    }
    default void init(com.android.internal.app.procstats.AssociationState arg0, com.android.internal.app.procstats.ProcessState arg1, com.android.internal.app.procstats.AssociationState.SourceKey arg2) {
    }
    default void mergeAdjStatsFrom(com.android.internal.app.procstats.IAssociationStateExt arg0) {
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void resetAdjMonitorSafely(long arg0) {
    }
    default boolean skipStopActiveCheck(int arg0, int arg1) {
        return false;
    }
    default void startAdjActive(long arg0) {
    }
    default void stopAdjActive(long arg0) {
    }
    default void stopTrackingAdjSource() {
    }
    default void trackAdjSource(java.lang.String arg0, java.lang.String arg1, int arg2, int arg3, long arg4, java.lang.String arg5) {
    }
    default void updateTrackingAdjActiveLocked(long arg0, int arg1, java.lang.String arg2, java.lang.String arg3) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
