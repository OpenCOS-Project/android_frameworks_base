package android.view;

@android.annotation.Hide
public interface IAccessibilityInteractionControllerWrapper {
    default android.view.IAccessibilityInteractionControllerExt getExt() {
        return null;
    }
    default android.view.ViewRootImpl getViewRootImpl() {
        return null;
    }
}
