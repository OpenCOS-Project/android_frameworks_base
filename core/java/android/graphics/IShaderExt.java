package android.graphics;

@android.annotation.Hide
public interface IShaderExt {
    default long[] getColorLongs() {
        return new long[0];
    }
    default java.util.List getComposeShaderColor() {
        return java.util.Collections.emptyList();
    }
    default void setColors(long[] arg0) {
    }
    default void setComposeShaderColor(java.util.List arg0) {
    }
}
