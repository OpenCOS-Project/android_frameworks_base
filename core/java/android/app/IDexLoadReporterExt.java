package android.app;

@android.annotation.Hide
public interface IDexLoadReporterExt {
    default void init() {
    }
    default boolean mayDisableDexVerify(java.lang.String arg0) {
        return false;
    }
}
