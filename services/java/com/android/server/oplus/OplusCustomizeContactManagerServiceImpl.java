package com.android.server.oplus;

public class OplusCustomizeContactManagerServiceImpl extends android.os.customize.IOplusCustomizeContactManagerService.Stub {
    @Override
    public int getContactBlockPattern() {
        return 0;
    }

    @Override
    public int getContactMatchPattern() {
        return 0;
    }

    @Override
    public int getContactNumberHideMode() {
        return 0;
    }

    @Override
    public int getContactNumberMaskEnable() {
        return 0;
    }

    @Override
    public int getContactOutgoOrIncomePattern() {
        return 0;
    }

    @Override
    public boolean isContactBlackListEnable() {
        return false;
    }

    @Override
    public boolean isForbidCallLogEnable() {
        return false;
    }

    @Override
    public boolean setContactBlackListEnable(boolean arg0) {
        return false;
    }

    @Override
    public boolean setContactBlockPattern(int arg0) {
        return false;
    }

    @Override
    public boolean setContactMatchPattern(int arg0) {
        return false;
    }

    @Override
    public boolean setContactNumberHideMode(int arg0) {
        return false;
    }

    @Override
    public boolean setContactNumberMaskEnable(int arg0) {
        return false;
    }

    @Override
    public boolean setContactOutgoOrIncomePattern(int arg0) {
        return false;
    }

    @Override
    public boolean setForbidCallLogEnable(int arg0) {
        return false;
    }
}
