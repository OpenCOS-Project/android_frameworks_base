package com.android.server.oplus;

import android.content.Context;
import android.hardware.fingerprint.Fingerprint;
import android.hardware.fingerprint.IFingerprintCommandCallback;
import android.hardware.fingerprint.IOplusFingerprintManager;
import android.hardware.fingerprint.IOplusFingerprintServiceReceiver;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprint;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;

import java.util.ArrayList;
import java.util.List;

public class OplusFingerprintManagerImpl extends IOplusFingerprintManager.Stub {
    private final Context mContext;

    public OplusFingerprintManagerImpl(Context context) {
        mContext = context;
    }

    private boolean isTrustedCaller() {
        int uid = Binder.getCallingUid();
        if (uid == Process.SYSTEM_UID || uid == Process.ROOT_UID) {
            return true;
        }
        String[] packages = mContext.getPackageManager().getPackagesForUid(uid);
        if (packages == null) {
            return false;
        }
        for (String pkg : packages) {
            if ("com.android.systemui".equals(pkg) || "com.android.settings".equals(pkg)) {
                return true;
            }
        }
        return false;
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
        List<OplusFingerprint> result = new ArrayList<>();
        if (!isTrustedCaller()) {
            return result;
        }
        FingerprintManager manager = mContext.getSystemService(FingerprintManager.class);
        if (manager == null) {
            return result;
        }
        int userId = arg0 >= 0 && arg0 < 100 ? arg0 : 0;
        int index = 1;
        long identity = Binder.clearCallingIdentity();
        try {
        for (Fingerprint fp : manager.getEnrolledFingerprints(userId)) {
            CharSequence name = fp.getName();
            if (name == null || name.length() == 0 || "NULL".contentEquals(name)) {
                name = "Finger " + index;
            }
            result.add(new OplusFingerprint(name, fp.getGroupId(), fp.getBiometricId(),
                    fp.getDeviceId(), 0));
            index++;
        }
        } finally {
            Binder.restoreCallingIdentity(identity);
        }
        return result;
    }

    @Override
    public int setFingerprintFlags(int arg0, int arg1, int arg2, int arg3, int arg4) {
        return 0;
    }

    @Override
    public boolean hasEnrolledTemplates(int arg0) {
        if (!isTrustedCaller()) {
            return false;
        }
        FingerprintManager manager = mContext.getSystemService(FingerprintManager.class);
        int userId = arg0 >= 0 && arg0 < 100 ? arg0 : 0;
        if (manager == null) {
            return false;
        }
        long identity = Binder.clearCallingIdentity();
        try {
            return manager.hasEnrolledFingerprints(userId);
        } finally {
            Binder.restoreCallingIdentity(identity);
        }
    }

    @Override
    public void remove(Fingerprint arg0, int arg1) {
        if (!isTrustedCaller()) {
            return;
        }
        FingerprintManager manager = mContext.getSystemService(FingerprintManager.class);
        if (manager != null && arg0 != null) {
            int userId = arg1 >= 0 && arg1 < 100 ? arg1 : 0;
            long identity = Binder.clearCallingIdentity();
            try {
                manager.remove(arg0, userId, null);
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }
    }

    @Override
    public void setSkipAuthPrompt(boolean arg0, String arg1) {
    }

    @Override
    public int getAuthRegisteredResult(String arg0) {
        return 0;
    }
}
