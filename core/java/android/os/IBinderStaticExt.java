package android.os;

@android.annotation.Hide
public interface IBinderStaticExt {
    default void doDump(android.os.Binder arg0) {
    }
    default void onTransactEnded(android.os.Binder arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default int onTransactStart(android.os.Binder arg0, int arg1, int arg2) {
        return 0;
    }
    default int onTransactStart(android.os.Binder arg0, int arg1, int arg2, boolean arg3) {
        return 0;
    }
    default void onTransactThrewException(android.os.Binder arg0, int arg1, java.lang.Exception arg2) {
    }
}
