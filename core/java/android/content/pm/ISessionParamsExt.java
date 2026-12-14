package android.content.pm;

@android.annotation.Hide
public interface ISessionParamsExt {
    default void baseWriteToParcel(android.os.Parcel arg0) {
    }
    default void copyFrom(android.content.pm.ISessionParamsExt arg0) {
    }
    default java.lang.Boolean getAllowArchive() {
        return null;
    }
    default java.util.List getBroadcastRestrictedAllowList() {
        return null;
    }
    default int getBroadcastRestrictedPolicy() {
        return 0;
    }
    default int getDexoptFlag() {
        return 0;
    }
    default int getExtraInstallFlags() {
        return 0;
    }
    default java.lang.String getExtraSessionInfo() {
        return null;
    }
    default void initFromParcel(android.os.Parcel arg0) {
    }
    default void setAllowArchive(java.lang.Boolean arg0) {
    }
    default void setBroadcastRestrictedPolicy(int arg0, java.util.List arg1) {
    }
    default void setDexoptFlag(int arg0) {
    }
    default void setExtraInstallFlags(int arg0) {
    }
    default void setExtraSessionInfo(java.lang.String arg0) {
    }
}
