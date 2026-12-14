package android.hardware.display;

@android.annotation.Hide
public interface IDisplayTopologyExt {
    default android.hardware.display.DisplayTopology.TreeNode getSecondTreeNode(int arg0, android.hardware.display.DisplayTopology.TreeNode arg1, int arg2, int arg3, int arg4) {
        return null;
    }
    default boolean isOplusConnectedDisplayFeatureEnabled() {
        return false;
    }
    default void setOplusConnectedDisplayFeature(boolean arg0) {
    }
    default void updateChildOffsetsOnParentResize(android.hardware.display.DisplayTopology.TreeNode arg0) {
    }
}
