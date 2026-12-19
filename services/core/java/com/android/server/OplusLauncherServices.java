package com.android.server;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.IBinder;
import android.os.ServiceManager;
import android.os.SystemProperties;

import com.android.server.oplus.OplusAccessControlService;
import com.android.server.oplus.OplusAthenaService;
import com.android.server.oplus.OplusActivityTaskManagerImpl;
import com.android.server.oplus.OplusCustomizeServiceImpl;
import com.android.server.oplus.OplusDeviceCaseManagerImpl;
import com.android.server.oplus.OplusFingerprintManagerImpl;
import com.android.server.oplus.OplusLockPatternUtilsImpl;
import com.android.server.oplus.OplusMediaControlManagerImpl;
import com.android.server.oplus.OplusInputManagerImpl;
import com.android.server.oplus.OplusNotificationManagerImpl;
import com.android.server.oplus.OplusPackageManagerImpl;
import com.android.server.oplus.OplusPowerManagerImpl;
import com.android.server.oplus.OplusScreenModeImpl;
import com.android.server.oplus.OplusScreenshotManagerImpl;
import com.android.server.oplus.OplusStatusBarManagerImpl;
import com.android.server.oplus.OplusTileManagerServiceImpl;
import com.android.server.oplus.OplusWindowManagerImpl;

public class OplusLauncherServices {
    private static OplusAccessControlService sAccessControlService;
    private static IBinder sActivityTaskExtension;
    private static IBinder sStatusBarExtension;
    private static IBinder sPackageExtension;
    private static IBinder sNotificationExtension;
    private static IBinder sWindowExtension;
    private static IBinder sLockSettingsExtension;
    private static IBinder sInputExtension;
    private static OplusPowerManagerImpl sPowerExtension;
    private static IBinder sFingerprintExtension;

    public static void attachExtension(android.os.Binder binder, IBinder extension) {
        if (enabled() && binder != null && extension != null) {
            binder.setExtension(extension);
        }
    }

    public static boolean enabled() {
        return SystemProperties.getBoolean("ro.config.oplus_launcher", false);
    }

    public static void publish(Context context) {
        if (!enabled()) {
            return;
        }
        ServiceManager.addService("OPLUSExService", new OplusExService());
        ServiceManager.addService("oplus_vrr_service", new OPlusRefreshRateService());
        ServiceManager.addService("opluscustomize", new OplusCustomizeServiceImpl(context));
        ServiceManager.addService("oplus_tile", new OplusTileManagerServiceImpl());
        ServiceManager.addService("oplus_media_control", new OplusMediaControlManagerImpl());
        ServiceManager.addService("color_screenshot", new OplusScreenshotManagerImpl(context));
        ServiceManager.addService("oplus_devicecase", new OplusDeviceCaseManagerImpl());
        ServiceManager.addService("oplusscreenmode", new OplusScreenModeImpl());
        ServiceManager.addService("oplus_accesscontrol", accessControlService(context));
        ServiceManager.addService("athenaservice", new OplusAthenaService(context));
    }

    public static synchronized OplusAccessControlService accessControlService(Context context) {
        if (sAccessControlService == null) {
            sAccessControlService = new OplusAccessControlService(context);
        }
        return sAccessControlService;
    }

    public static Intent accessControlUnlockIntent(Context context, Intent intent,
            ActivityInfo activityInfo, String callingPackage, int callingUid, int userId) {
        try {
            if (!enabled() || intent == null || activityInfo == null) {
                return null;
            }
            String targetPackage = activityInfo.packageName;
            if (targetPackage == null
                    || "com.oplus.safecenter".equals(targetPackage)
                    || targetPackage.equals(callingPackage)
                    || "com.oplus.safecenter".equals(callingPackage)
                    || "android".equals(callingPackage)
                    || intent.hasCategory(Intent.CATEGORY_HOME)) {
                return null;
            }
            OplusAccessControlService service = sAccessControlService;
            if (service == null || !service.isPackageLocked(targetPackage, userId)) {
                return null;
            }
            Intent unlock = new Intent();
            unlock.setComponent(new ComponentName("com.oplus.safecenter",
                    "com.oplus.safecenter.privacy.view.password.AppUnlockPasswordActivity"));
            unlock.putExtra(Intent.EXTRA_INTENT, intent);
            unlock.putExtra("Access_Control_Package_Name", targetPackage);
            unlock.putExtra("Access_Control_Package_UserId", userId);
            unlock.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            return unlock;
        } catch (Throwable t) {
            return null;
        }
    }

    public static synchronized IBinder createActivityTaskExtension(Context context) {
        if (sActivityTaskExtension == null) {
            sActivityTaskExtension = new OplusActivityTaskManagerImpl();
        }
        return sActivityTaskExtension;
    }

    public static synchronized IBinder createStatusBarExtension(Context context) {
        if (sStatusBarExtension == null) {
            sStatusBarExtension = new OplusStatusBarManagerImpl(context);
        }
        return sStatusBarExtension;
    }

    public static synchronized IBinder createPackageExtension(Context context) {
        if (sPackageExtension == null) {
            sPackageExtension = new OplusPackageManagerImpl();
        }
        return sPackageExtension;
    }

    public static synchronized IBinder createNotificationExtension(Context context) {
        if (sNotificationExtension == null) {
            sNotificationExtension = new OplusNotificationManagerImpl(context);
        }
        return sNotificationExtension;
    }

    public static synchronized IBinder createWindowExtension(Context context) {
        if (sWindowExtension == null) {
            sWindowExtension = new OplusWindowManagerImpl();
        }
        return sWindowExtension;
    }

    public static synchronized IBinder createPowerExtension(Context context) {
        if (sPowerExtension == null) {
            sPowerExtension = new OplusPowerManagerImpl(context);
        }
        return sPowerExtension;
    }

    public static synchronized void onPowerExtensionSystemReady() {
        if (sPowerExtension != null) {
            sPowerExtension.onSystemReady();
        }
    }

    public static synchronized IBinder createInputExtension(Context context) {
        if (sInputExtension == null) {
            sInputExtension = new OplusInputManagerImpl();
        }
        return sInputExtension;
    }

    public static synchronized IBinder createFingerprintExtension(Context context) {
        if (sFingerprintExtension == null) {
            sFingerprintExtension = new OplusFingerprintManagerImpl(context);
        }
        return sFingerprintExtension;
    }

    public static synchronized IBinder createLockSettingsExtension(Context context) {
        if (sLockSettingsExtension == null) {
            sLockSettingsExtension = new OplusLockPatternUtilsImpl(context);
        }
        return sLockSettingsExtension;
    }
}
