package com.android.internal.os;

@android.annotation.Hide
public interface IRuntimeInitExt {
    default void collectHeapdump(java.lang.Throwable arg0) {
    }
    default void uncaughtExceptionExt(java.lang.Thread arg0, java.lang.Throwable arg1, java.lang.Thread.UncaughtExceptionHandler arg2) {
    }
}
