package android.widget;

@android.annotation.Hide
public interface IOplusScrollerWrapper {
    default boolean computeScrollOffsetByTime(long arg0) {
        return false;
    }
    default android.content.Context getContext() {
        return null;
    }
    default float getFriction() {
        return 0f;
    }
    default long getStartTime() {
        return 0L;
    }
    default void syncStartTimeFrom(android.widget.IOplusScrollerWrapper arg0) {
    }
}
