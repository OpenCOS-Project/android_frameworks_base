package android.hardware.fingerprint;

import android.hardware.fingerprint.EngineeringInfo;

/** @hide */
interface IOplusFingerprintServiceReceiver {
    void onFingerprintEngineeringInfoUpdated(in EngineeringInfo arg0);
    void onError(int arg0, int arg1);
    void onTouchDown(int arg0);
    void onTouchUp(int arg0);
}
