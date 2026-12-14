package android.content.pm;

@android.annotation.Hide
public interface IPackageUserStateExt {
    java.lang.String ATTR_PENDING_DATA_MIG = "pendingDataMig";
    default int getFreezeFlag() {
        return 0;
    }
    default int getFreezeState() {
        return 0;
    }
    default java.lang.String getNameForLastDistractionFlagsChanger() {
        return null;
    }
    default boolean getOplusHideState() {
        return false;
    }
    default int getUidForLastDistractionFlagsChanger() {
        return 0;
    }
    default boolean ignorePackageDisabledInIsEnabled(int arg0, long arg1) {
        return false;
    }
    default boolean isPendingDataMig() {
        return false;
    }
    default void setExtraData(android.content.pm.IPackageUserStateExt arg0) {
    }
    default void setFreezeFlag(int arg0) {
    }
    default void setFreezeState(int arg0) {
    }
    default void setLastDistractionFlagsChanger(java.lang.String arg0, int arg1) {
    }
    default void setOplusHideState(boolean arg0) {
    }
    default void setPendingDataMig(boolean arg0) {
    }
}
