package android.os;

@android.annotation.Hide
public interface IBatteryStatsWrapper {
    default void dumpDailyLevelStepSummary(java.io.PrintWriter arg0, java.lang.String arg1, java.lang.String arg2, android.os.BatteryStats.LevelStepTracker arg3, java.lang.StringBuilder arg4, int[] arg5) {
    }
    default boolean dumpDurationSteps(java.io.PrintWriter arg0, java.lang.String arg1, java.lang.String arg2, android.os.BatteryStats.LevelStepTracker arg3, boolean arg4) {
        return false;
    }
}
