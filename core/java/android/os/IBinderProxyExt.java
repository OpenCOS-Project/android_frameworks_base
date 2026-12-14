package android.os;

@android.annotation.Hide
public interface IBinderProxyExt {
    default void checkTooManyDeathRecipient(int arg0, boolean arg1) {
    }
    default boolean isPerfMonitorEnable() {
        return false;
    }
    default void onBinderCall(int arg0, java.lang.Throwable arg1) {
    }
    default int overrideFlags(int arg0, int arg1) {
        return 0;
    }
    default void setFlagOverrideFunction(java.util.function.IntBinaryOperator arg0) {
    }
    default void traceBegin(android.os.IBinder arg0, int arg1, int arg2) {
    }
    default void traceEnd(int arg0) {
    }
    default boolean transact(android.os.IBinder arg0, int arg1, android.os.Parcel arg2, android.os.Parcel arg3, int arg4) {
        return false;
    }
    default void transactEnd(int arg0, int arg1) {
    }
}
