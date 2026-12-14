package android.app.backup;

@android.annotation.Hide
public interface IBackupAgentExt {
    default java.lang.String getExternalRootDomainToken() {
        return null;
    }
    default void handleOplusExternalRootDomain(java.lang.String arg0, java.util.Map arg1, java.util.Set arg2, android.util.ArraySet arg3, android.app.backup.FullBackupDataOutput arg4) {
    }
    default void parseOplusBackupScheme(android.app.backup.FullBackup.BackupScheme arg0, android.app.backup.FullBackupDataOutput arg1) {
    }
    default void registerToken(android.app.backup.FullBackupDataOutput arg0, int arg1) {
    }
}
