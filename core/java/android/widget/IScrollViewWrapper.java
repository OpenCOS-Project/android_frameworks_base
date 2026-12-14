package android.widget;

@android.annotation.Hide
public interface IScrollViewWrapper {
    default android.widget.IOplusScrollViewExt getExtImpl() {
        return null;
    }
    default android.widget.OverScroller getOverScroller() {
        return null;
    }
}
