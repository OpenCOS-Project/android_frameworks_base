package android.content.pm;

@android.annotation.Hide
public interface IRegisteredServicesCacheExt {
    default boolean enableLoadingReduction() {
        return false;
    }
    default android.content.pm.IRegisteredServicesCacheExt.ServiceMapBuilder getBuilder(android.content.pm.RegisteredServicesCache arg0) {
        return null;
    }
    public interface ServiceMapBuilder {
        default java.util.Map buildServicesMapLocked(int arg0, int[] arg1, android.content.Intent arg2) {
            return null;
        }
    }
}
