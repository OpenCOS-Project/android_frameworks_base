package android.text;

@android.annotation.Hide
public interface ITextLineExt {
    default boolean hookjustify(float arg0, int arg1, int arg2, int arg3, boolean arg4, char[] arg5, java.lang.CharSequence arg6, int arg7) {
        return false;
    }
}
