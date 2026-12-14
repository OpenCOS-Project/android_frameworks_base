package system.ext.loader.core;

@android.annotation.Hide
public class ExtRegistry {
    private static final java.util.Map EXT_CREATORS = new java.util.HashMap();

    public ExtRegistry() {
    }

    public static system.ext.loader.core.ExtCreator getExt(java.lang.Class arg0) {
        return (system.ext.loader.core.ExtCreator) EXT_CREATORS.get(arg0);
    }

    public static void registerExt(java.lang.Class arg0,
            system.ext.loader.core.ExtCreator arg1) {
        EXT_CREATORS.put(arg0, arg1);
    }

    public static int size() {
        return EXT_CREATORS.size();
    }
}
