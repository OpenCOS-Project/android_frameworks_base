package android.nfc;

@android.annotation.Hide
public interface INfcAdapterExt {
    default boolean hookDisable() {
        return false;
    }
    default boolean hookEnable() {
        return false;
    }
}
