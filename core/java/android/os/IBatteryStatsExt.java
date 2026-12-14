package android.os;

@android.annotation.Hide
public interface IBatteryStatsExt {
    default void finishStoreAndDumpItemLocked() {
    }
    default android.content.Context getContext() {
        return null;
    }
    default int[] noteConnectivityChangedLocked(int arg0, java.lang.String arg1, int arg2, int arg3, int arg4) {
        return null;
    }
    default int[] notePhoneDataConnectionStateLocked(int arg0, boolean arg1, int arg2, int arg3, int arg4) {
        return null;
    }
    default void prepareStoreAndDumpItemLocked() {
    }
    default void printStoredHistoryItemLocked(java.io.PrintWriter arg0, long arg1, boolean arg2, boolean arg3, android.os.BatteryStats.HistoryPrinter arg4) {
    }
    default void registerRomUpdate() {
    }
    default void reportDailyProto() {
    }
    default void setContext(android.content.Context arg0) {
    }
    default void setInBatteryStatsImplInstance(java.lang.Object arg0) {
    }
    default void setSortItemsLocked(boolean arg0) {
    }
    default boolean shouldSortItemsLocked() {
        return false;
    }
    default void storeHistoryItemLocked(java.io.PrintWriter arg0, android.os.BatteryStats.HistoryItem arg1, long arg2, boolean arg3, boolean arg4, android.os.BatteryStats.HistoryPrinter arg5) {
    }
    public interface IStaticExt {
        default boolean haveNetworkMode(java.io.PrintWriter arg0, boolean arg1, long arg2, long arg3) {
            return false;
        }
    }
}
