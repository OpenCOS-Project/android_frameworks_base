package android.os;

/** @hide */
public class OplusBatteryManager {
    private static final String POWERSHARE_SERVICE =
            "vendor.aospa.powershare.IPowerShare/default";
    private static final String POWERSHARE_DESCRIPTOR =
            "vendor.aospa.powershare.IPowerShare";
    private static final int TRANSACTION_IS_ENABLED = IBinder.FIRST_CALL_TRANSACTION + 1;
    private static final int TRANSACTION_SET_ENABLED = IBinder.FIRST_CALL_TRANSACTION + 2;

    public OplusBatteryManager() {
    }

    private IBinder getPowerShare() {
        return ServiceManager.getService(POWERSHARE_SERVICE);
    }

    public String getWirelessTXEnable() {
        IBinder service = getPowerShare();
        if (service == null) {
            return "disable";
        }
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        try {
            data.writeInterfaceToken(POWERSHARE_DESCRIPTOR);
            service.transact(TRANSACTION_IS_ENABLED, data, reply, 0);
            reply.readException();
            return reply.readBoolean() ? "enable" : "disable";
        } catch (RemoteException e) {
            return "disable";
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    public void setWirelessTXEnable(String enable) {
        IBinder service = getPowerShare();
        if (service == null) {
            return;
        }
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        try {
            data.writeInterfaceToken(POWERSHARE_DESCRIPTOR);
            data.writeBoolean("1".equals(enable) || "enable".equals(enable));
            service.transact(TRANSACTION_SET_ENABLED, data, reply, 0);
            reply.readException();
            reply.readBoolean();
        } catch (RemoteException e) {
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    public String getWirelessUserSleepMode() {
        return "0";
    }

    public void setWirelessUserSleepMode(String mode) {
    }

    public String getWiredOtgOnline() {
        return "0";
    }

    public int getPsyOtgOnline() {
        return 0;
    }

    public int getChargerTechnology() {
        return 0;
    }

    public void setChargingLevel(String level, String value) {
    }

    public void setCustomSelectChgMode(int mode, boolean enable) {
    }
}
