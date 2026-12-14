package android.app.dialog;

@android.annotation.Hide
public interface IAlertParamsExt {
    default android.view.View getConvertView(android.view.View arg0, int arg1, int arg2) {
        return null;
    }
    default android.widget.ListAdapter getHookAdapter(android.content.Context arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, java.lang.CharSequence[] arg3) {
        return null;
    }
    default void hookAlertParaApply(android.app.dialog.IAlertControllerExt arg0) {
    }
    default boolean needHookAdapter(boolean arg0, boolean arg1) {
        return false;
    }
    default void setDialogType(int arg0) {
    }
    default void setItems(java.lang.CharSequence[] arg0) {
    }
    default void setListStyle(android.widget.ListView arg0, boolean arg1, boolean arg2) {
    }
    default void setMessageNeedScroll(boolean arg0) {
    }
    default void setOnClickListener(android.content.DialogInterface.OnClickListener arg0) {
    }
    default void setSummaries(java.lang.CharSequence[] arg0) {
    }
}
