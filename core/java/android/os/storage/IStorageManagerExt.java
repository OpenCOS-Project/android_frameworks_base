package android.os.storage;

@android.annotation.Hide
public interface IStorageManagerExt {
    default boolean isCustomerSdcardWIPData() {
        return false;
    }
}
