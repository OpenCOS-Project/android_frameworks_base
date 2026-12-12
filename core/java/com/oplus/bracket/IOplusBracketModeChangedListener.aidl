package com.oplus.bracket;

/** @hide */
interface IOplusBracketModeChangedListener {
    oneway void onBracketModeChanged(int arg0);
    void onBracketRegionChange(in android.graphics.Rect arg0);
    void onBindService(in com.oplus.bracket.IOplusBracketWindowObserver arg0);
    void onUnBindService(int arg0);
}
