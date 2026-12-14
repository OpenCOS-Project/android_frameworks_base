package android.view;

@android.annotation.Hide
public interface IWindowExt {
    default int getColorMode(int arg0) {
        return 0;
    }
    default void setCloseOnTouchOutForFlexible(boolean arg0) {
    }
}
