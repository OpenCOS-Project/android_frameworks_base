package android.app.backup;

@android.annotation.Hide
public interface IBackupSchemeWrapper {
    default java.io.File extractCanonicalFile(java.io.File arg0, java.lang.String arg1) {
        return null;
    }
    default int getBackupDestination() {
        return 0;
    }
    default java.io.File getDirectoryForCriteriaDomain(java.lang.String arg0) {
        return null;
    }
    default android.app.backup.IBackupSchemeExt getExtImpl() {
        return null;
    }
    default java.lang.String getTokenForXmlDomain(java.lang.String arg0) {
        return null;
    }
}
