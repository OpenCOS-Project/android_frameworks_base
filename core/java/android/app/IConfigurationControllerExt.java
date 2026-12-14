package android.app;

@android.annotation.Hide
public interface IConfigurationControllerExt {
    default void handleConfigurationChangedBeforeApplyResource(android.app.Application arg0, android.content.res.Configuration arg1) {
    }
    default boolean handleStateCheck(java.lang.String arg0, android.content.res.Configuration arg1, android.content.res.Configuration arg2) {
        return false;
    }
    default void hookConfigChangeForLocale(android.content.Context arg0, android.content.res.Configuration arg1) {
    }
    default android.content.res.Configuration hookHandleConfigurationChanged(android.app.Application arg0, android.content.res.Configuration arg1) {
        return null;
    }
    default boolean hookHandleConfigurationChanged(android.app.Application arg0, android.content.res.Configuration arg1, int arg2, android.content.res.Configuration arg3) {
        return false;
    }
    default void hookHandleConfigurationChangedForBracket(android.app.Application arg0, android.content.res.Configuration arg1, android.content.res.Configuration arg2) {
    }
    default boolean loggingWhenFolding(android.content.res.Configuration arg0, android.app.ActivityThreadInternal arg1) {
        return false;
    }
    default void updateFoldStateForApplication() {
    }
}
