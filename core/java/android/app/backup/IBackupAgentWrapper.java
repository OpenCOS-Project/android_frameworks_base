package android.app.backup;

@android.annotation.Hide
public interface IBackupAgentWrapper {
    default void applyXmlFiltersAndDoFullBackupForDomain(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2, java.util.Set arg3, android.util.ArraySet arg4, android.app.backup.FullBackupDataOutput arg5) {
    }
    default android.app.backup.IBackupAgentExt getExtImpl() {
        return null;
    }
}
