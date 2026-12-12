package com.oplus.os;

/** @hide */
interface IOplusLockPatternUtils {
    byte[] getVersionInfo();
    void notifySrpLockVerify(in byte[] arg0);
    void registSrpCredential();
    void unRegistSrpCredential();
    Map getDerivedPasswordInfo(in byte[] arg0, in byte[] arg1);
    byte[] getPublicKey();
    byte[] generateDerivedPassword(in byte[] arg0, in byte[] arg1, in byte[] arg2);
    void triggerChannelOpen();
    void registerPasswordChangedCallback(in com.oplus.os.IOplusPasswordChangedCallback arg0);
    boolean unlockCeStorageWithSyntheticPassword(byte arg0, in byte[] arg1);
    byte[] getGateKeeperAuthToken();
    int getLockPasswordMinLength(int arg0, int arg1);
    boolean isSecure(int arg0);
    boolean setLockCredentialOplus(in com.android.internal.widget.LockscreenCredential arg0, in com.android.internal.widget.LockscreenCredential arg1, int arg2);
    com.android.internal.widget.VerifyCredentialResponse verifyCredential(in com.android.internal.widget.LockscreenCredential arg0, int arg1, int arg2);
    com.android.internal.widget.VerifyCredentialResponse verifyRemoteCredential(in com.android.internal.widget.LockscreenCredential arg0, int arg1);
    int getKeyguardStoredPasswordQuality(int arg0);
    boolean isLockScreenDisabled(int arg0);
    boolean isLockPatternEnabled(int arg0);
    boolean isLockPasswordEnabled(int arg0);
    void setLockScreenDisabled(boolean arg0, int arg1);
    boolean unlockUserWithToken(long arg0, in byte[] arg1, int arg2);
    byte[] cryptoEngCommand(in byte[] arg0);
    int getFailedAttempts(int arg0);
}
