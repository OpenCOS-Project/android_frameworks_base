package android.graphics.drawable;

@android.annotation.Hide
public interface IAdaptiveIconDrawableWrapper {
    default android.graphics.drawable.IAdaptiveIconDrawableExt getAdaptiveIconDrawableExt() {
        return null;
    }
}
