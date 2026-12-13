package android.view;

/** @hide */
public interface IViewRootImplExt {
    default void setIsNeedDrawLast(boolean need) {
    }

    default boolean isNeedDrawLast() {
        return false;
    }
}
