package com.android.internal.widget;

@android.annotation.Hide
public interface ILockPatternUtilsExt {
    default long getLockoutAttemptDeadline(int arg0, com.android.internal.widget.LockPatternUtils arg1) {
        return 0L;
    }
    default boolean getTimeoutFlag(int arg0, com.android.internal.widget.LockPatternUtils arg1) {
        return false;
    }
    default boolean isMultiAppUserId(int arg0) {
        return false;
    }
    default void savePasswordLenght(android.content.ContentResolver arg0, java.lang.String arg1, int arg2, int arg3) {
    }
    default void setLockoutAttemptDeadline(int arg0, long arg1, int arg2, com.android.internal.widget.LockPatternUtils arg3) {
    }
    default void setTimeoutFlag(boolean arg0, int arg1, com.android.internal.widget.LockPatternUtils arg2) {
    }
}
