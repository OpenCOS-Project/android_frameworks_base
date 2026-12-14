package android.widget;

@android.annotation.Hide
public interface IEditorTouchStateExt {
    default boolean hookIsMouse(boolean arg0) {
        return false;
    }
}
