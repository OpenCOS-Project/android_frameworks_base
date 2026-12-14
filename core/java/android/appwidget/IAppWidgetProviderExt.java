package android.appwidget;

@android.annotation.Hide
public interface IAppWidgetProviderExt {
    default boolean hookUpdateWidgetWhileScreenOff(android.content.Context arg0) {
        return false;
    }
}
