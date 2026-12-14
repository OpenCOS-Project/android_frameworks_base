package android.content.pm.dex;

@android.annotation.Hide
public interface IDexMetadataHelperExt {
    public interface IStaticExt {
        default java.io.File findDexMetadataForFile(java.io.File arg0) {
            return null;
        }
        default boolean isDexMetadataFile(java.io.File arg0) {
            return false;
        }
    }
}
