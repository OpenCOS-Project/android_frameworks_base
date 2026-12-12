package com.oplus.media;

/** @hide */
interface IOplusMediaControlManager {
    List getHistoryMediaPlayerInfoList();
    List getCurrentPlayerInfoList();
    void sendEvent(in com.oplus.media.OplusMediaEvent arg0);
    void registerEventObserver(IBinder arg0, in com.oplus.media.OplusMediaEventFilter arg1);
    void unregisterEventObserver(IBinder arg0);
    void setMediaControlDenyList(in List arg0);
    boolean isOnMediaKeyListenerNull();
}
