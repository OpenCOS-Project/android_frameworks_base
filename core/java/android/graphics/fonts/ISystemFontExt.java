package android.graphics.fonts;

@android.annotation.Hide
public interface ISystemFontExt {
    public interface IStaticExt {
        default android.text.FontConfig apendIndividualFontFamily(android.text.FontConfig arg0) {
            return null;
        }
        default android.text.FontConfig.NamedFamilyList getIndividualFontFamily() {
            return null;
        }
        default java.lang.String getOemCustomizationConfigXml(java.lang.String arg0) {
            return null;
        }
        default java.lang.String getOemCustomizationFilePath(java.lang.String arg0) {
            return null;
        }
        default java.lang.String getSystemFontConfig(java.lang.String arg0) {
            return null;
        }
        default boolean isFlipfontUsed() {
            return false;
        }
    }
}
