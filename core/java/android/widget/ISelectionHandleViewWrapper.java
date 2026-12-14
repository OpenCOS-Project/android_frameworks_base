package android.widget;

@android.annotation.Hide
public interface ISelectionHandleViewWrapper extends android.widget.IHandleViewWrapper {
    default int getHandleType() {
        return 0;
    }
    default boolean isStartHandle() {
        return false;
    }
    default void setHandleType(int arg0) {
    }
    default void setSwapCallback(java.lang.Runnable arg0) {
    }
}
