package android.view.inputmethod;

@android.annotation.Hide
public interface IInputMethodManagerWrapper {
    default com.android.internal.inputmethod.IInputMethodClient getClient() {
        return null;
    }
    default java.lang.String getCurId() {
        return null;
    }
    default android.view.inputmethod.IInputMethodManagerExt getExtImpl() {
        return null;
    }
    default android.view.View getNextServedView() {
        return null;
    }
    default boolean isWaitingImeSession() {
        return false;
    }
    default void onPostWindowGainedFocus() {
    }
    default void restartInput() {
    }
}
