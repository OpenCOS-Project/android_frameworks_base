package android.widget;

@android.annotation.Hide
public interface ILockPatternUtilsWrapper {
    default boolean getBoolean(java.lang.String arg0, boolean arg1, int arg2) {
        return false;
    }
    default boolean getDebug() {
        return false;
    }
    default com.android.internal.widget.ILockPatternUtilsExt getLockPatternUtilsExt() {
        return null;
    }
    default long getLong(java.lang.String arg0, long arg1, int arg2) {
        return 0L;
    }
    default java.lang.String getTag() {
        return null;
    }
    default void setBoolean(java.lang.String arg0, boolean arg1, int arg2) {
    }
    default void setLong(java.lang.String arg0, long arg1, int arg2) {
    }
}
