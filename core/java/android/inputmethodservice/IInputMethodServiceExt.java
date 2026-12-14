package android.inputmethodservice;

@android.annotation.Hide
public interface IInputMethodServiceExt {
    default boolean canPredictiveBackIme() {
        return false;
    }
    default int getNavHeight() {
        return 0;
    }
    default void hookOnColorChange(android.net.Uri arg0) {
    }
    default void hookOnCreate(android.database.ContentObserver arg0, android.content.Context arg1) {
    }
    default void hookOnDestroy() {
    }
    default boolean isFoldDisplayOpen() {
        return false;
    }
    default boolean isShouldUseLandImeForPs(android.view.inputmethod.EditorInfo arg0) {
        return false;
    }
    default void onAppPrivateCommand(java.lang.String arg0, android.os.Bundle arg1) {
    }
    default void onConfigurationChanged(android.content.res.Configuration arg0) {
    }
    default android.view.inputmethod.InputConnection onDispatchStartInput(android.view.inputmethod.InputConnection arg0, com.android.internal.inputmethod.IInputMethod.StartInputParams arg1) {
        return null;
    }
    default boolean onDumpSystem(java.io.FileDescriptor arg0, java.io.PrintWriter arg1, java.lang.String[] arg2) {
        return false;
    }
    default void onEditorInfoUpdate(android.view.inputmethod.EditorInfo arg0) {
    }
    default void onInsetsComputed(android.inputmethodservice.InputMethodService.Insets arg0) {
    }
    default boolean onInterceptAppPrivateCommand(java.lang.String arg0, android.os.Bundle arg1) {
        return false;
    }
    default void onInvalidateInput(android.view.inputmethod.EditorInfo arg0, com.android.internal.inputmethod.IRemoteInputConnection arg1, int arg2) {
    }
    default void onWindowShown() {
    }
    default void setInputMethodUxEnabled(java.lang.String arg0) {
    }
    default boolean shouldShowImeWithHardKeyboard() {
        return false;
    }
    default void updateExclusionRects(java.util.List arg0) {
    }
    default void updateExtractViewStyle(android.view.View arg0) {
    }
    default int updateNavButtonFlags(int arg0) {
        return 0;
    }
    default void updateNavTouchableRect(android.graphics.Rect arg0) {
    }
    default void updateNavigationBarFrame(android.view.ViewGroup arg0) {
    }
    public interface IStaticExt {
        default java.lang.String getNavBarConfig() {
            return null;
        }
        default void logDebug(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        }
        default void logDebugIme(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        }
        default void logMethodCallers(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        }
        default void setAsyncBinderUxEnabled(boolean arg0, java.lang.String arg1) {
        }
        default void setInputMethodUxEnabled(java.lang.String arg0) {
        }
    }
}
