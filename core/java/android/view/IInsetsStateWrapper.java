package android.view;

@android.annotation.Hide
public interface IInsetsStateWrapper {
    default android.view.IInsetsStateExt getExtImpl() {
        return null;
    }
    default android.util.SparseArray getSources() {
        return null;
    }
}
