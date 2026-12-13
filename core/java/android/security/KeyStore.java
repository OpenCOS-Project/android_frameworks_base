package android.security;

/** @hide */
public class KeyStore {
    private static final KeyStore INSTANCE = new KeyStore();

    public static KeyStore getInstance() {
        return INSTANCE;
    }
}
