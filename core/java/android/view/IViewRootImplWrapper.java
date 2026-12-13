package android.view;

/** @hide */
public interface IViewRootImplWrapper {
    default IViewRootImplExt getExtImpl() {
        return null;
    }
}
