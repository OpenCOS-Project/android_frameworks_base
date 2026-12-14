package android.app.dialog;

@android.annotation.Hide
public interface IAlertControllerExt {
    default android.view.View getConvertView(android.view.View arg0, int arg1, int arg2) {
        return null;
    }
    default int getDialogType() {
        return 0;
    }
    default void init(android.content.Context arg0, android.content.DialogInterface arg1, android.view.Window arg2) {
    }
    default boolean isCenterDialog() {
        return false;
    }
    default boolean isMessageNeedScroll() {
        return false;
    }
    default boolean isOplusStyle(android.content.Context arg0) {
        return false;
    }
    default int selectContentView() {
        return 0;
    }
    default void setDialogType(int arg0) {
    }
    default void setMessageNeedScroll(boolean arg0) {
    }
    default void setupButtons(android.view.ViewGroup arg0) {
    }
    default void setupContent(android.view.ViewGroup arg0) {
    }
    default void setupView() {
    }
}
