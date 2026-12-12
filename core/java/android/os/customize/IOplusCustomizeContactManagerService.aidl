package android.os.customize;

/** @hide */
interface IOplusCustomizeContactManagerService {
    boolean setContactBlackListEnable(boolean arg0);
    boolean isContactBlackListEnable();
    boolean setContactBlockPattern(int arg0);
    int getContactBlockPattern();
    boolean setContactMatchPattern(int arg0);
    int getContactMatchPattern();
    boolean setContactOutgoOrIncomePattern(int arg0);
    int getContactOutgoOrIncomePattern();
    boolean setContactNumberHideMode(int arg0);
    int getContactNumberHideMode();
    boolean setContactNumberMaskEnable(int arg0);
    int getContactNumberMaskEnable();
    boolean setForbidCallLogEnable(int arg0);
    boolean isForbidCallLogEnable();
}
