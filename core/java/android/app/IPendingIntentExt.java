package android.app;

@android.annotation.Hide
public interface IPendingIntentExt {
    default boolean hasStartActivityCallBack(android.app.PendingIntent arg0) {
        return false;
    }
}
