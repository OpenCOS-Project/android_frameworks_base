package android.app;

@android.annotation.Hide
public interface IActivityWrapper {
    default android.app.IActivityExt getExtImpl() {
        return null;
    }
}
