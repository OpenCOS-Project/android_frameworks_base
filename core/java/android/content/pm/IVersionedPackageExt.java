package android.content.pm;

@android.annotation.Hide
public interface IVersionedPackageExt {
    int DELETE_PACKAGE_MULTI_SYSTEM_FLAG = 1;
    default int getCallPid() {
        return 0;
    }
    default int getCallUid() {
        return 0;
    }
    default int getDeleteFlag() {
        return 0;
    }
    default void setCallInfo(int arg0, int arg1) {
    }
    default void setDeleteFlag(int arg0) {
    }
}
