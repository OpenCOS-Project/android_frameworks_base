package com.oplus.wallpaper;

@android.annotation.Hide
public interface IWallpaperCallbackExt {
    default boolean isCallbackExtImpl() {
        return false;
    }
}
