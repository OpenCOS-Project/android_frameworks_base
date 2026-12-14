package android.app;

@android.annotation.Hide
public interface IApplicationLoadersWrapper {
    default java.lang.ClassLoader cacheClassLoaderIfAbsent(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.ClassLoader arg2) {
        return null;
    }
}
