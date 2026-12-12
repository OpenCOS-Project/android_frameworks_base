package com.oplus.hardware.devicecase;

/** @hide */
interface IOplusDeviceCaseManager {
    boolean isSupported();
    boolean isEnabled();
    List getViewPorts();
    void registerCallback(in com.oplus.hardware.devicecase.IOplusDeviceCaseStateCallback arg0);
    void unregisterCallback(in com.oplus.hardware.devicecase.IOplusDeviceCaseStateCallback arg0);
}
