package android.telephony.data;

@android.annotation.Hide
public interface IApnSettingExt {
    default boolean oemEqualsProfileId(int arg0, int arg1) {
        return false;
    }
    default int oemGetApnTypesBitmaskFromString(java.lang.String arg0, java.lang.String arg1) {
        return 0;
    }
    default android.util.ArrayMap oemGetSliceApnTypeIntMap() {
        return null;
    }
    default android.util.ArrayMap oemGetSliceApnTypeStringMap() {
        return null;
    }
    default boolean oemMergeApnIgnoreProtocolType(android.telephony.data.ApnSetting arg0, android.telephony.data.ApnSetting arg1) {
        return false;
    }
    default boolean oemMergeApnIgnoreUserPasswordAuthType(android.telephony.data.ApnSetting arg0, android.telephony.data.ApnSetting arg1) {
        return false;
    }
}
