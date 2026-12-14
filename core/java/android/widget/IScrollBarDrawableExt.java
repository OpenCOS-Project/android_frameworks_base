package android.widget;

@android.annotation.Hide
public interface IScrollBarDrawableExt {
    default void getDrawRect(android.graphics.Rect arg0) {
    }
    default int getThumbLength(int arg0, int arg1, int arg2, int arg3) {
        return 0;
    }
    default void setScrollBarEffect(android.view.IViewExt arg0) {
    }
}
