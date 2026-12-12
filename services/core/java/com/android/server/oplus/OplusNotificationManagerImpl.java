package com.android.server.oplus;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OplusNotificationManagerImpl
        extends android.app.IOplusNotificationManager.Stub {
    private final Context mContext;
    private final Map<String, Integer> mBadgeOptions = new HashMap<>();
    private final Map<String, Boolean> mNumbadgeSupport = new HashMap<>();
    private final Map<String, Integer> mStowOptions = new HashMap<>();
    private final Map<String, Boolean> mAppBanner = new HashMap<>();
    private final Map<String, Integer> mAppVisibility = new HashMap<>();
    private final Map<String, Boolean> mRingtonePermission = new HashMap<>();
    private final Map<String, Boolean> mVibrationPermission = new HashMap<>();
    private final Map<String, String> mStdIds = new HashMap<>();
    private final Map<String, String> mOpenIds = new HashMap<>();
    private boolean mSuppressedByDriveMode;
    private int mZenMode;

    public OplusNotificationManagerImpl(Context context) {
        mContext = context;
    }

    private static String key(String pkg, int uid) {
        return uid + ":" + pkg;
    }

    @Override
    public boolean shouldInterceptSound(String pkg, int uid) {
        return false;
    }

    @Override
    public boolean shouldKeepAlive(String pkg, int uid) {
        return false;
    }

    @Override
    public int getNavigationMode(String pkg, int uid) {
        return 0;
    }

    @Override
    public boolean isDriveNavigationMode(String pkg, int uid) {
        return false;
    }

    @Override
    public boolean isNavigationMode(int mode) {
        return false;
    }

    @Override
    public String[] getEnableNavigationApps(int mode) {
        return new String[0];
    }

    @Override
    public boolean isSuppressedByDriveMode(int uid) {
        return mSuppressedByDriveMode;
    }

    @Override
    public void setSuppressedByDriveMode(boolean suppressed, int uid) {
        mSuppressedByDriveMode = suppressed;
    }

    @Override
    public String getStdid(String pkg, int uid, String id) {
        synchronized (mStdIds) {
            return mStdIds.get(key(pkg, uid));
        }
    }

    @Override
    public void clearStdid(String pkg, int uid, String id) {
        synchronized (mStdIds) {
            mStdIds.remove(key(pkg, uid));
        }
    }

    @Override
    public void setBadgeOption(String pkg, int uid, int option) {
        synchronized (mBadgeOptions) {
            mBadgeOptions.put(key(pkg, uid), option);
        }
    }

    @Override
    public int getBadgeOption(String pkg, int uid) {
        synchronized (mBadgeOptions) {
            Integer value = mBadgeOptions.get(key(pkg, uid));
            return value != null ? value : 0;
        }
    }

    @Override
    public boolean isNumbadgeSupport(String pkg, int uid) {
        synchronized (mNumbadgeSupport) {
            Boolean value = mNumbadgeSupport.get(key(pkg, uid));
            return value != null && value;
        }
    }

    @Override
    public void setNumbadgeSupport(String pkg, int uid, boolean support) {
        synchronized (mNumbadgeSupport) {
            mNumbadgeSupport.put(key(pkg, uid), support);
        }
    }

    @Override
    public int getStowOption(String pkg, int uid) {
        synchronized (mStowOptions) {
            Integer value = mStowOptions.get(key(pkg, uid));
            return value != null ? value : 0;
        }
    }

    @Override
    public void setStowOption(String pkg, int uid, int option) {
        synchronized (mStowOptions) {
            mStowOptions.put(key(pkg, uid), option);
        }
    }

    @Override
    public boolean checkGetStdid(String pkg, int uid, String id) {
        return getStdid(pkg, uid, id) != null;
    }

    @Override
    public void setAppBanner(String pkg, int uid, boolean banner) {
        synchronized (mAppBanner) {
            mAppBanner.put(key(pkg, uid), banner);
        }
    }

    @Override
    public boolean getAppBanner(String pkg, int uid) {
        synchronized (mAppBanner) {
            Boolean value = mAppBanner.get(key(pkg, uid));
            return value == null || value;
        }
    }

    @Override
    public int getAppVisibility(String pkg, int uid) {
        synchronized (mAppVisibility) {
            Integer value = mAppVisibility.get(key(pkg, uid));
            return value != null ? value : 0;
        }
    }

    @Override
    public void setAppVisibility(String pkg, int uid, int visibility) {
        synchronized (mAppVisibility) {
            mAppVisibility.put(key(pkg, uid), visibility);
        }
    }

    @Override
    public void setAppRingtonePermission(String pkg, int uid, boolean granted) {
        synchronized (mRingtonePermission) {
            mRingtonePermission.put(key(pkg, uid), granted);
        }
    }

    @Override
    public boolean isAppRingtonePermissionGranted(String pkg, int uid) {
        synchronized (mRingtonePermission) {
            Boolean value = mRingtonePermission.get(key(pkg, uid));
            return value != null && value;
        }
    }

    @Override
    public void setAppVibrationPermission(String pkg, int uid, boolean granted) {
        synchronized (mVibrationPermission) {
            mVibrationPermission.put(key(pkg, uid), granted);
        }
    }

    @Override
    public boolean isAppVibrationPermissionGranted(String pkg, int uid) {
        synchronized (mVibrationPermission) {
            Boolean value = mVibrationPermission.get(key(pkg, uid));
            return value != null && value;
        }
    }

    @Override
    public boolean canModifyNotificationPermission(String pkg, int uid) {
        int callingUid = Binder.getCallingUid();
        return callingUid == Process.SYSTEM_UID || callingUid == uid;
    }

    @Override
    public String getDynamicRingtone(String pkg, String id) {
        return null;
    }

    @Override
    public String getOpenid(String pkg, int uid, String id) {
        synchronized (mOpenIds) {
            return mOpenIds.get(key(pkg, uid));
        }
    }

    @Override
    public void clearOpenid(String pkg, int uid, String id) {
        synchronized (mOpenIds) {
            mOpenIds.remove(key(pkg, uid));
        }
    }

    @Override
    public boolean checkGetOpenid(String pkg, int uid, String id) {
        return getOpenid(pkg, uid, id) != null;
    }

    @Override
    public Map getAllAppsNotificationPermissions() {
        return new HashMap<>();
    }

    @Override
    public void checkDriveMode(boolean enable, int uid, int mode) {
    }

    @Override
    public void setNotificationListenerAccessGranted(ComponentName component,
            boolean granted, boolean userSet) {
        if (Binder.getCallingUid() != Process.SYSTEM_UID) {
            throw new SecurityException(
                    "setNotificationListenerAccessGranted requires system uid");
        }
        android.app.NotificationManager nm =
                mContext.getSystemService(android.app.NotificationManager.class);
        if (nm != null && component != null) {
            nm.setNotificationListenerAccessGranted(component, granted);
        }
    }

    @Override
    public void setZenMode(int mode, Uri conditionId, String reason) {
        if (Binder.getCallingUid() != Process.SYSTEM_UID) {
            throw new SecurityException("setZenMode requires system uid");
        }
        mZenMode = mode;
        android.app.NotificationManager nm =
                mContext.getSystemService(android.app.NotificationManager.class);
        if (nm != null) {
            nm.setZenMode(mode, conditionId, reason);
        }
    }

    @Override
    public void setStowOptionWithId(String pkg, int uid, int option, String id) {
        setStowOption(pkg, uid, option);
    }

    @Override
    public boolean updateNotificationAction(String pkg, int uid, Bundle bundle) {
        return false;
    }

    @Override
    public List getAllowedNotificationAssistantList() {
        return new ArrayList<>();
    }
}
