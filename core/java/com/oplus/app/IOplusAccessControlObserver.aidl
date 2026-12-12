package com.oplus.app;

/** @hide */
oneway interface IOplusAccessControlObserver {
    void onEncryptStateChange(in com.oplus.app.OplusAccessControlInfo info);
    void onHideStateChange(in com.oplus.app.OplusAccessControlInfo info);
    void onEncryptEnableChange(boolean enabled);
    void onHideEnableChange(boolean enabled);
}
