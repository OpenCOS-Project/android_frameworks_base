package com.oplus.app;

/** @hide */
interface IOplusAppSwitchObserver {
    oneway void onAppEnter(in com.oplus.app.OplusAppEnterInfo arg0);
    void onAppExit(in com.oplus.app.OplusAppExitInfo arg0);
    void onActivityEnter(in com.oplus.app.OplusAppEnterInfo arg0);
    void onActivityExit(in com.oplus.app.OplusAppExitInfo arg0);
    void updateMatchDefault(in boolean[] arg0);
}
