package android.app;

@android.annotation.Hide
public interface IDexLoadReporterWrapper {
    default boolean isSecondaryDexFile(java.lang.String arg0) {
        return false;
    }
    default boolean isSecondaryDexFile(java.lang.String arg0, java.lang.String[] arg1) {
        return false;
    }
}
