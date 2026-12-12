package com.oplus.bracket;

/** @hide */
interface IOplusBracketWindowObserver {
    oneway void onSurfaceViewShow(in com.oplus.bracket.IOplusBracketModeChangedListener arg0, int arg1);
    void onSurfaceViewChange(in com.oplus.bracket.IOplusBracketModeChangedListener arg0, int arg1, in android.graphics.Rect arg2);
}
