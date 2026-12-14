package android.view;

@android.annotation.Hide
public interface ILayoutInflaterExt {
    default android.view.View tryPreInflate(int arg0, android.view.ViewGroup arg1, boolean arg2) {
        return null;
    }
}
