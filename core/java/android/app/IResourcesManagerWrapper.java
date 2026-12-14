package android.app;

@android.annotation.Hide
public interface IResourcesManagerWrapper {
    default void dumpActivityResources(android.util.IndentingPrintWriter arg0) {
    }
    default java.util.ArrayList getResourceReferences() {
        return null;
    }
    default android.util.ArrayMap getResourcesImplMap() {
        return null;
    }
}
