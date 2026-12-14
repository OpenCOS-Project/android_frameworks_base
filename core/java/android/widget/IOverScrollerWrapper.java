package android.widget;

@android.annotation.Hide
public interface IOverScrollerWrapper {
    default boolean computeScrollOffsetByTime(long arg0) {
        return false;
    }
    default android.content.Context getContext() {
        return null;
    }
    default android.widget.IOplusOverScrollerExt getExtImpl() {
        return null;
    }
    default float getFriction() {
        return 0f;
    }
    default int getMode() {
        return 0;
    }
    default long getStartTime() {
        return 0L;
    }
}
