package com.oplus.wallpaper;

/** @hide */
interface IOplusWallpaperObserver {
    oneway void onWallpaperChanged(in com.oplus.wallpaper.OplusWallpaperInfo arg0);
    void onWallpaperRemoved();
}
