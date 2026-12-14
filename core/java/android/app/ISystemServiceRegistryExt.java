package android.app;

@android.annotation.Hide
public interface ISystemServiceRegistryExt {
    public interface IStaticExt {
        default byte checkAppPackageName(byte arg0) {
            return 0;
        }
        default void registerService() {
        }
    }
}
