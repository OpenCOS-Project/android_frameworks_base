package android.os.customize;

/** @hide */
interface IOplusCustomizePackageManagerService {
    void addDisabledDeactivateMdmPackages(in List arg0);
    void removeDisabledDeactivateMdmPackages(in List arg0);
    void removeAllDisabledDeactivateMdmPackages();
    List getDisabledDeactivateMdmPackages();
    boolean isDisabledDeactivateMdmPackage(String arg0);
    void addDisallowedUninstallPackages(in List arg0);
    void removeDisallowedUninstallPackages(in List arg0);
    void removeAllDisallowedUninstallPackages();
    List getDisallowUninstallPackageList();
    void clearAppData(String arg0);
    List getClearAppName();
    boolean setCustomizeDefaultApp(String arg0, String arg1);
    String getCustomizeDefaultApp(String arg0);
    void removeCustomizeDefaultApp(String arg0);
    void setAdbInstallUninstallDisabled(boolean arg0);
    boolean getAdbInstallUninstallDisabled();
    void setInstallSysAppBundle(in android.os.Bundle arg0);
    android.os.Bundle getInstallSysAppBundle();
    List getPrivInstallSysAppList();
    List getDetachableInstallSysAppList();
    List getAllInstallSysAppList();
    Map getContainOplusCertificatePackages();
    boolean isOplusCertificatePackage(String arg0);
    boolean setSuperWhiteList(in List arg0);
    List getSuperWhiteList();
    boolean clearSuperWhiteList(in List arg0);
    boolean clearAllSuperWhiteList();
}
