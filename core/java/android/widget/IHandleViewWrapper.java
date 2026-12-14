package android.widget;

@android.annotation.Hide
public interface IHandleViewWrapper {
    int HANDLE_TYPE_INSERTION_HANDLE = -1;
    default android.widget.Editor getEditor() {
        return null;
    }
    default android.widget.IHandleViewExt getHandleViewExt() {
        return null;
    }
    default int getPositionX() {
        return 0;
    }
    default int getPositionY() {
        return 0;
    }
    default void notifyMagnifierPosition(int arg0, int arg1) {
    }
    default void setPositionX(int arg0) {
    }
    default void setPositionY(int arg0) {
    }
}
