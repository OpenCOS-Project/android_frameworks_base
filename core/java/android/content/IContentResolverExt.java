package android.content;

@android.annotation.Hide
public interface IContentResolverExt {
    default void clearQueryCache() {
    }
    default boolean hookApplyBatch(java.util.ArrayList arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean hookDelete(android.net.Uri arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean hookInsert(android.net.Uri arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean hookQuery(android.net.Uri arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default void setAndCheckQueryCache(android.net.Uri arg0) {
    }
    default void setQueryCache(android.net.Uri arg0, android.os.Bundle arg1) {
    }
    default boolean shouldRejectChimeraProvider(android.net.Uri arg0, android.content.Context arg1, java.lang.String arg2) {
        return false;
    }
    default boolean shouldSkipGmsQuery(android.net.Uri arg0, android.content.Context arg1, java.lang.String arg2) {
        return false;
    }
}
