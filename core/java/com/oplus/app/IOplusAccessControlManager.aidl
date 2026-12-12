package com.oplus.app;

/** @hide */
interface IOplusAccessControlManager {
    void setAccessControlAppsInfo(String packageName, in Map<String, String> info, int user);
    Map<String, String> getAccessControlAppsInfo(String packageName, int user);
    void setAccessControlEnabled(String packageName, boolean enabled, int user);
    boolean getAccessControlEnabled(String packageName, int user);
    void addEncryptPass(String packageName, int a, int b);
    boolean isEncryptPass(String packageName, int a);
    boolean isEncryptedPackage(String packageName, int user);
    boolean registerAccessControlObserver(String packageName, com.oplus.app.IOplusAccessControlObserver observer);
    boolean unregisterAccessControlObserver(String packageName, com.oplus.app.IOplusAccessControlObserver observer);
    void updateRusList(int type, in List<String> a, in List<String> b);
}
