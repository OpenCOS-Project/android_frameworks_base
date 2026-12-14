package android.view;

@android.annotation.Hide
public interface IViewWrapper {
    default boolean canReceivePointerEvents() {
        return false;
    }
    default void clearMeasuredDimensionCallCount() {
    }
    default int computeHorizontalScrollExtent() {
        return 0;
    }
    default int computeHorizontalScrollOffset() {
        return 0;
    }
    default int computeHorizontalScrollRange() {
        return 0;
    }
    default int computeVerticalScrollExtent() {
        return 0;
    }
    default int computeVerticalScrollOffset() {
        return 0;
    }
    default int computeVerticalScrollRange() {
        return 0;
    }
    default void damageInParent() {
    }
    default java.lang.CharSequence getContentDescription() {
        return null;
    }
    default boolean getHasCalledMeasuredDimension() {
        return false;
    }
    default android.graphics.Paint getLayerPaint() {
        return null;
    }
    default android.view.ViewParent getParent() {
        return null;
    }
    default android.graphics.RenderNode getRenderNode() {
        return null;
    }
    default int getScrollX() {
        return 0;
    }
    default int getScrollY() {
        return 0;
    }
    default android.view.IViewExt getViewExt() {
        return null;
    }
    default boolean isSkipDraw() {
        return false;
    }
    default void setDragBitmapPathToAttachInfo(java.lang.String arg0) {
    }
    default boolean setFrame(int arg0, int arg1, int arg2, int arg3) {
        return false;
    }
    default void setScrollX(int arg0) {
    }
    default void setScrollY(int arg0) {
    }
}
