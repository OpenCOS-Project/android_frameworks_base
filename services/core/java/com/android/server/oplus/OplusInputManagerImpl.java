package com.android.server.oplus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class OplusInputManagerImpl extends Binder implements IInterface {
    private static final String TAG = "OplusInputManagerImpl";
    private static final String DESCRIPTOR = "android.hardware.input.IOplusInputManager";
    private static final int TRANSACTION_WRITE_DOUBLE_TAP_BY_DEVICE =
            IBinder.FIRST_CALL_TRANSACTION + 19;
    private static final int TRANSACTION_WRITE_DOUBLE_TAP =
            IBinder.FIRST_CALL_TRANSACTION + 20;

    public OplusInputManagerImpl() {
        attachInterface(this, DESCRIPTOR);
    }

    @Override
    public IBinder asBinder() {
        return this;
    }

    private boolean writeDoubleTapNode(int requestType, String info) {
        boolean enable = info == null || !info.contains("state=0");
        Slog.i(TAG, "writeDoubleTapEnableNode requestType=" + requestType
                + " info=" + info + " enable=" + enable);
        File[] devices = new File("/sys/class/touchscreen").listFiles();
        if (devices == null) {
            return false;
        }
        boolean written = false;
        for (File device : devices) {
            File node = new File(device, "double_tap_enabled");
            if (!node.exists()) {
                continue;
            }
            try {
                Files.write(node.toPath(),
                        (enable ? "1" : "0").getBytes(StandardCharsets.UTF_8));
                written = true;
            } catch (Exception e) {
                Slog.e(TAG, "Failed to write " + node, e);
            }
        }
        return written;
    }

    @Override
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags)
            throws RemoteException {
        if (code >= IBinder.FIRST_CALL_TRANSACTION
                && code <= IBinder.LAST_CALL_TRANSACTION) {
            data.enforceInterface(DESCRIPTOR);
            Slog.i(TAG, "onTransact code=" + code);
            if (code == TRANSACTION_WRITE_DOUBLE_TAP_BY_DEVICE) {
                data.readInt();
                int requestType = data.readInt();
                String info = data.readString();
                boolean result = writeDoubleTapNode(requestType, info);
                if (reply != null) {
                    reply.writeNoException();
                    reply.writeBoolean(result);
                }
                return true;
            }
            if (code == TRANSACTION_WRITE_DOUBLE_TAP) {
                int requestType = data.readInt();
                String info = data.readString();
                boolean result = writeDoubleTapNode(requestType, info);
                if (reply != null) {
                    reply.writeNoException();
                    reply.writeBoolean(result);
                }
                return true;
            }
            if (reply != null) {
                reply.writeNoException();
                reply.writeInt(0);
                reply.writeInt(0);
                reply.writeString(null);
            }
            return true;
        }
        return super.onTransact(code, data, reply, flags);
    }
}
