package android.database.sqlite;

@android.annotation.Hide
public interface ISQLiteConnectionExt {
    default boolean isInMemoryDb() {
        return false;
    }
    default boolean isReadOnlyDb() {
        return false;
    }
    default void updateConfig(boolean arg0, boolean arg1) {
    }
}
