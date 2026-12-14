package android.content;

@android.annotation.Hide
public interface IOplusClipboardManager extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "android.content.IOplusClipboardManager";
    default java.util.Map getUserPathInfo() {
        return null;
    }
    default android.content.ClipData getUserPrimaryClip(java.lang.String arg0, int arg1) {
        return null;
    }
    default java.util.Map getUserWriteClipboardPathInfo() {
        return null;
    }
}
