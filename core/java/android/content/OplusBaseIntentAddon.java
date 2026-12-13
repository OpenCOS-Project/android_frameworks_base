package android.content;

/** @hide */
@android.annotation.Hide
public final class OplusBaseIntentAddon {
    private OplusBaseIntentAddon() {
    }

    public static void addOplusFlags(Intent intent, int flags) {
        intent.addOplusFlags(flags);
    }

    public static int getCallingUid(Intent intent) {
        return intent.getCallingUid();
    }

    public static final android.content.OplusBaseIntentAddon INSTANCE = new OplusBaseIntentAddon();
}
