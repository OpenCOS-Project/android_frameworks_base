package android.view;

/** @hide */
public interface IChoreographerExt {
    default void setEnableTraversalLast(boolean enable) {
    }

    default boolean isEnableTraversalLast() {
        return false;
    }
}
