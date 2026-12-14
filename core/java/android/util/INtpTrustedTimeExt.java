package android.util;

@android.annotation.Hide
public interface INtpTrustedTimeExt {
    default void init(android.content.Context arg0) {
    }
    default boolean isRefreshNtpNeedReturn() {
        return false;
    }
    default boolean refreshOplusNtpTrustedTime(int arg0) {
        return false;
    }
}
