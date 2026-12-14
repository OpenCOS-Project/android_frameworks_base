package android.content;

@android.annotation.Hide
public interface IClipDataWrapper {
    default android.content.IClipDataExt getExtImpl() {
        return null;
    }
}
