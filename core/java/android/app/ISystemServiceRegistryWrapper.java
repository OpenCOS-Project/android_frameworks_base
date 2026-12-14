package android.app;

@android.annotation.Hide
public interface ISystemServiceRegistryWrapper {
    default void registerService(java.lang.String arg0, java.lang.Class arg1, android.app.SystemServiceRegistry.ServiceFetcher arg2) {
    }
}
