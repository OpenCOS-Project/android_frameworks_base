package system.ext.module.loader;

@android.annotation.Hide
public class ModuleRegistry {
    private static final java.lang.String TAG = "ModuleRegistry";
    private java.lang.ClassLoader mClassLoader;
    private java.util.Map mCreators;
    private java.lang.String mDefaultSearchPath;
    private java.lang.String mDexPath;
    private boolean mInitialized;
    private java.util.List mRegistryNames;
    private ModuleRegistry(java.lang.String arg0, java.lang.String arg1, java.lang.ClassLoader arg2) {
    }
    public system.ext.module.loader.ModuleCreator getExt(java.lang.String arg0) {
        return null;
    }
    public void initialize() {
    }
    public void registerExt(java.lang.Class arg0, system.ext.module.loader.ModuleCreator arg1) {
    }
    public void registerExt(java.lang.String arg0, system.ext.module.loader.ModuleCreator arg1) {
    }
    public int size() {
        return 0;
    }
}
