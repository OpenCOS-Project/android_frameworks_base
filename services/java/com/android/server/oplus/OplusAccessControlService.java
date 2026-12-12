package com.android.server.oplus;

import android.content.Context;
import android.os.Binder;
import android.os.Environment;
import android.os.Process;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.AtomicFile;
import android.util.Slog;
import android.util.Xml;

import com.oplus.app.IOplusAccessControlManager;
import com.oplus.app.IOplusAccessControlObserver;
import com.oplus.app.OplusAccessControlInfo;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OplusAccessControlService extends IOplusAccessControlManager.Stub {
    private static final String TAG = "OplusAccessControlService";

    private final Context mContext;
    private final AtomicFile mFile;
    private final RemoteCallbackList<IOplusAccessControlObserver> mObservers =
            new RemoteCallbackList<>();
    private final Map<String, Map<String, String>> mAppsInfo = new HashMap<>();
    private final Map<String, Boolean> mEnabled = new HashMap<>();
    private final Map<String, String> mPasswordHashes = new HashMap<>();
    private final Map<Integer, List<String>> mRusLists = new HashMap<>();
    private final SecureRandom mRandom = new SecureRandom();

    public OplusAccessControlService(Context context) {
        mContext = context;
        File dir = new File(Environment.getDataSystemDirectory(), "oplus");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        mFile = new AtomicFile(new File(dir, "oplus_accesscontrol.xml"));
        load();
    }

    private static String key(String packageName, int user) {
        return user + ":" + packageName;
    }

    private void enforceSystemCaller(String method) {
        int uid = Binder.getCallingUid();
        if (uid != Process.SYSTEM_UID && uid != Process.SHELL_UID) {
            throw new SecurityException(method + " requires system uid");
        }
    }

    @Override
    public void setAccessControlAppsInfo(String packageName, Map<String, String> info,
            int user) {
        enforceSystemCaller("setAccessControlAppsInfo");
        if (packageName == null) {
            return;
        }
        synchronized (mAppsInfo) {
            if (info == null || info.isEmpty()) {
                mAppsInfo.remove(key(packageName, user));
            } else {
                mAppsInfo.put(key(packageName, user), new HashMap<>(info));
            }
        }
        save();
        notifyEncryptStateChange();
    }

    @Override
    public Map<String, String> getAccessControlAppsInfo(String packageName, int user) {
        synchronized (mAppsInfo) {
            Map<String, String> info = mAppsInfo.get(key(packageName, user));
            return info != null ? new HashMap<>(info) : new HashMap<>();
        }
    }

    @Override
    public void setAccessControlEnabled(String packageName, boolean enabled, int user) {
        enforceSystemCaller("setAccessControlEnabled");
        if (packageName == null) {
            return;
        }
        synchronized (mEnabled) {
            mEnabled.put(key(packageName, user), enabled);
        }
        save();
        notifyEncryptEnableChange(enabled);
    }

    @Override
    public boolean getAccessControlEnabled(String packageName, int user) {
        synchronized (mEnabled) {
            Boolean enabled = mEnabled.get(key(packageName, user));
            return enabled != null && enabled;
        }
    }

    @Override
    public void addEncryptPass(String packageName, int a, int b) {
        enforceSystemCaller("addEncryptPass");
        if (packageName == null) {
            return;
        }
        byte[] salt = new byte[16];
        mRandom.nextBytes(salt);
        String stored = Base64.getEncoder().encodeToString(salt) + ":"
                + hash(salt, a, b);
        synchronized (mPasswordHashes) {
            mPasswordHashes.put(packageName, stored);
        }
        save();
    }

    @Override
    public boolean isEncryptPass(String packageName, int a) {
        String stored;
        synchronized (mPasswordHashes) {
            stored = mPasswordHashes.get(packageName);
        }
        if (stored == null) {
            return false;
        }
        String[] parts = stored.split(":", 2);
        if (parts.length != 2) {
            return false;
        }
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        return MessageDigest.isEqual(
                parts[1].getBytes(StandardCharsets.UTF_8),
                hash(salt, a, 0).getBytes(StandardCharsets.UTF_8))
                || MessageDigest.isEqual(
                        parts[1].getBytes(StandardCharsets.UTF_8),
                        hash(salt, 0, a).getBytes(StandardCharsets.UTF_8));
    }

    private static String hash(byte[] salt, int a, int b) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(salt);
            digest.update((a + ":" + b).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean isEncryptedPackage(String packageName, int user) {
        if (!getAccessControlEnabled(packageName, user)) {
            return false;
        }
        synchronized (mAppsInfo) {
            return mAppsInfo.containsKey(key(packageName, user));
        }
    }

    public boolean isPackageLocked(String packageName, int user) {
        return isEncryptedPackage(packageName, user);
    }

    @Override
    public boolean registerAccessControlObserver(String packageName,
            IOplusAccessControlObserver observer) {
        return observer != null && mObservers.register(observer);
    }

    @Override
    public boolean unregisterAccessControlObserver(String packageName,
            IOplusAccessControlObserver observer) {
        return observer != null && mObservers.unregister(observer);
    }

    @Override
    public void updateRusList(int type, List<String> a, List<String> b) {
        enforceSystemCaller("updateRusList");
        synchronized (mRusLists) {
            List<String> combined = new ArrayList<>();
            if (a != null) {
                combined.addAll(a);
            }
            if (b != null) {
                combined.addAll(b);
            }
            mRusLists.put(type, combined);
        }
        save();
    }

    private void notifyEncryptStateChange() {
        int count = mObservers.beginBroadcast();
        try {
            for (int i = 0; i < count; i++) {
                try {
                    mObservers.getBroadcastItem(i)
                            .onEncryptStateChange(new OplusAccessControlInfo());
                } catch (RemoteException e) {
                }
            }
        } finally {
            mObservers.finishBroadcast();
        }
    }

    private void notifyEncryptEnableChange(boolean enabled) {
        int count = mObservers.beginBroadcast();
        try {
            for (int i = 0; i < count; i++) {
                try {
                    mObservers.getBroadcastItem(i).onEncryptEnableChange(enabled);
                } catch (RemoteException e) {
                }
            }
        } finally {
            mObservers.finishBroadcast();
        }
    }

    private void load() {
        if (!mFile.getBaseFile().exists()) {
            return;
        }
        try (FileInputStream in = mFile.openRead()) {
            XmlPullParser parser = Xml.newPullParser();
            parser.setInput(in, StandardCharsets.UTF_8.name());
            int event;
            String currentKey = null;
            while ((event = parser.next()) != XmlPullParser.END_DOCUMENT) {
                if (event != XmlPullParser.START_TAG) {
                    continue;
                }
                String tag = parser.getName();
                if ("app".equals(tag)) {
                    currentKey = parser.getAttributeValue(null, "key");
                    String enabled = parser.getAttributeValue(null, "enabled");
                    if (currentKey != null && enabled != null) {
                        mEnabled.put(currentKey, Boolean.parseBoolean(enabled));
                    }
                    if (currentKey != null) {
                        mAppsInfo.put(currentKey, new HashMap<>());
                    }
                } else if ("info".equals(tag) && currentKey != null) {
                    String name = parser.getAttributeValue(null, "name");
                    String value = parser.getAttributeValue(null, "value");
                    Map<String, String> info = mAppsInfo.get(currentKey);
                    if (info != null && name != null) {
                        info.put(name, value);
                    }
                } else if ("password".equals(tag)) {
                    String pkg = parser.getAttributeValue(null, "package");
                    String hash = parser.getAttributeValue(null, "hash");
                    if (pkg != null && hash != null) {
                        mPasswordHashes.put(pkg, hash);
                    }
                }
            }
        } catch (Exception e) {
            Slog.w(TAG, "Failed to load access control state", e);
        }
    }

    private void save() {
        FileOutputStream out = null;
        try {
            out = mFile.startWrite();
            XmlSerializer serializer = Xml.newSerializer();
            serializer.setOutput(out, StandardCharsets.UTF_8.name());
            serializer.startDocument(StandardCharsets.UTF_8.name(), true);
            serializer.startTag(null, "accesscontrol");
            synchronized (mAppsInfo) {
                for (Map.Entry<String, Map<String, String>> entry : mAppsInfo.entrySet()) {
                    serializer.startTag(null, "app");
                    serializer.attribute(null, "key", entry.getKey());
                    Boolean enabled;
                    synchronized (mEnabled) {
                        enabled = mEnabled.get(entry.getKey());
                    }
                    serializer.attribute(null, "enabled",
                            String.valueOf(enabled != null && enabled));
                    for (Map.Entry<String, String> info : entry.getValue().entrySet()) {
                        serializer.startTag(null, "info");
                        serializer.attribute(null, "name", info.getKey());
                        serializer.attribute(null, "value",
                                info.getValue() != null ? info.getValue() : "");
                        serializer.endTag(null, "info");
                    }
                    serializer.endTag(null, "app");
                }
            }
            synchronized (mEnabled) {
                for (Map.Entry<String, Boolean> entry : mEnabled.entrySet()) {
                    boolean present;
                    synchronized (mAppsInfo) {
                        present = mAppsInfo.containsKey(entry.getKey());
                    }
                    if (!present) {
                        serializer.startTag(null, "app");
                        serializer.attribute(null, "key", entry.getKey());
                        serializer.attribute(null, "enabled",
                                String.valueOf(entry.getValue()));
                        serializer.endTag(null, "app");
                    }
                }
            }
            synchronized (mPasswordHashes) {
                for (Map.Entry<String, String> entry : mPasswordHashes.entrySet()) {
                    serializer.startTag(null, "password");
                    serializer.attribute(null, "package", entry.getKey());
                    serializer.attribute(null, "hash", entry.getValue());
                    serializer.endTag(null, "password");
                }
            }
            serializer.endTag(null, "accesscontrol");
            serializer.endDocument();
            mFile.finishWrite(out);
        } catch (IOException e) {
            Slog.w(TAG, "Failed to save access control state", e);
            if (out != null) {
                mFile.failWrite(out);
            }
        }
    }
}
