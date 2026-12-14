package android.os;

@android.annotation.Hide
public final class SimpleTrace {
    private static final boolean IS_LIGHT_OS = false;
    private static final boolean IS_PREVERISON = false;
    private static final boolean IS_VOTE_PREFERRED = false;
    public SimpleTrace() {
    }
    public static boolean isMqTraceCounterEnabled() {
        return false;
    }
    public static boolean isTagEnabled(long arg0) {
        return false;
    }
    public static boolean isVotePreferredTagEnabled(long arg0) {
        return false;
    }
    public static void notificationTraceBegin(java.lang.String arg0, int arg1, android.os.Bundle arg2) {
    }
    public static void notificationTraceEnd() {
    }
    public static boolean perfettoSdkTracingV2() {
        return false;
    }
    public static void registerWithPerfetto(java.lang.String arg0) {
    }
}
