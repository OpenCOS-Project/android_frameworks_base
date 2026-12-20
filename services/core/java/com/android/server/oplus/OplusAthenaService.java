package com.android.server.oplus;

import android.app.ActivityManager;
import android.app.IActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Slog;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OplusAthenaService extends Binder {
    private static final String TAG = "OplusAthenaService";
    private static final String DESCRIPTOR = "com.oplus.app.IAthenaService";
    private static final int TRANSACTION_CLEAR_PROCESS = 224;
    private final Context mContext;

    public OplusAthenaService(Context context) {
        mContext = context;
        attachInterface(null, DESCRIPTOR);
    }

    @Override
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags)
            throws RemoteException {
        if (code == INTERFACE_TRANSACTION) {
            reply.writeString(DESCRIPTOR);
            return true;
        }
        if (code == TRANSACTION_CLEAR_PROCESS) {
            data.enforceInterface(DESCRIPTOR);
            Bundle bundle = data.readInt() != 0 ? Bundle.CREATOR.createFromParcel(data) : null;
            clearProcess(bundle);
            if (reply != null) {
                reply.writeNoException();
            }
            return true;
        }
        if (code >= FIRST_CALL_TRANSACTION && code <= LAST_CALL_TRANSACTION) {
            data.enforceInterface(DESCRIPTOR);
            if (reply != null) {
                reply.writeNoException();
            }
            return true;
        }
        return super.onTransact(code, data, reply, flags);
    }

    private void clearProcess(Bundle bundle) {
        final long identity = Binder.clearCallingIdentity();
        try {
            String action = bundle != null ? bundle.getString("action") : null;
            Slog.i(TAG, "clearProcess action=" + action + " keys="
                    + (bundle != null ? bundle.keySet() : null));
            Set<String> exceptions = new HashSet<>();
            Set<String> targets = new HashSet<>();
            if (bundle != null) {
                ArrayList<String> filter = bundle.getStringArrayList("filterapplist");
                if (filter != null) {
                    exceptions.addAll(filter);
                }
                String filterName = bundle.getString("KillAppFilterName");
                if (filterName != null) {
                    exceptions.add(filterName);
                }
                ArrayList<String> list = bundle.getStringArrayList("list");
                if (list != null) {
                    for (String item : list) {
                        if (item != null) {
                            targets.add(item.split("\\|")[0]);
                        }
                    }
                }
            }
            boolean clearAll = targets.isEmpty();
            if (clearAll && "oplus.intent.action.REQUEST_CLEAR_SPEC_APP".equals(action)) {
                return;
            }
            String homePackage = null;
            Intent home = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME);
            ResolveInfo resolved = mContext.getPackageManager().resolveActivity(home, 0);
            if (resolved != null && resolved.activityInfo != null) {
                homePackage = resolved.activityInfo.packageName;
            }
            IActivityManager am = ActivityManager.getService();
            int userId = UserHandle.USER_CURRENT;
            List<ActivityManager.RecentTaskInfo> tasks =
                    am.getRecentTasks(100, 0, userId).getList();
            Set<String> killed = new HashSet<>();
            for (ActivityManager.RecentTaskInfo task : tasks) {
                String pkg = task.baseIntent != null && task.baseIntent.getComponent() != null
                        ? task.baseIntent.getComponent().getPackageName() : null;
                if (pkg == null || pkg.equals(homePackage) || exceptions.contains(pkg)
                        || "com.android.systemui".equals(pkg)
                        || "com.oplus.athena".equals(pkg)
                        || "com.android.launcher".equals(pkg)
                        || "com.android.launcher3".equals(pkg)
                        || "com.android.incallui".equals(pkg)) {
                    continue;
                }
                if (!clearAll && !targets.contains(pkg)) {
                    continue;
                }
                am.removeTask(task.taskId);
                killed.add(pkg);
            }
            for (String pkg : killed) {
                am.forceStopPackage(pkg, userId);
            }
            Slog.i(TAG, "clearProcess killed=" + killed + " exceptions=" + exceptions);
        } catch (Throwable t) {
            Slog.w(TAG, "clearProcess failed", t);
        } finally {
            Binder.restoreCallingIdentity(identity);
        }
    }
}
