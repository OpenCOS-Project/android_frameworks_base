package com.android.server.oplus;

public class OplusCustomizeCommonManagerServiceImpl extends android.os.customize.IOplusCustomizeCommonManagerService.Stub {
    @Override
    public android.os.Bundle getPolicy(int arg0, android.os.Bundle arg1) {
        return new android.os.Bundle();
    }

    @Override
    public void handleCmd(int arg0, android.os.Bundle arg1) {
    }

    @Override
    public android.os.Bundle handleCmdExt(int arg0, android.os.Bundle arg1) {
        return new android.os.Bundle();
    }
}
