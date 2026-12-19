package com.android.server.oplus;

import android.content.Context;
import android.hardware.fingerprint.Fingerprint;
import android.hardware.fingerprint.IFingerprintCommandCallback;
import android.hardware.fingerprint.IOplusFingerprintManager;
import android.hardware.fingerprint.IOplusFingerprintServiceReceiver;
import android.hardware.fingerprint.OplusFingerprint;
import android.os.IBinder;

import java.util.Collections;
import java.util.List;

public class OplusFingerprintManagerImpl extends IOplusFingerprintManager.Stub {
    private final Context mContext;

    public OplusFingerprintManagerImpl(Context context) {
        mContext = context;
    }

    @Override
    public int regsiterFingerprintCmdCallback(IFingerprintCommandCallback arg0) {
        return 0;
    }

    @Override
    public int unregsiterFingerprintCmdCallback(IFingerprintCommandCallback arg0) {
        return 0;
    }

    @Override
    public void setFingerKeymode(int arg0, int arg1) {
    }

    @Override
    public int pauseEnroll(int arg0) {
        return 0;
    }

    @Override
    public int continueEnroll(int arg0) {
        return 0;
    }

    @Override
    public int getEnrollmentTotalTimes(int arg0) {
        if (mContext == null) {
            return 0;
        }
        return mContext.getResources().getInteger(
                com.android.internal.R.integer.config_oplusFingerprintEnrollmentTotalTimes);
    }

    @Override
    public long getLockoutAttemptDeadline(int arg0) {
        return 0;
    }

    @Override
    public int getFailedAttempts() {
        return 0;
    }

    @Override
    public int sendFingerprintCmd(int arg0, int arg1, byte[] arg2) {
        return 0;
    }

    @Override
    public long getFingerprintExtraInfo(IBinder arg0, String arg1, String arg2, int arg3,
            IOplusFingerprintServiceReceiver arg4, int arg5, int arg6) {
        return 0;
    }

    @Override
    public void cancelFingerprintExtraInfo(IBinder arg0, String arg1, String arg2, long arg3) {
    }

    @Override
    public long setTouchEventListener(IBinder arg0, String arg1, String arg2, int arg3,
            IOplusFingerprintServiceReceiver arg4, int arg5) {
        return 0;
    }

    @Override
    public void cancelTouchEventListener(IBinder arg0, String arg1, String arg2, long arg3) {
    }

    @Override
    public void showFingerprintIcon(IBinder arg0, String arg1) {
    }

    @Override
    public void hideFingerprintIcon(IBinder arg0, String arg1) {
    }

    @Override
    public int getCurrentIconStatus(IBinder arg0, String arg1) {
        return 0;
    }

    @Override
    public boolean needForceUseFingerprintFirst(String arg0) {
        return false;
    }

    @Override
    public boolean isFingerprintPay(String arg0) {
        return false;
    }

    @Override
    public List<OplusFingerprint> getEnrolledFingerprints(int arg0, int arg1) {
        return Collections.emptyList();
    }

    @Override
    public int setFingerprintFlags(int arg0, int arg1, int arg2, int arg3, int arg4) {
        return 0;
    }

    @Override
    public boolean hasEnrolledTemplates(int arg0) {
        return false;
    }

    @Override
    public void remove(Fingerprint arg0, int arg1) {
    }

    @Override
    public void setSkipAuthPrompt(boolean arg0, String arg1) {
    }

    @Override
    public int getAuthRegisteredResult(String arg0) {
        return 0;
    }
}
