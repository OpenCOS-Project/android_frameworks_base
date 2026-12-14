package com.android.internal.app.procstats;

@android.annotation.Hide
public interface IProcessStateExt {
    default java.lang.String getAdjDurationsSummary(com.android.internal.app.procstats.ProcessState arg0) {
        return null;
    }
    default java.lang.String getAdjSource() {
        return null;
    }
    default java.lang.String getAdjType() {
        return null;
    }
    default int getCurAdj() {
        return 0;
    }
    default void setAdjState(int arg0, java.lang.String arg1, java.lang.String arg2) {
    }
}
