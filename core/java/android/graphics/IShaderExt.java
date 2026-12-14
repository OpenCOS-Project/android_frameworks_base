package android.graphics;

@android.annotation.Hide
public interface IShaderExt {
    default long[] getColorLongs() {
        return null;
    }
    default java.util.List getComposeShaderColor() {
        return null;
    }
    default void setColors(long[] arg0) {
    }
    default void setComposeShaderColor(java.util.List arg0) {
    }
}
