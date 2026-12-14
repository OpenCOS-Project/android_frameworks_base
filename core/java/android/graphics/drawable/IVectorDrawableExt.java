package android.graphics.drawable;

@android.annotation.Hide
public interface IVectorDrawableExt {
    public interface IStaticExt {
        default java.lang.Float calculateStrokeWidth(java.lang.String arg0, float arg1) {
            return null;
        }
        default long changePaintWhenVectorDraw(android.graphics.drawable.VectorDrawable arg0, android.graphics.Canvas arg1, android.graphics.ColorFilter arg2, android.graphics.drawable.VectorDrawable.VGroup arg3) {
            return 0L;
        }
        default void hookVFullInflate(android.content.res.IResourcesExt arg0) {
        }
        default void resetPaintWhenVectorDraw(android.graphics.drawable.VectorDrawable arg0, android.graphics.Canvas arg1, android.graphics.ColorFilter arg2) {
        }
    }
}
