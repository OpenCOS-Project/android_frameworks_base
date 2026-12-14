package android.os;

@android.annotation.Hide
public interface IUserManagerExt {
    default boolean isMultiAppUserId(int arg0) {
        return false;
    }
}
