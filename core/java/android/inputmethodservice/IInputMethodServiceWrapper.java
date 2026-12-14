package android.inputmethodservice;

@android.annotation.Hide
public interface IInputMethodServiceWrapper {
    default android.inputmethodservice.IInputMethodServiceExt getExtImpl() {
        return null;
    }
    default void resetStateForNewConfiguration() {
    }
    default void setNavButtonFlags(int arg0) {
    }
}
