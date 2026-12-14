package android.content;

@android.annotation.Hide
public interface IPendingResultExt {
    default void finishNotOrderReceiver(android.os.IBinder arg0, int arg1, java.lang.String arg2, android.os.Bundle arg3, boolean arg4) {
    }
    default boolean getOrder() {
        return false;
    }
    default void oplusFinishReceiver(android.os.IBinder arg0, int arg1, int arg2) {
    }
    default void setBroadcastState(int arg0, int arg1) {
    }
    default void setHascode(int arg0) {
    }
    default void setOrder(boolean arg0) {
    }
}
