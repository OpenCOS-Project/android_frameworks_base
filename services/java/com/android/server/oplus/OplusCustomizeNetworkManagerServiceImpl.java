package com.android.server.oplus;

public class OplusCustomizeNetworkManagerServiceImpl extends android.os.customize.IOplusCustomizeNetworkManagerService.Stub {
    @Override
    public void addAppMeteredDataBlackList(java.util.List arg0) {
    }

    @Override
    public void addAppWlanDataBlackList(java.util.List arg0) {
    }

    @Override
    public void addDomainRestrictionList(int arg0, java.util.List arg1) {
    }

    @Override
    public void addNetworkRestriction(int arg0, java.util.List arg1) {
    }

    @Override
    public java.util.List getAppMeteredDataBlackList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getAppWlanDataBlackList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getDomainRestrictionList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getDomainRestrictionMode() {
        return 0;
    }

    @Override
    public java.lang.String getNetworkControlMode(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getNetworkRestrictionList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getNetworkRestrictionMode() {
        return 0;
    }

    @Override
    public int getUserApnMgrPolicies() {
        return 0;
    }

    @Override
    public void removeAllDomainRestrictionList(int arg0) {
    }

    @Override
    public void removeAppMeteredDataBlackList(java.util.List arg0) {
    }

    @Override
    public void removeAppWlanDataBlackList(java.util.List arg0) {
    }

    @Override
    public void removeDomainRestrictionList(int arg0, java.util.List arg1) {
    }

    @Override
    public void removeNetworkRestriction(int arg0, java.util.List arg1) {
    }

    @Override
    public void removeNetworkRestrictionAll(int arg0) {
    }

    @Override
    public void setDomainRestrictionMode(int arg0) {
    }

    @Override
    public void setNetworkControlMode(android.content.ComponentName arg0, int arg1) {
    }

    @Override
    public void setNetworkRestriction(int arg0) {
    }

    @Override
    public void setUserApnMgrPolicies(int arg0) {
    }
}
