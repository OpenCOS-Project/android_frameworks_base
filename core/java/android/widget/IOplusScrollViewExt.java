package android.widget;

@android.annotation.Hide
public interface IOplusScrollViewExt {
    default boolean canFling(boolean arg0) {
        return false;
    }
    default android.widget.OverScroller createSpringOverScrollerInstance(android.content.Context arg0) {
        return null;
    }
    default void hookInitScrollView(android.content.Context arg0) {
    }
    default void markOnOverScrolled(int arg0) {
    }
    default void markOnTouchEventMove(int arg0, int arg1, int arg2) {
    }
    default void onOverScrolled(android.widget.OverScroller arg0, int arg1, int arg2, int arg3) {
    }
    default boolean shouldDisplayEdgeEffects(boolean arg0) {
        return false;
    }
}
