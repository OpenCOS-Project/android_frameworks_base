package android.os;

@android.annotation.Hide
public interface IEnvironmentExt {
    default void adjustListInGetInternalMediaDirectories(java.util.List arg0, android.content.Context arg1) {
    }
    default boolean interceptMaybeTranslateEmulatedPathToInternal() {
        return false;
    }
    default boolean isWhiteListMcp() {
        return false;
    }
}
