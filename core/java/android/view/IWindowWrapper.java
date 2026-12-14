package android.view;

@android.annotation.Hide
public interface IWindowWrapper {
    default android.view.IWindowExt getExtImpl() {
        return null;
    }
    default boolean isSetCloseOnTouchOutside() {
        return false;
    }
    default void setCloseOnTouchOutside(boolean arg0) {
    }
}
