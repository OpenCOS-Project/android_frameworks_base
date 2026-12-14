package android.view;

/** @hide */
public interface IChoreographerExt {
    default void setEnableTraversalLast(boolean enable) {
    }

    default boolean isEnableTraversalLast() {
        return false;
    }

    default void addOplusVsyncCallback(Object callback) {
    }

    default void makePauseActivityEnd() {
    }

    default void removeOplusVsyncCallback(Object callback) {
    }

    default void setLifecycleState(int state, boolean visible, long startTime, long endTime,
            long frameTime) {
    }

    default void showSoftInput(boolean show, android.view.inputmethod.ImeTracker.Token token) {
    }
}
