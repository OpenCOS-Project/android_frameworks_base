package android.content.pm;

@android.annotation.Hide
public interface IPackageParserExt {
    default void hookParseActivityAlias(android.content.pm.PackageParser.Activity arg0, android.content.res.Resources arg1, android.content.res.XmlResourceParser arg2, android.content.pm.PackageParser.Activity arg3) {
    }
    default void hookSetMaxAspectRatio(android.content.pm.PackageParser.Package arg0, float arg1) {
    }
    public interface IStaticExt {
        default void adjustPermissionInParseBaseApkCommon(android.content.pm.PackageParser.Package arg0) {
        }
        default void hookUpdateApplicationInfo(android.content.pm.IApplicationInfoExt arg0, android.content.pm.pkg.FrameworkPackageUserState arg1) {
        }
        default boolean skipValidateName(java.lang.String arg0) {
            return false;
        }
    }
}
