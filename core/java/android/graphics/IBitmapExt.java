package android.graphics;

@android.annotation.Hide
public interface IBitmapExt {
    default boolean checkLM(byte[] arg0, boolean arg1, int arg2, int arg3) {
        return false;
    }
    default void compressEnd(int arg0, int arg1, int arg2, int arg3) {
    }
    default void compressStart() {
    }
    default int getColorState() {
        return 0;
    }
    default long getSkTime() {
        return 0L;
    }
    default boolean hasCalculatedColor() {
        return false;
    }
    default boolean isAssetSource() {
        return false;
    }
    default boolean isCanvasBaseBitmap() {
        return false;
    }
    default boolean isViewSrc() {
        return false;
    }
    default void osenseClrSceneAction(long arg0, int arg1, int arg2) {
    }
    default long osenseSetSceneAction(int arg0, int arg1, int arg2) {
        return 0L;
    }
    default void setColorState(int arg0) {
    }
    default void setHasCalculatedColor(boolean arg0) {
    }
    default void setIsAssetSource(boolean arg0) {
    }
    default void setIsCanvasBaseBitmap(boolean arg0) {
    }
    default void setIsViewSrc(boolean arg0) {
    }
    default void setSkTime(long arg0) {
    }
}
