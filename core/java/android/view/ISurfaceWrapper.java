package android.view;

@android.annotation.Hide
public interface ISurfaceWrapper {
    default java.lang.Object getLock() {
        return null;
    }
    default long getNativeObject() {
        return 0L;
    }
    default android.view.ISurfaceExt getSurfaceExt() {
        return null;
    }
    default void updateSurfaceControl() {
    }
}
