package android.inputmethodservice;

@android.annotation.Hide
public interface IRemoteInputConnectionExt {
    default com.android.internal.inputmethod.IRemoteInputConnection getIRemoteInputConnection() {
        return null;
    }
    default void onUpdateEditorToolType(int arg0) {
    }
    default void setIRemoteInputConnection(com.android.internal.inputmethod.IRemoteInputConnection arg0) {
    }
}
