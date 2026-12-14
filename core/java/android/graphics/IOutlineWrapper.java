package android.graphics;

@android.annotation.Hide
public interface IOutlineWrapper {
    default android.graphics.IOutlineExt getExtImpl() {
        return null;
    }
}
