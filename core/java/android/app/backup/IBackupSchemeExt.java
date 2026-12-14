package android.app.backup;

@android.annotation.Hide
public interface IBackupSchemeExt {
    default java.lang.String[] convertFilterRule(java.lang.String arg0) {
        return null;
    }
    default java.io.File getExternalRootDir() {
        return null;
    }
    default java.lang.String getExternalRootDirCanonicalPathOrNull() {
        return null;
    }
    default java.lang.String getExternalRootDomain() {
        return null;
    }
    default java.lang.String getExternalRootDomainToken() {
        return null;
    }
    default void initExternalRootDir(android.content.Context arg0) {
    }
    default boolean isExternalRootDomain(java.lang.String arg0) {
        return false;
    }
    default boolean isExternalRootDomainToken(java.lang.String arg0) {
        return false;
    }
}
