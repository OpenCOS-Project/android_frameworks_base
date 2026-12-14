package system.ext.loader.core;

@android.annotation.Hide
public interface ExtCreator {
    default java.lang.Object createExtWith(java.lang.Object arg0) {
        return null;
    }
}
