package vendor.oplus.hardware.stability.oplus_project;

@android.annotation.Hide
public interface IOplusProject extends android.os.IInterface {
    java.lang.String DESCRIPTOR = null;
    java.lang.String HASH = "3e738561c0bfdc622a1c84face254caf0c887c8f";
    int VERSION = 3;
    default java.lang.String getInterfaceHash() {
        return null;
    }
    default int getInterfaceVersion() {
        return 0;
    }
    default java.lang.String get_dram_freq() {
        return null;
    }
    default int get_eng_version() {
        return 0;
    }
    default java.lang.String get_force_reboot() {
        return null;
    }
    default int get_ftmmode() {
        return 0;
    }
    default java.lang.String get_hungtask() {
        return null;
    }
    default java.lang.String get_mt_gpio() {
        return null;
    }
    default java.lang.String get_ocp() {
        return null;
    }
    default java.lang.String get_opboot() {
        return null;
    }
    default int get_operator_name() {
        return 0;
    }
    default java.lang.String get_oplusocp_status(int arg0) {
        return null;
    }
    default java.lang.String get_opluspoff_reason(int arg0) {
        return null;
    }
    default java.lang.String get_opluspon_reason(int arg0) {
        return null;
    }
    default int get_pcb_version() {
        return 0;
    }
    default java.lang.String get_phoenix() {
        return null;
    }
    default java.lang.String get_pmic_info() {
        return null;
    }
    default java.lang.String get_poff_reason() {
        return null;
    }
    default java.lang.String get_pon_reason() {
        return null;
    }
    default int get_project() {
        return 0;
    }
    default int get_rf_type() {
        return 0;
    }
    default int get_sau() {
        return 0;
    }
    default java.lang.String get_serial_ID() {
        return null;
    }
    default java.lang.String get_shutdown_detect() {
        return null;
    }
    default boolean is_ufs_devices() {
        return false;
    }
    default java.lang.String miscModule2Load() {
        return null;
    }
    default java.lang.String miscModuleBlocklist() {
        return null;
    }
    default java.lang.String miscReadLinkedModules() {
        return null;
    }
    default int[] readAgingData(int arg0) {
        return null;
    }
    default java.lang.String read_op1_record_info() {
        return null;
    }
    default java.lang.String read_theia_node(int arg0) {
        return null;
    }
    default boolean saveAgingData(int arg0, int[] arg1, int arg2) {
        return false;
    }
    default boolean set_opboot(java.lang.String arg0) {
        return false;
    }
    default boolean set_phoenix(java.lang.String arg0) {
        return false;
    }
    default boolean set_shutdown_detect(java.lang.String arg0) {
        return false;
    }
    default boolean write_op1_record_info(java.lang.String arg0) {
        return false;
    }
    default boolean write_theia_node(int arg0, java.lang.String arg1) {
        return false;
    }
    public static abstract class Stub extends android.os.Binder implements vendor.oplus.hardware.stability.oplus_project.IOplusProject {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_get_dram_freq = 33;
        static final int TRANSACTION_get_eng_version = 1;
        static final int TRANSACTION_get_force_reboot = 2;
        static final int TRANSACTION_get_ftmmode = 3;
        static final int TRANSACTION_get_hungtask = 4;
        static final int TRANSACTION_get_mt_gpio = 5;
        static final int TRANSACTION_get_ocp = 6;
        static final int TRANSACTION_get_opboot = 7;
        static final int TRANSACTION_get_operator_name = 8;
        static final int TRANSACTION_get_oplusocp_status = 9;
        static final int TRANSACTION_get_opluspoff_reason = 10;
        static final int TRANSACTION_get_opluspon_reason = 11;
        static final int TRANSACTION_get_pcb_version = 12;
        static final int TRANSACTION_get_phoenix = 13;
        static final int TRANSACTION_get_pmic_info = 14;
        static final int TRANSACTION_get_poff_reason = 15;
        static final int TRANSACTION_get_pon_reason = 16;
        static final int TRANSACTION_get_project = 17;
        static final int TRANSACTION_get_rf_type = 18;
        static final int TRANSACTION_get_sau = 19;
        static final int TRANSACTION_get_serial_ID = 20;
        static final int TRANSACTION_get_shutdown_detect = 21;
        static final int TRANSACTION_is_ufs_devices = 22;
        static final int TRANSACTION_miscModule2Load = 23;
        static final int TRANSACTION_miscModuleBlocklist = 24;
        static final int TRANSACTION_miscReadLinkedModules = 25;
        static final int TRANSACTION_readAgingData = 26;
        static final int TRANSACTION_read_op1_record_info = 34;
        static final int TRANSACTION_read_theia_node = 27;
        static final int TRANSACTION_saveAgingData = 28;
        static final int TRANSACTION_set_opboot = 29;
        static final int TRANSACTION_set_phoenix = 30;
        static final int TRANSACTION_set_shutdown_detect = 31;
        static final int TRANSACTION_write_op1_record_info = 35;
        static final int TRANSACTION_write_theia_node = 32;
        public Stub() {
        }
        public static vendor.oplus.hardware.stability.oplus_project.IOplusProject asInterface(android.os.IBinder arg0) {
            return null;
        }
        public android.os.IBinder asBinder() {
            return this;
        }
        public boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
            return false;
        }
    }
}
