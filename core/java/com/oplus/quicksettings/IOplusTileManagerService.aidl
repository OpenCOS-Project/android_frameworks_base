package com.oplus.quicksettings;

/** @hide */
interface IOplusTileManagerService {
    oneway void registerOplusTileService(in com.oplus.quicksettings.IOplusTileService arg0);
    android.service.quicksettings.Tile getOplusTile(in android.content.ComponentName arg0);
    void updateOplusTile(in android.service.quicksettings.Tile arg0, in android.content.ComponentName arg1);
    void updateRequest(in android.os.Bundle arg0, in android.content.ComponentName arg1);
    void setDeathRecipientToken(IBinder arg0, in android.content.ComponentName arg1);
}
