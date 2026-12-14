package android.app;

@android.annotation.Hide
public interface INotificationManagerExt {
    default void fixTotalCustom(android.app.Notification arg0) {
    }
    default java.lang.String formatReason(java.lang.String arg0, java.lang.String arg1) {
        return null;
    }
}
