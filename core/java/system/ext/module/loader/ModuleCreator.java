package system.ext.module.loader;

@android.annotation.Hide
public interface ModuleCreator {
    default java.lang.Object create(java.lang.Object arg0) {
        return null;
    }
    public interface DummyCreator {
        default java.lang.Object create() {
            return null;
        }
    }
}
