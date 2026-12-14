package android.graphics;

@android.annotation.Hide
public interface IBitmapShaderWrapper {
    default android.graphics.Bitmap getBitmap() {
        return null;
    }
}
