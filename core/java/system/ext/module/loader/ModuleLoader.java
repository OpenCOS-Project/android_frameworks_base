package system.ext.module.loader;

@android.annotation.Hide
public class ModuleLoader {
    private static final boolean DEFAULT_DEBUG_CREATE = false;
    private static final boolean DEFAULT_DEBUG_DUMMY = false;
    protected ModuleLoader() {
    }
    public static java.lang.Object dummy(java.lang.Class arg0) {
        return null;
    }
    public static java.lang.Object dummy(java.lang.Class arg0, boolean arg1) {
        return null;
    }
    public static java.lang.Object dummy(java.lang.Class arg0, boolean arg1, java.lang.String arg2) {
        return null;
    }
    public static system.ext.module.loader.ModuleLoader.Builder type(java.lang.Class arg0) {
        return null;
    }
    public static class Builder {
        protected java.lang.Object mBase;
        protected boolean mDebugCreate;
        protected boolean mDebugDummy;
        protected system.ext.module.loader.ModuleCreator.DummyCreator mDummyCreator;
        protected boolean mEnableDummy;
        protected java.lang.Class mExtClass;
        protected java.lang.String mJarName;
        private java.lang.ClassLoader mLoader;
        protected java.lang.String mLogTag;
        protected com.oplus.module.loader.Module mModule;
        protected java.lang.String mModuleName;
        private system.ext.module.loader.ModuleRegistry mModuleRegistry;
        protected Builder() {
        }
        private java.lang.Object create(system.ext.module.loader.ModuleRegistry arg0) {
            return null;
        }
        private system.ext.module.loader.ModuleRegistry getRegistry() {
            return null;
        }
        private void log(boolean arg0, java.lang.Class arg1, java.lang.String arg2) {
        }
        public system.ext.module.loader.ModuleLoader.Builder base(java.lang.Object arg0) {
            return this;
        }
        public java.lang.Object create() {
            return null;
        }
        public system.ext.module.loader.ModuleLoader.Builder enableDebug(boolean arg0, system.ext.module.loader.ModuleDebug arg1) {
            return this;
        }
        public system.ext.module.loader.ModuleLoader.Builder enableDummy(boolean arg0) {
            return this;
        }
        public system.ext.module.loader.ModuleLoader.Builder jarName(java.lang.String arg0) {
            return this;
        }
        public system.ext.module.loader.ModuleLoader.Builder module(com.oplus.module.loader.Module arg0) {
            return this;
        }
        public system.ext.module.loader.ModuleLoader.Builder moduleName(java.lang.String arg0) {
            return this;
        }
        public system.ext.module.loader.ModuleLoader.Builder registerDummy(system.ext.module.loader.ModuleCreator.DummyCreator arg0) {
            return this;
        }
        public system.ext.module.loader.ModuleLoader.Builder type(java.lang.Class arg0) {
            return this;
        }
    }
}
