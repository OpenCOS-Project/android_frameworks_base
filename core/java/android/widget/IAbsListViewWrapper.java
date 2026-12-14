package android.widget;

@android.annotation.Hide
public interface IAbsListViewWrapper {
    default android.widget.IAbsListviewExt getExtImpl() {
        return null;
    }
    default java.lang.Runnable getFlingRunnable() {
        return null;
    }
    default android.widget.OverScroller getOverScroller() {
        return null;
    }
    default void setFlingRunnable() {
    }
    default void startSpringback() {
    }
}
