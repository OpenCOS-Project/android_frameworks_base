package android.os;

@android.annotation.Hide
public interface IStrictModeWrapper {
    default void disable(android.os.StrictMode.ThreadPolicy.Builder arg0, int arg1) {
    }
    default void enable(android.os.StrictMode.ThreadPolicy.Builder arg0, int arg1) {
    }
    default int getThreadPolicyMask() {
        return 0;
    }
    default boolean isCustomSlowCallEnable() {
        return false;
    }
    default void startHandlingViolationException(android.os.strictmode.Violation arg0) {
    }
    default boolean tooManyViolationsThisLoop() {
        return false;
    }
}
