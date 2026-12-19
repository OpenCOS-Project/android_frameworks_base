package android.os;

/** @hide */
public class OplusBatteryManager {
    public static final String ACTION_ADDITIONAL_BATTERY_CHANGED =
            "android.intent.action.ADDITIONAL_BATTERY_CHANGED";
    public static final String ACTION_UI_BATTERY_CHANGED =
            "android.intent.action.UI_BATTERY_CHANGED";
    public static final String EXTRA_BATTERY_CHG_BALANCE_TYPE = "battery_charge_balance_type";
    public static final String EXTRA_BATTERY_CURRENT = "batterycurrent";
    public static final String EXTRA_BATTERY_MIN_VOLTAGE_TYPE = "battery_min_voltage_type";
    public static final String EXTRA_BATTERY_NOTIFY_CODE = "notifycode";
    public static final String EXTRA_BATTERY_NOW_VOLTAGE_TYPE = "battery_now_voltage_type";
    public static final String EXTRA_BATTERY_QUIET_THERM_TYPE = "battery_quiet_therm_type";
    public static final String EXTRA_BATTERY_REALTIME_CAPATICAL = "realtime_capatical";
    public static final String EXTRA_BATTERY_SOC_JUMP = "soc_jump";
    public static final String EXTRA_BMS_HEATING_STATUS = "bms_heating_status";
    public static final String EXTRA_CHARGER_TECHNOLOGY = "chargertechnology";
    public static final String EXTRA_CHARGER_VOLTAGE = "chargervoltage";
    public static final String EXTRA_CHARGE_FAST_CHARGER = "chargefastcharger";
    public static final String EXTRA_CHARGE_PLUGGED = "chargeplugged";
    public static final String EXTRA_CHG_WATTAGE = "chargewattage";
    public static final String EXTRA_ENVIRONMENT_TEMP_TYPE = "environment_temp_type";
    public static final String EXTRA_FAST_CHG_TYPE = "fast_chg_type";
    public static final String EXTRA_OTG_ONLINE = "otgonline";
    public static final String EXTRA_PPS_CHG_MODE = "pps_chg_mode";
    public static final int EXTRA_SLOW_CHARGE_DISABLE = 0;
    public static final int EXTRA_SLOW_CHARGE_ENABLE = 1;
    public static final String EXTRA_USER_DISABLE = "user_disable";
    public static final String EXTRA_USER_ENABLE = "user_enable";
    public static final String EXTRA_WIRELESS_DEVIATED_CHG_TYPE = "wireless_deviated_chg_type";
    public static final String EXTRA_WIRELESS_FAST_CHG_TYPE = "wireless_fast_chg_type";
    public static final String EXTRA_WIRELESS_REVERSE_CHG_TYPE = "wireless_reverse_chg_type";
    public static final int FAST_CHARGER_TECHNOLOGY = 1;
    public static final int NORMAL_CHARGER_TECHNOLOGY = 0;
    public static final int STATUS_BMS_HEATING_ACTIVE = 1;
    public static final int STATUS_BMS_HEATING_DONE = 2;
    public static final int STATUS_BMS_HEATING_INACTIVE = 0;
    public static final int STATUS_BMS_HEATING_QUIT = 3;
    public static final int TURN_OFF_FUEL_GUAGE_BUIRD_POINT = 5;
    public static final int TURN_ON_FUEL_GUAGE_BUIRD_POINT = 4;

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

    public int getBattPPSChgIng() {
        return -1;
    }

    public int getBattPPSChgPower() {
        return -1;
    }

    public float getBeginDecimal() {
        return 0;
    }

    public int getBmsHeatingStatus() {
        return -1;
    }

    public int getChargerTechnology() {
        return 0;
    }

    public int getChargingModeInGsmCall() {
        return -1;
    }

    public String getChgConfig(int type, String key, int def) {
        return "-1";
    }

    public int getCustomSelectChgMode() {
        return -1;
    }

    public String getDecimalData() {
        return "-1";
    }

    public String getDeepSleepClustersSleepWake() {
        return "";
    }

    public float getEndDecimal() {
        return 0;
    }

    public String getPowerbankInfo(String name, int type) {
        return "";
    }

    public int getPsyBatteryHmac() {
        return -1;
    }

    public int getPsyBatteryLevel() {
        return -1;
    }

    public int getPsyBatteryNotify() {
        return -1;
    }

    public int getPsyBatteryRm() {
        return -1;
    }

    public int getPsyChargeTech() {
        return -1;
    }

    public int getPsyOtgOnline() {
        return 0;
    }

    public String getQuickModeGain() {
        return "";
    }

    public String getReserveSocDebug() {
        return "";
    }

    public int getSmartChgMode() {
        return -1;
    }

    public int getUIsohValue() {
        return -1;
    }

    public int getWiredOtgOnline() {
        return 0;
    }

    public int getWirelessAdapterPower() {
        return -1;
    }

    public int getWirelessPenPresent() {
        return -1;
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

    public int getWirelessUserSleepMode() {
        return 0;
    }

    public boolean isCameraOn() {
        return false;
    }

    public int nightstandby(int mode) {
        return -1;
    }

    public int setBatteryLogPush(String value) {
        return -1;
    }

    public int setChargerCycle(String value) {
        return -1;
    }

    public void setChargingLevel(String level, String value) {
    }

    public int setChargingModeInGsmCall(String value) {
        return -1;
    }

    public int setChgConfig(int type, String key, int value) {
        return -1;
    }

    public int setChgOlcConfig(String value) {
        return -1;
    }

    public int setChgRusConfig(String value) {
        return -1;
    }

    public int setCustomSelectChgMode(int mode, boolean enable) {
        return -1;
    }

    public void setPsyMmiChgEn(String value) {
    }

    public int setPsySlowChgEnable(int a, int b, int c) {
        return -1;
    }

    public int setReserveSocDebug(String value) {
        return -1;
    }

    public int setSmartChgMode(String value) {
        return -1;
    }

    public int setSmartCoolDown(int a, int b, String value) {
        return -1;
    }

    public int setSuperEnduranceCount(int count) {
        return -1;
    }

    public int setSuperEnduranceStatus(boolean enable) {
        return -1;
    }

    public int setTbattPwrOff(int value) {
        return -1;
    }

    public void setWirelessPenSoc(String value) {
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

    public void setWirelessUserSleepMode(String mode) {
    }

    public int setWlsThirdPartitionInfo(String value) {
        return -1;
    }

    public boolean tripOstatsTempCalc() {
        return false;
    }
}
