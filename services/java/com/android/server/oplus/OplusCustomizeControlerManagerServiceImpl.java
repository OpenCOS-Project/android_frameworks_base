package com.android.server.oplus;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.PowerManager;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OplusCustomizeControlerManagerServiceImpl
        extends android.os.customize.IOplusCustomizeControlerManagerService.Stub {
    private final Context mContext;
    private final Set<String> mAccessibilityWhitelist = new HashSet<>();
    private final Map<String, Boolean> mKeyguardPolicies = new HashMap<>();
    private final Map<ComponentName, List> mCustomSettingsMenus = new HashMap<>();
    private String mCustomAnimationPath;
    private String mCustomSoundPath;
    private boolean mDisableKeyguardForgetPassword;
    private int mMaxDelayTimeForCustomizeRebootanim;

    public OplusCustomizeControlerManagerServiceImpl(Context context) {
        mContext = context;
    }

    private void enforceSystemCaller(String method) {
        int uid = Binder.getCallingUid();
        if (uid != Process.SYSTEM_UID && uid != Process.SHELL_UID) {
            throw new SecurityException(method + " requires system uid");
        }
    }

    @Override
    public void addAccessibilityServiceToWhiteList(List list) {
        enforceSystemCaller("addAccessibilityServiceToWhiteList");
        if (list == null) {
            return;
        }
        synchronized (mAccessibilityWhitelist) {
            for (Object item : list) {
                if (item != null) {
                    mAccessibilityWhitelist.add(String.valueOf(item));
                }
            }
        }
    }

    @Override
    public void deleteAccessibilityServiceWhiteList() {
        enforceSystemCaller("deleteAccessibilityServiceWhiteList");
        synchronized (mAccessibilityWhitelist) {
            mAccessibilityWhitelist.clear();
        }
    }

    @Override
    public void disableAccessibilityService(ComponentName component) {
        enforceSystemCaller("disableAccessibilityService");
        setAccessibilityServiceEnabled(component, false);
    }

    @Override
    public void enableAccessibilityService(ComponentName component) {
        enforceSystemCaller("enableAccessibilityService");
        setAccessibilityServiceEnabled(component, true);
    }

    private void setAccessibilityServiceEnabled(ComponentName component, boolean enabled) {
        if (component == null) {
            return;
        }
        String flat = component.flattenToString();
        String current = Settings.Secure.getString(mContext.getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        Set<String> services = new HashSet<>();
        if (!TextUtils.isEmpty(current)) {
            for (String service : current.split(":")) {
                if (!TextUtils.isEmpty(service)) {
                    services.add(service);
                }
            }
        }
        if (enabled) {
            services.add(flat);
        } else {
            services.remove(flat);
        }
        Settings.Secure.putString(mContext.getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES,
                TextUtils.join(":", services));
        Settings.Secure.putInt(mContext.getContentResolver(),
                Settings.Secure.ACCESSIBILITY_ENABLED, services.isEmpty() ? 0 : 1);
    }

    @Override
    public boolean formatSDCard(String path) {
        enforceSystemCaller("formatSDCard");
        return false;
    }

    @Override
    public List getAccessibilityService() {
        List result = new ArrayList<>();
        String current = Settings.Secure.getString(mContext.getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        if (!TextUtils.isEmpty(current)) {
            for (String service : current.split(":")) {
                if (!TextUtils.isEmpty(service)) {
                    result.add(service);
                }
            }
        }
        return result;
    }

    @Override
    public List getAccessibilityServiceWhiteList() {
        synchronized (mAccessibilityWhitelist) {
            return new ArrayList<>(mAccessibilityWhitelist);
        }
    }

    @Override
    public boolean getAirplaneMode(ComponentName component) {
        return Settings.Global.getInt(mContext.getContentResolver(),
                Settings.Global.AIRPLANE_MODE_ON, 0) != 0;
    }

    @Override
    public String getCustomAnimationPath() {
        return mCustomAnimationPath;
    }

    @Override
    public String getCustomSoundPath() {
        return mCustomSoundPath;
    }

    @Override
    public String getEnabledAccessibilityServicesName() {
        String current = Settings.Secure.getString(mContext.getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        return current != null ? current : "";
    }

    @Override
    public void installSystemUpdate(String path) {
        enforceSystemCaller("installSystemUpdate");
        throw new UnsupportedOperationException("installSystemUpdate is not supported");
    }

    @Override
    public boolean isAccessibilityServiceEnabled() {
        return Settings.Secure.getInt(mContext.getContentResolver(),
                Settings.Secure.ACCESSIBILITY_ENABLED, 0) != 0;
    }

    @Override
    public boolean isDisableKeyguardForgetPassword() {
        return mDisableKeyguardForgetPassword;
    }

    @Override
    public boolean isDisabledKeyguardPolicy(String policy) {
        synchronized (mKeyguardPolicies) {
            Boolean value = mKeyguardPolicies.get(policy);
            return value != null && value;
        }
    }

    @Override
    public void rebootDevice() {
        enforceSystemCaller("rebootDevice");
        PowerManager pm = mContext.getSystemService(PowerManager.class);
        if (pm != null) {
            pm.reboot(null);
        }
    }

    @Override
    public void removeAccessibilityServiceFromWhiteList(List list) {
        enforceSystemCaller("removeAccessibilityServiceFromWhiteList");
        if (list == null) {
            return;
        }
        synchronized (mAccessibilityWhitelist) {
            for (Object item : list) {
                mAccessibilityWhitelist.remove(String.valueOf(item));
            }
        }
    }

    @Override
    public void setAirplaneMode(ComponentName component, boolean enabled) {
        enforceSystemCaller("setAirplaneMode");
        Settings.Global.putInt(mContext.getContentResolver(),
                Settings.Global.AIRPLANE_MODE_ON, enabled ? 1 : 0);
        Intent intent = new Intent(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        intent.putExtra("state", enabled);
        mContext.sendBroadcastAsUser(intent, android.os.UserHandle.ALL);
    }

    @Override
    public void setCustomAnimationPath(String path) {
        enforceSystemCaller("setCustomAnimationPath");
        mCustomAnimationPath = path;
    }

    @Override
    public void setCustomSettingsMenu(ComponentName component, List list) {
        enforceSystemCaller("setCustomSettingsMenu");
        if (component != null) {
            synchronized (mCustomSettingsMenus) {
                mCustomSettingsMenus.put(component, list);
            }
        }
    }

    @Override
    public void setCustomSoundPath(String path) {
        enforceSystemCaller("setCustomSoundPath");
        mCustomSoundPath = path;
    }

    @Override
    public boolean setDisableKeyguardForgetPassword(boolean disabled) {
        enforceSystemCaller("setDisableKeyguardForgetPassword");
        mDisableKeyguardForgetPassword = disabled;
        return true;
    }

    @Override
    public void setDisabledKeyguardPolicy(boolean disabled, String policy) {
        enforceSystemCaller("setDisabledKeyguardPolicy");
        if (policy != null) {
            synchronized (mKeyguardPolicies) {
                mKeyguardPolicies.put(policy, disabled);
            }
        }
    }

    @Override
    public void setMaxDelayTimeForCustomizeRebootanim(int delayMs) {
        enforceSystemCaller("setMaxDelayTimeForCustomizeRebootanim");
        mMaxDelayTimeForCustomizeRebootanim = delayMs;
    }

    @Override
    public boolean setSysTime(ComponentName component, long timeMs) {
        enforceSystemCaller("setSysTime");
        android.app.AlarmManager am =
                mContext.getSystemService(android.app.AlarmManager.class);
        if (am == null) {
            return false;
        }
        am.setTime(timeMs);
        return true;
    }

    @Override
    public void shutdownDevice() {
        enforceSystemCaller("shutdownDevice");
        PowerManager pm = mContext.getSystemService(PowerManager.class);
        if (pm != null) {
            pm.shutdown(false, null, false);
        }
    }

    @Override
    public void wipeDeviceData() {
        enforceSystemCaller("wipeDeviceData");
        throw new UnsupportedOperationException("wipeDeviceData is not supported");
    }
}
