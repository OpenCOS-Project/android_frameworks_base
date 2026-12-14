package android.os;

@android.annotation.Hide
public interface IPowerManagerExt {
    int GO_TO_SLEEP_REASON_FINGERPRINT = 101;
    int GO_TO_SLEEP_REASON_PROXIMITY = 100;
    int GO_TO_SLEEP_REASON_SYSTEM_UI_CLEAN_UP = 102;
    int MAX_STACK_LINE = 5;
    int WAKE_REASON_DOUBLE_HOME = 99;
    int WAKE_REASON_DOUBLE_TAP_SCREEN = 100;
    int WAKE_REASON_LIFT_HAND = 101;
    int WAKE_REASON_PROXIMITY = 97;
    int WAKE_REASON_SYSTEM_UI_CLEAN_UP = 103;
    int WAKE_REASON_WINDOWMANAGER_TURN_SCREENON = 102;
    java.lang.String WAKE_UP_DUE_TO_ACTIVITYMANAGER_TURN_SCREENON = "android.server.am:TURN_ON:turnScreenOnFlag";
    java.lang.String WAKE_UP_DUE_TO_DOUBLE_HOME = "android.service.fingerprint:DOUBLE_HOME";
    java.lang.String WAKE_UP_DUE_TO_DOUBLE_TAP_SCREEN = "oplus.wakeup.gesture:DOUBLE_TAP_SCREEN";
    java.lang.String WAKE_UP_DUE_TO_FINGERPRINT = "android.service.fingerprint:WAKEUP";
    java.lang.String WAKE_UP_DUE_TO_LIFT_HAND = "oplus.wakeup.gesture:LIFT_HAND";
    java.lang.String WAKE_UP_DUE_TO_PROXIMITY = "android.service.power:proximity";
    java.lang.String WAKE_UP_DUE_TO_SYSTEM_UI_CLEAN_UP = "oplus.wakeup.systemui:clean up";
    java.lang.String WAKE_UP_DUE_TO_WINDOWMANAGER_TURN_SCREENON = "android.server.wm:SCREEN_ON_FLAG";
    int WAKE_UP_REASON_FINGERPRINT = 98;
    default void printStackTraceInfo(java.lang.String arg0) {
    }
    public interface IStaticExt {
        default java.lang.String wakeReasonToStringExtend(int arg0) {
            return null;
        }
    }
}
