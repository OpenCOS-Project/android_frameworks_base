package android.content;

@android.annotation.Hide
public interface IContentProviderExt {
    default java.lang.String adjustCallingPkg(android.content.ContentProvider arg0, android.content.AttributionSource arg1) {
        return null;
    }
    default android.os.Bundle checkExternalDeviceMediaQuery(android.content.AttributionSource arg0, android.net.Uri arg1, android.os.Bundle arg2) {
        return null;
    }
    default void init(android.content.ContentProvider arg0) {
    }
    default boolean isAllowCrossUser(int arg0, int arg1) {
        return false;
    }
}
