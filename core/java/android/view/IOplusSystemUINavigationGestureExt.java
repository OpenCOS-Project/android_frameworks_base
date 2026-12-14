package android.view;

@android.annotation.Hide
public interface IOplusSystemUINavigationGestureExt {
    default android.graphics.Region getSmartSideBarRegion() {
        return null;
    }
    default void registerSmartSideBarRegion(android.content.Context arg0) {
    }
    default void unregisterSmartSideBarRegion() {
    }
}
