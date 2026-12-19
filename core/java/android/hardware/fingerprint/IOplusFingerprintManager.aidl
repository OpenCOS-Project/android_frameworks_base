package android.hardware.fingerprint;

import android.hardware.fingerprint.Fingerprint;
import android.hardware.fingerprint.IFingerprintCommandCallback;
import android.hardware.fingerprint.IOplusFingerprintServiceReceiver;
import android.hardware.fingerprint.OplusFingerprint;
import android.os.IBinder;
import java.util.List;

/** @hide */
interface IOplusFingerprintManager {
    int regsiterFingerprintCmdCallback(in IFingerprintCommandCallback arg0);
    int unregsiterFingerprintCmdCallback(in IFingerprintCommandCallback arg0);
    void setFingerKeymode(int arg0, int arg1);
    int pauseEnroll(int arg0);
    int continueEnroll(int arg0);
    int getEnrollmentTotalTimes(int arg0);
    long getLockoutAttemptDeadline(int arg0);
    int getFailedAttempts();
    int sendFingerprintCmd(int arg0, int arg1, in byte[] arg2);
    long getFingerprintExtraInfo(in IBinder arg0, String arg1, String arg2, int arg3,
            in IOplusFingerprintServiceReceiver arg4, int arg5, int arg6);
    void cancelFingerprintExtraInfo(in IBinder arg0, String arg1, String arg2, long arg3);
    long setTouchEventListener(in IBinder arg0, String arg1, String arg2, int arg3,
            in IOplusFingerprintServiceReceiver arg4, int arg5);
    void cancelTouchEventListener(in IBinder arg0, String arg1, String arg2, long arg3);
    void showFingerprintIcon(in IBinder arg0, String arg1);
    void hideFingerprintIcon(in IBinder arg0, String arg1);
    int getCurrentIconStatus(in IBinder arg0, String arg1);
    boolean needForceUseFingerprintFirst(String arg0);
    boolean isFingerprintPay(String arg0);
    List<OplusFingerprint> getEnrolledFingerprints(int arg0, int arg1);
    int setFingerprintFlags(int arg0, int arg1, int arg2, int arg3, int arg4);
    boolean hasEnrolledTemplates(int arg0);
    void remove(in Fingerprint arg0, int arg1);
    void setSkipAuthPrompt(boolean arg0, String arg1);
    int getAuthRegisteredResult(String arg0);
}
