package android.os.customize;

/** @hide */
interface IOplusCustomizeNetworkManagerService {
    void setNetworkRestriction(int arg0);
    void addNetworkRestriction(int arg0, in List arg1);
    void removeNetworkRestriction(int arg0, in List arg1);
    void removeNetworkRestrictionAll(int arg0);
    List getNetworkRestrictionList(int arg0);
    void setUserApnMgrPolicies(int arg0);
    int getUserApnMgrPolicies();
    void addAppMeteredDataBlackList(in List arg0);
    void addAppWlanDataBlackList(in List arg0);
    void removeAppMeteredDataBlackList(in List arg0);
    void removeAppWlanDataBlackList(in List arg0);
    List getAppMeteredDataBlackList();
    List getAppWlanDataBlackList();
    void setNetworkControlMode(in android.content.ComponentName arg0, int arg1);
    String getNetworkControlMode(String arg0);
    int getNetworkRestrictionMode();
    void setDomainRestrictionMode(int arg0);
    int getDomainRestrictionMode();
    void addDomainRestrictionList(int arg0, in List arg1);
    List getDomainRestrictionList(int arg0);
    void removeDomainRestrictionList(int arg0, in List arg1);
    void removeAllDomainRestrictionList(int arg0);
}
