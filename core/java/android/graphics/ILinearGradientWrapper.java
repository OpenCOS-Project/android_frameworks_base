package android.graphics;

@android.annotation.Hide
public interface ILinearGradientWrapper {
    default long[] getColorLongs() {
        return null;
    }
    default void setColorLongs(long[] arg0) {
    }
}
