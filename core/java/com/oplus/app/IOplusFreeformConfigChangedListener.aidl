package com.oplus.app;

/** @hide */
interface IOplusFreeformConfigChangedListener {
    oneway void onConfigTypeChanged(int arg0);
    void onConfigSwitchChanged(boolean arg0);
}
