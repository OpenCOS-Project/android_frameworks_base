package android.view.inputmethod;

@android.annotation.Hide
public interface IInputMethodManagerExt {
    default int adjustStartInputFlags(android.view.View arg0, android.view.inputmethod.EditorInfo arg1, int arg2, boolean arg3) {
        return 0;
    }
    default void attachInfoToEditorInfo(android.view.inputmethod.EditorInfo arg0) {
    }
    default boolean canPredictiveBackIme() {
        return false;
    }
    default android.graphics.RectF convertArea(android.graphics.RectF arg0) {
        return null;
    }
    default android.graphics.PointF convertPoint(android.graphics.PointF arg0) {
        return null;
    }
    default android.view.animation.Interpolator getAlphaInterpolator(boolean arg0) {
        return null;
    }
    default android.view.animation.Interpolator getInsetsInterpolator(boolean arg0) {
        return null;
    }
    default void getZoomWindowMatrix(android.view.inputmethod.CursorAnchorInfo arg0) {
    }
    default void hookUpdateCursorAnchorInfo(android.view.inputmethod.CursorAnchorInfo arg0) {
    }
    default boolean ignoreFinishInput(int arg0) {
        return false;
    }
    default boolean interceptStartInput(int arg0) {
        return false;
    }
    default boolean needForceNewFocus() {
        return false;
    }
    default boolean onCallShowBeforeCheckFocus(android.view.View arg0) {
        return false;
    }
    default boolean onCallShowImeInsetsByApp() {
        return false;
    }
    default void onCreateInputConnection(android.view.inputmethod.RemoteInputConnectionImpl arg0) {
    }
    default boolean onDumpSystem(java.io.FileDescriptor arg0, java.io.PrintWriter arg1, java.lang.String[] arg2) {
        return false;
    }
    default void onInvalidateInput(android.view.inputmethod.EditorInfo arg0, com.android.internal.inputmethod.IRemoteInputConnection arg1, int arg2) {
    }
    default void onStartInput(int arg0, java.lang.String arg1) {
    }
    default void onStartInputResult(int arg0, int arg1, java.lang.String arg2) {
    }
    default void onStartStylusHandwriting(android.view.View arg0) {
    }
    default void onViewRootTouchEvent(android.view.ViewRootImpl arg0, android.view.MotionEvent arg1, boolean arg2) {
    }
    default void updateCurrentRootView(android.view.ViewRootImpl arg0) {
    }
    default void updateCursorAnchorInfoToSynergy(android.view.inputmethod.CursorAnchorInfo arg0) {
    }
    public interface IStaticExt {
        default android.view.inputmethod.InputMethodManager getInstanceForDisplay(int arg0) {
            return null;
        }
        default boolean isMultiAppUserId(int arg0) {
            return false;
        }
        default boolean isPhoneDisplay(android.content.Context arg0) {
            return false;
        }
        default boolean isShowSoftInputEnabled() {
            return false;
        }
        default void logDebug(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        }
        default void logDebugIme(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        }
        default void logMethodCallers(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        }
        default void onCancelShow(android.view.inputmethod.ImeTracker.Token arg0) {
        }
        default void onEndShow(android.view.inputmethod.ImeTracker.Token arg0) {
        }
        default void onRequestShow(android.view.inputmethod.ImeTracker.Token arg0) {
        }
        default void setAsyncBinderUxEnabled(boolean arg0, java.lang.String arg1) {
        }
    }
}
