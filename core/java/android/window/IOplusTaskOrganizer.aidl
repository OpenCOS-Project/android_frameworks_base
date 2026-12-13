package android.window;

import android.window.OplusStartingWindowExtendedInfo;

/** @hide */
interface IOplusTaskOrganizer {
    oneway void updateStartingWindowExtendedInfo(in OplusStartingWindowExtendedInfo info, IBinder token);
}
