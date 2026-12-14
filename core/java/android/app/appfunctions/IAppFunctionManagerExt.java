package android.app.appfunctions;

@android.annotation.Hide
public interface IAppFunctionManagerExt {
    java.lang.String TAG = "IAppFunctionManagerExt";
    default boolean isAppFunctionEnabled() {
        return false;
    }
}
