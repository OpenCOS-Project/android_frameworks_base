package android.content.pm;

@android.annotation.Hide
public interface ILauncherAppsExt {
    default boolean hasPendingIntentCallBack(android.content.ComponentName arg0, android.os.Bundle arg1) {
        return false;
    }
}
