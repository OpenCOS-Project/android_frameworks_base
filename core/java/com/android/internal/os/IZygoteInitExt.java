package com.android.internal.os;

@android.annotation.Hide
public interface IZygoteInitExt {
    default void addBootEvent(java.lang.String arg0) {
    }
    default void beginHookGcAndFinalize(boolean arg0) {
    }
    default void beginHookPreload() {
    }
    default com.android.internal.os.ZygoteServer createOcompZygote(java.lang.String arg0) {
        return null;
    }
    default com.android.internal.os.ZygoteServer createZygoteC(java.lang.String arg0) {
        return null;
    }
    default void endHookGcAndFinalize(boolean arg0) {
    }
    default void endHookPreload() {
    }
    default void hookPreloadResources(android.content.res.Resources arg0, java.lang.String arg1) {
    }
    default void hookPreloadSharedLibraries() {
    }
    default boolean hookProfileSystemServer() {
        return false;
    }
    default void hookStartSystemServer() {
    }
}
