package android.app.dialog;

@android.annotation.Hide
public interface IOplusAlertDialogBuilderExt {
    default android.app.AlertDialog.Builder getBottomBuilder(android.content.Context arg0) {
        return null;
    }
    default android.app.AlertDialog.Builder getCenterBuilder(android.content.Context arg0) {
        return null;
    }
}
