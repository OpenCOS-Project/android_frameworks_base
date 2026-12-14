package android.view;

@android.annotation.Hide
public interface ISurfaceControlExt {
    default void dump(java.io.PrintWriter writer, String prefix) {
    }

    default int getSurfaceControlType() {
        return -1;
    }
}
