package com.android.server.oplus;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;

import java.util.HashMap;
import java.util.Map;

public class OplusCustomizeServiceImpl extends android.os.customize.IOplusCustomizeService.Stub {
    private final Context mContext;
    private final Map<String, IBinder> mServices = new HashMap<>();

    public OplusCustomizeServiceImpl(Context context) {
        mContext = context;
    }

    @Override
    public void checkPermission() {
    }

    @Override
    public IBinder getDeviceManagerServiceByName(String name) {
        if (name == null) {
            return null;
        }
        synchronized (mServices) {
            IBinder service = mServices.get(name);
            if (service != null) {
                return service;
            }
            service = createService(name);
            if (service != null) {
                mServices.put(name, service);
            }
            return service;
        }
    }

    private IBinder createService(String name) {
        switch (name) {
            case "OplusCustomizeApplicationManagerService":
                return new OplusCustomizeApplicationManagerServiceImpl();
            case "OplusCustomizeCommonManagerService":
                return new OplusCustomizeCommonManagerServiceImpl();
            case "OplusCustomizeConnectivityManagerService":
                return new OplusCustomizeConnectivityManagerServiceImpl();
            case "OplusCustomizeContactManagerService":
                return new OplusCustomizeContactManagerServiceImpl();
            case "OplusCustomizeControlerManagerService":
                return new OplusCustomizeControlerManagerServiceImpl(mContext);
            case "OplusCustomizeInputMethodManagerService":
                return new OplusCustomizeInputMethodManagerServiceImpl();
            case "OplusCustomizeModuleControlManagerService":
                return new OplusCustomizeModuleControlManagerServiceImpl();
            case "OplusCustomizeNetworkManagerService":
                return new OplusCustomizeNetworkManagerServiceImpl();
            case "OplusCustomizePackageManagerService":
                return new OplusCustomizePackageManagerServiceImpl();
            case "OplusCustomizePhoneManagerService":
                return new OplusCustomizePhoneManagerServiceImpl();
            case "OplusCustomizeRestrictionManagerService":
                return new OplusCustomizeRestrictionManagerServiceImpl();
            case "OplusCustomizeSecurityManagerService":
                return new OplusCustomizeSecurityManagerServiceImpl();
            case "OplusCustomizeSettingsManagerService":
                return new OplusCustomizeSettingsManagerServiceImpl();
            case "OplusCustomizeStateManagerService":
                return new OplusCustomizeStateManagerServiceImpl();
            case "OplusCustomizeVpnManagerService":
                return new OplusCustomizeVpnManagerServiceImpl();
            default:
                return null;
        }
    }

    @Override
    public boolean isOTAUpdated() {
        return false;
    }

    @Override
    public boolean isPlatformSigned(int uid) {
        if (uid == Process.SYSTEM_UID) {
            return true;
        }
        PackageManager pm = mContext.getPackageManager();
        String[] packages = pm.getPackagesForUid(uid);
        if (packages == null) {
            return false;
        }
        for (String pkg : packages) {
            if (pm.checkSignatures(pkg, "android") == PackageManager.SIGNATURE_MATCH) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isSimUnlockedState() {
        TelephonyManager tm = mContext.getSystemService(TelephonyManager.class);
        return tm != null && tm.getSimState() == TelephonyManager.SIM_STATE_READY;
    }

    @Override
    public int readBusinessFlag() {
        return Settings.Global.getInt(mContext.getContentResolver(),
                "oplus_customize_business_flag", 0);
    }

    @Override
    public void writeBusinessFlag(int flag) {
        if (Binder.getCallingUid() != Process.SYSTEM_UID) {
            throw new SecurityException("writeBusinessFlag requires system uid");
        }
        Settings.Global.putInt(mContext.getContentResolver(),
                "oplus_customize_business_flag", flag);
    }
}
