package android.graphics;

@android.annotation.Hide
public interface IBitmapFactoryExt {
    default android.graphics.Bitmap getBitmapCache(android.content.res.Resources arg0, int arg1, android.graphics.BitmapFactory.Options arg2) {
        return null;
    }
    default boolean isEnableBitmapCache() {
        return false;
    }
    default void osenseSetSceneAction(int arg0) {
    }
    default void setBitmapCache(android.graphics.Bitmap arg0, android.content.res.Resources arg1, int arg2) {
    }
}
