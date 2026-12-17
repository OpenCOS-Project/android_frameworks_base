package com.android.server.oplus;

public class OplusCustomizeCommonManagerServiceImpl extends android.os.customize.IOplusCustomizeCommonManagerService.Stub {
    private static final java.util.Set<Integer> sInvalidated =
            java.util.concurrent.ConcurrentHashMap.newKeySet();

    @Override
    public android.os.Bundle getPolicy(int arg0, android.os.Bundle arg1) {
        if (sInvalidated.add(arg0)) {
            android.app.PropertyInvalidatedCache.invalidateCache(
                    "cache_key.system_server.common_customize_cache" + arg0);
        }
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
