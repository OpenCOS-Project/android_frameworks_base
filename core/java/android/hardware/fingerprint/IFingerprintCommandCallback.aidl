package android.hardware.fingerprint;

/** @hide */
interface IFingerprintCommandCallback {
    void onFingerprintCmd(int arg0, in byte[] arg1);
}
