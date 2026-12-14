package android.content;

@android.annotation.Hide
public interface IIntentFilterExt {
    int STICKY_BROADCAST_POLICY_DEFAULT = 0;
    int STICKY_BROADCAST_POLICY_DONOTBR = -1;
    int STICKY_BROADCAST_POLICY_NEEDBR = 1;
    default void copy(android.content.IIntentFilterExt arg0) {
    }
    default void createFromParcel(android.os.Parcel arg0) {
    }
    default android.util.ArrayMap getOplusActionFilterMap() {
        return null;
    }
    default int getOriginPriority() {
        return 0;
    }
    default int getStickyBroadcastDeliveryPolicy(java.lang.String arg0) {
        return 0;
    }
    default android.util.ArrayMap getStickyBroadcastDeliveryPolicyMap() {
        return null;
    }
    default void hookAddCategory(java.lang.String arg0) {
    }
    default void limitPriority() {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
