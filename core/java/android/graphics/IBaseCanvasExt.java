package android.graphics;

@android.annotation.Hide
public interface IBaseCanvasExt {
    int TRANSFORM_BACKGROUND = 1;
    int TRANSFORM_FORCE_DARK = 3;
    int TRANSFORM_FOREGROUND = 2;
    int TRANSFORM_SKIP_FORCE_DARK = 4;
    int TRANSFORM_SYSTEM = -1;
    int TRANSFORM_UNKNOWN = 0;
    int TYPE_MAYBE_FULL_HORIZONTAL_LINE = 3;
    int TYPE_MAYBE_FULL_HORIZONTAL_RECT = 2;
    int TYPE_MAYBE_SMALL_VIEW = 1;
    int TYPE_UNKNOWN = 0;
    float WEIGHT_DEFAULT = 0f;
    android.graphics.RectF mRectF = null;
    default android.graphics.IBaseCanvasExt.Entity changeArea(android.graphics.Paint arg0, android.graphics.RectF arg1) {
        return null;
    }
    default android.graphics.IBaseCanvasExt.Entity changeArea(android.graphics.Paint arg0, android.graphics.RectF arg1, android.graphics.Path arg2) {
        return null;
    }
    default android.graphics.IBaseCanvasExt.Entity changeBitmap(android.graphics.Paint arg0, android.graphics.Bitmap arg1, android.graphics.RectF arg2) {
        return null;
    }
    default int changeColor(int arg0) {
        return 0;
    }
    default int[] changeColors(int[] arg0) {
        return null;
    }
    default android.graphics.IBaseCanvasExt.Entity changePatch(android.graphics.NinePatch arg0, android.graphics.Paint arg1, android.graphics.RectF arg2) {
        return null;
    }
    default android.graphics.IBaseCanvasExt.Entity changeText(android.graphics.Paint arg0, java.lang.String arg1) {
        return null;
    }
    default android.graphics.IBaseCanvasExt.Entity changeText(android.graphics.Paint arg0, char[] arg1) {
        return null;
    }
    default android.graphics.Rect drawBitmap(android.graphics.Bitmap arg0, android.graphics.Rect arg1, android.graphics.Rect arg2, android.graphics.Paint arg3) {
        return null;
    }
    default void drawBitmap(android.graphics.Bitmap arg0, float arg1, float arg2, android.graphics.Paint arg3) {
    }
    default void drawBitmap(android.graphics.Bitmap arg0, android.graphics.Matrix arg1, android.graphics.Paint arg2) {
    }
    default void drawBitmap(android.graphics.Bitmap arg0, android.graphics.Rect arg1, android.graphics.RectF arg2, android.graphics.Paint arg3) {
    }
    default void drawG2SmoothRoundRectPathShadowEdge(android.graphics.Path arg0, android.graphics.Paint arg1, int arg2, float arg3, float arg4, float arg5, int arg6, float arg7, float arg8, float arg9) {
    }
    default void drawG2SmoothRoundRectShadowEdge(android.graphics.RectF arg0, android.graphics.Paint arg1, float arg2, float arg3, float arg4, int arg5, float arg6, float arg7, float arg8, int arg9, float arg10, float arg11, float arg12) {
    }
    default void drawSmoothRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Paint arg6) {
    }
    default void drawSmoothRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Paint arg6, float arg7) {
    }
    default void drawSmoothRoundRect16(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Paint arg6, float arg7) {
    }
    default void end() {
    }
    default android.graphics.IBaseCanvasExt.OnCanvasDrawCallback getCanvasDrawCallback() {
        return null;
    }
    default android.graphics.Rect getClipChildRect() {
        return null;
    }
    default int getHeight() {
        return 0;
    }
    default int getOplusViewType() {
        return 0;
    }
    default android.graphics.RectF getRectF(float arg0, float arg1) {
        return null;
    }
    default android.graphics.RectF getRectF(float arg0, float arg1, float arg2, float arg3) {
        return null;
    }
    default android.graphics.RectF getRectF(android.graphics.Rect arg0) {
        return null;
    }
    default int getTransformType() {
        return 0;
    }
    default int getViewAreaHeight() {
        return 0;
    }
    default int getViewAreaWidth() {
        return 0;
    }
    default float getWeight() {
        return 0f;
    }
    default int getWidth() {
        return 0;
    }
    default boolean isDarkMode() {
        return false;
    }
    default boolean isHardwareAccelerated() {
        return false;
    }
    default void resetEntity(android.graphics.IBaseCanvasExt.Entity arg0, android.graphics.Paint arg1) {
    }
    default void resetType() {
    }
    default void setCanvasDrawCallback(android.graphics.IBaseCanvasExt.OnCanvasDrawCallback arg0) {
    }
    default void setClipChildRect(android.graphics.Rect arg0) {
    }
    default void setIsCanvasBaseBitmap(android.graphics.Bitmap arg0, boolean arg1) {
    }
    default void setOplusViewTypeLocked(int arg0) {
    }
    default void setTransformType(int arg0) {
    }
    default void setViewArea(int arg0, int arg1) {
    }
    default void start() {
    }
    public static class Entity {
        public boolean isDarkMode;
        public android.graphics.Paint newPaint;
        public android.graphics.IBaseCanvasExt.RealPaintState realPaintState;
        public Entity() {
        }
    }
    public interface OnCanvasDrawCallback {
        default void onBitmapDraw(android.graphics.Bitmap arg0) {
        }
        default void onTextDraw(java.lang.String arg0) {
        }
    }
    public static class RealPaintState {
        public int color;
        public android.graphics.ColorFilter colorFilter;
        public int colorFilterColor;
        public java.util.List composeShaderColors;
        public long[] shaderColors;
        public RealPaintState() {
        }
    }
}
