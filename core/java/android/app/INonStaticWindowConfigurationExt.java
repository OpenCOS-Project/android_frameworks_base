package android.app;

@android.annotation.Hide
public interface INonStaticWindowConfigurationExt {
    default java.lang.String dumpTypeInfo() {
        return null;
    }
    default int getConfigurationType() {
        return 0;
    }
    default boolean getIsDisplayAreaConfigType() {
        return false;
    }
    default boolean getIsWpcHomeType() {
        return false;
    }
    default void logoutTypeInfo(int arg0) {
    }
    default void markConfigurationType(java.lang.String arg0) {
    }
}
