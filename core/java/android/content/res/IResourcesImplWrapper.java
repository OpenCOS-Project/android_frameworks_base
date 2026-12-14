package android.content.res;

@android.annotation.Hide
public interface IResourcesImplWrapper {
    default android.util.LongSparseArray getPreloadedColorDrawables() {
        return null;
    }
    default android.util.LongSparseArray getPreloadedComplexColors() {
        return null;
    }
    default android.util.LongSparseArray getPreloadedDrawables() {
        return null;
    }
}
