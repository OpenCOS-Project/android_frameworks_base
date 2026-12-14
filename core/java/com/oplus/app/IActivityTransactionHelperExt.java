package com.oplus.app;

@android.annotation.Hide
public interface IActivityTransactionHelperExt {
    default void adjustIntentExtras(android.content.Intent arg0) {
    }
    default void execute(java.lang.Runnable arg0) {
    }
    default boolean needHelperThread(android.app.ActivityThread.ActivityClientRecord arg0) {
        return false;
    }
}
