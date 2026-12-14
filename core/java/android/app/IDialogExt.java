package android.app;

@android.annotation.Hide
public interface IDialogExt {
    int LOG_LEVEL_DEBUG = 1;
    int LOG_LEVEL_VERBOSE = 2;
    default void changeDarkAlgorithmType(android.view.View arg0, int arg1) {
    }
    default void hookAddAccessibilityTitle(android.view.WindowManager.LayoutParams arg0) {
    }
    default void logEvent(int arg0, java.lang.String arg1, android.view.KeyEvent arg2, java.lang.String arg3) {
    }
}
