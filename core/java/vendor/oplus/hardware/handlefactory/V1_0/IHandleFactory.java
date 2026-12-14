package vendor.oplus.hardware.handlefactory.V1_0;

@android.annotation.Hide
public interface IHandleFactory extends android.os.IHwInterface {
    java.lang.String kInterfaceName = "vendor.oplus.hardware.handlefactory@1.0::IHandleFactory";
    public static vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory asInterface(android.os.IHwBinder arg0) {
        return null;
    }
    public static vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory castFrom(android.os.IHwInterface arg0) {
        return null;
    }
    public static vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory getService() {
        return null;
    }
    public static vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory getService(java.lang.String arg0) {
        return null;
    }
    public static vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory getService(java.lang.String arg0, boolean arg1) {
        return null;
    }
    public static vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory getService(boolean arg0) {
        return null;
    }
    default android.os.IHwBinder asBinder() {
        return null;
    }
    default void debug(android.os.NativeHandle arg0, java.util.ArrayList arg1) {
    }
    default android.os.NativeHandle getHandle(java.lang.String arg0, int arg1) {
        return null;
    }
    default java.util.ArrayList getHashChain() {
        return null;
    }
    default java.util.ArrayList interfaceChain() {
        return null;
    }
    default java.lang.String interfaceDescriptor() {
        return null;
    }
    default void ioctrl(java.lang.String arg0, int arg1, int arg2, int arg3, vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory.ioctrlCallback arg4) {
    }
    default boolean linkToDeath(android.os.IHwBinder.DeathRecipient arg0, long arg1) {
        return false;
    }
    default void notifySyspropsChanged() {
    }
    default void ping() {
    }
    default void read(java.lang.String arg0, int arg1, vendor.oplus.hardware.handlefactory.V1_0.IHandleFactory.readCallback arg2) {
    }
    default void setHALInstrumentation() {
    }
    default boolean unlinkToDeath(android.os.IHwBinder.DeathRecipient arg0) {
        return false;
    }
    default int write(java.lang.String arg0, int arg1, java.lang.String arg2) {
        return 0;
    }
    public interface ioctrlCallback {
        default void onValues(int arg0, int arg1) {
        }
    }
    public interface readCallback {
        default void onValues(int arg0, java.lang.String arg1) {
        }
    }
}
