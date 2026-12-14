package com.oplus.thermalcontrol;

@android.annotation.Hide
public interface IThermalStatusListener extends android.os.IInterface {
    java.lang.String DESCRIPTOR = "com.oplus.thermalcontrol.IThermalStatusListener";
    default void empty1() {
    }
    default void empty2() {
    }
    default void notifyAmbientThermal(int arg0) {
    }
    default void notifyMultiPotsThermal(int arg0, int[] arg1, int[] arg2) {
    }
    default void notifyThermalBroadCast(int arg0, int arg1) {
    }
    default void notifyThermalSource(int arg0, int arg1, java.lang.String arg2) {
    }
    default void notifyThermalStatus(int arg0) {
    }
    default void notifyTsensorTemp(int arg0) {
    }
    public static abstract class Stub extends android.os.Binder implements com.oplus.thermalcontrol.IThermalStatusListener {
        static final int TRANSACTION_empty1 = 1;
        static final int TRANSACTION_empty2 = 2;
        static final int TRANSACTION_notifyAmbientThermal = 5;
        static final int TRANSACTION_notifyMultiPotsThermal = 8;
        static final int TRANSACTION_notifyThermalBroadCast = 4;
        static final int TRANSACTION_notifyThermalSource = 6;
        static final int TRANSACTION_notifyThermalStatus = 3;
        static final int TRANSACTION_notifyTsensorTemp = 7;
        public Stub() {
        }
        public static com.oplus.thermalcontrol.IThermalStatusListener asInterface(android.os.IBinder arg0) {
            return null;
        }
        public static java.lang.String getDefaultTransactionName(int arg0) {
            return null;
        }
        public android.os.IBinder asBinder() {
            return this;
        }
        public java.lang.String getTransactionName(int arg0) {
            return null;
        }
        public boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
            return false;
        }
    }
}
