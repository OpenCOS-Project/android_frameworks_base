package com.android.server.oplus;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ServiceManager;

import com.android.internal.widget.ILockSettings;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplus.os.IOplusPasswordChangedCallback;

import java.util.HashMap;
import java.util.Map;

public class OplusLockPatternUtilsImpl extends com.oplus.os.IOplusLockPatternUtils.Stub {
    private final Context mContext;
    private final RemoteCallbackList<IOplusPasswordChangedCallback> mCallbacks =
            new RemoteCallbackList<>();
    private final Map<Integer, Boolean> mLockScreenDisabled = new HashMap<>();

    public OplusLockPatternUtilsImpl(Context context) {
        mContext = context;
    }

    private ILockSettings lockSettings() {
        return ILockSettings.Stub.asInterface(ServiceManager.getService("lock_settings"));
    }

    private void enforceSystemCaller(String method) {
        int uid = Binder.getCallingUid();
        if (uid != Process.SYSTEM_UID && uid != Process.SHELL_UID) {
            throw new SecurityException(method + " requires system uid");
        }
    }

    @Override
    public byte[] cryptoEngCommand(byte[] command) {
        return null;
    }

    @Override
    public byte[] generateDerivedPassword(byte[] a, byte[] b, byte[] c) {
        return null;
    }

    @Override
    public Map getDerivedPasswordInfo(byte[] a, byte[] b) {
        return new HashMap<>();
    }

    @Override
    public int getFailedAttempts(int userId) {
        return 0;
    }

    @Override
    public byte[] getGateKeeperAuthToken() {
        return null;
    }

    @Override
    public int getKeyguardStoredPasswordQuality(int userId) {
        ILockSettings ls = lockSettings();
        if (ls == null) {
            return 0;
        }
        try {
            return ls.getCredentialType(userId);
        } catch (RemoteException e) {
            return 0;
        }
    }

    @Override
    public int getLockPasswordMinLength(int userId, int quality) {
        return 4;
    }

    @Override
    public byte[] getPublicKey() {
        return null;
    }

    @Override
    public byte[] getVersionInfo() {
        return null;
    }

    @Override
    public boolean isLockPasswordEnabled(int userId) {
        return getKeyguardStoredPasswordQuality(userId) != 0;
    }

    @Override
    public boolean isLockPatternEnabled(int userId) {
        return isLockPasswordEnabled(userId);
    }

    @Override
    public boolean isLockScreenDisabled(int userId) {
        synchronized (mLockScreenDisabled) {
            Boolean value = mLockScreenDisabled.get(userId);
            return value != null && value && !isSecure(userId);
        }
    }

    @Override
    public boolean isSecure(int userId) {
        return getKeyguardStoredPasswordQuality(userId) != 0;
    }

    @Override
    public void notifySrpLockVerify(byte[] data) {
    }

    @Override
    public void registSrpCredential() {
    }

    @Override
    public void registerPasswordChangedCallback(IOplusPasswordChangedCallback callback) {
        if (callback != null) {
            mCallbacks.register(callback);
        }
    }

    @Override
    public boolean setLockCredentialOplus(LockscreenCredential credential,
            LockscreenCredential savedCredential, int userId) {
        enforceSystemCaller("setLockCredentialOplus");
        ILockSettings ls = lockSettings();
        if (ls == null) {
            return false;
        }
        try {
            return ls.setLockCredential(credential, savedCredential, userId);
        } catch (RemoteException e) {
            return false;
        }
    }

    @Override
    public void setLockScreenDisabled(boolean disabled, int userId) {
        enforceSystemCaller("setLockScreenDisabled");
        synchronized (mLockScreenDisabled) {
            mLockScreenDisabled.put(userId, disabled);
        }
    }

    @Override
    public void triggerChannelOpen() {
    }

    @Override
    public void unRegistSrpCredential() {
    }

    @Override
    public boolean unlockCeStorageWithSyntheticPassword(byte type, byte[] password) {
        return false;
    }

    @Override
    public boolean unlockUserWithToken(long tokenHandle, byte[] token, int userId) {
        enforceSystemCaller("unlockUserWithToken");
        com.android.server.locksettings.LockSettingsInternal internal =
                com.android.server.LocalServices.getService(
                        com.android.server.locksettings.LockSettingsInternal.class);
        return internal != null && internal.unlockUserWithToken(tokenHandle, token, userId);
    }

    @Override
    public VerifyCredentialResponse verifyCredential(LockscreenCredential credential,
            int userId, int flags) {
        enforceSystemCaller("verifyCredential");
        ILockSettings ls = lockSettings();
        if (ls == null) {
            return VerifyCredentialResponse.OTHER_ERROR;
        }
        try {
            return ls.verifyCredential(credential, userId, flags);
        } catch (RemoteException e) {
            return VerifyCredentialResponse.OTHER_ERROR;
        }
    }

    @Override
    public VerifyCredentialResponse verifyRemoteCredential(LockscreenCredential credential,
            int userId) {
        return verifyCredential(credential, userId, 0);
    }
}
