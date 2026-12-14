package android.content;

@android.annotation.Hide
public interface IClipboardManagerExt {
    default boolean adjustBeforeGetPrimaryClip(android.content.Context arg0, java.lang.String arg1, int arg2) {
        return false;
    }
    default void checkBeforeSetPrimaryClip(java.lang.String arg0, android.content.ClipData arg1) {
    }
    default android.content.ClipData hookGetPrimaryClip(java.lang.String arg0, int arg1) {
        return null;
    }
}
