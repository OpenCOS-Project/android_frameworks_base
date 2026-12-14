package android.app;

@android.annotation.Hide
public interface INotificationExt {
    default boolean isTotalCustom(android.app.Notification arg0) {
        return false;
    }
}
