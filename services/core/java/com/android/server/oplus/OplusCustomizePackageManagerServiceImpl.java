package com.android.server.oplus;

public class OplusCustomizePackageManagerServiceImpl extends android.os.customize.IOplusCustomizePackageManagerService.Stub {
    @Override
    public void addDisabledDeactivateMdmPackages(java.util.List arg0) {
    }

    @Override
    public void addDisallowedUninstallPackages(java.util.List arg0) {
    }

    @Override
    public boolean clearAllSuperWhiteList() {
        return false;
    }

    @Override
    public void clearAppData(java.lang.String arg0) {
    }

    @Override
    public boolean clearSuperWhiteList(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean getAdbInstallUninstallDisabled() {
        return false;
    }

    @Override
    public java.util.List getAllInstallSysAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getClearAppName() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.Map getContainOplusCertificatePackages() {
        return new java.util.HashMap<>();
    }

    @Override
    public java.lang.String getCustomizeDefaultApp(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getDetachableInstallSysAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getDisabledDeactivateMdmPackages() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getDisallowUninstallPackageList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.os.Bundle getInstallSysAppBundle() {
        return new android.os.Bundle();
    }

    @Override
    public java.util.List getPrivInstallSysAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getSuperWhiteList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean isDisabledDeactivateMdmPackage(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isOplusCertificatePackage(java.lang.String arg0) {
        return false;
    }

    @Override
    public void removeAllDisabledDeactivateMdmPackages() {
    }

    @Override
    public void removeAllDisallowedUninstallPackages() {
    }

    @Override
    public void removeCustomizeDefaultApp(java.lang.String arg0) {
    }

    @Override
    public void removeDisabledDeactivateMdmPackages(java.util.List arg0) {
    }

    @Override
    public void removeDisallowedUninstallPackages(java.util.List arg0) {
    }

    @Override
    public void setAdbInstallUninstallDisabled(boolean arg0) {
    }

    @Override
    public boolean setCustomizeDefaultApp(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void setInstallSysAppBundle(android.os.Bundle arg0) {
    }

    @Override
    public boolean setSuperWhiteList(java.util.List arg0) {
        return false;
    }
}
