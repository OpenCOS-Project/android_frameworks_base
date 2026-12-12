package com.android.server.oplus;

public class OplusCustomizeConnectivityManagerServiceImpl extends android.os.customize.IOplusCustomizeConnectivityManagerService.Stub {
    @Override
    public boolean addBluetoothDevicesToBlackLists(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean addBluetoothDevicesToWhiteLists(java.util.List arg0) {
        return false;
    }

    @Override
    public java.util.List getBluetoothDevicesFromBlackLists() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getBluetoothDevicesFromWhiteLists() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getBluetoothPolicies() {
        return 0;
    }

    @Override
    public java.lang.String getDevicePosition(android.content.ComponentName arg0) {
        return null;
    }

    @Override
    public int getSecurityLevel() {
        return 0;
    }

    @Override
    public int getWifiApPolicies() {
        return 0;
    }

    @Override
    public java.lang.String getWifiMacAddress() {
        return null;
    }

    @Override
    public java.util.List getWifiRestrictionList(java.lang.String arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getWlanApClientBlackList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getWlanApClientWhiteList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getWlanConfiguration() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getWlanPolicies(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public boolean isBlackListedDevice(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isGPSDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isGPSTurnOn(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isNetworkSettingsResetDisabled() {
        return false;
    }

    @Override
    public boolean isUnSecureSoftApDisabled() {
        return false;
    }

    @Override
    public boolean isUserProfilesDisabled() {
        return false;
    }

    @Override
    public boolean isWhiteListedDevice(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isWifiApDisabled() {
        return false;
    }

    @Override
    public boolean isWifiAutoConnectionDisabled() {
        return false;
    }

    @Override
    public boolean isWifiEditDisabled() {
        return false;
    }

    @Override
    public boolean isWifiP2pDisabled() {
        return false;
    }

    @Override
    public boolean isWlanForceDisabled() {
        return false;
    }

    @Override
    public boolean isWlanForceEnabled() {
        return false;
    }

    @Override
    public boolean removeBluetoothDevicesFromBlackLists(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean removeBluetoothDevicesFromWhiteLists(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean removeFromRestrictionList(java.util.List arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean removeWlanApClientBlackList(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean setBluetoothPolicies(int arg0) {
        return false;
    }

    @Override
    public void setGPSDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public boolean setNetworkSettingsResetDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setSecurityLevel(int arg0) {
        return false;
    }

    @Override
    public boolean setUnSecureSoftApDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setUserProfilesDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setWifiApDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setWifiApPolicies(int arg0) {
        return false;
    }

    @Override
    public boolean setWifiAutoConnectionDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setWifiEditDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setWifiP2pDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean setWifiRestrictionList(java.util.List arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean setWlanApClientBlackList(java.util.List arg0) {
        return false;
    }

    @Override
    public boolean setWlanPolicies(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public void turnOnGPS(android.content.ComponentName arg0, boolean arg1) {
    }
}
