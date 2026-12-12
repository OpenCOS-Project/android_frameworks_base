package android.os.customize;

/** @hide */
interface IOplusCustomizeModuleControlManagerService {
    boolean getModuleControlStateByType(int arg0);
    boolean getModuleControlStateByTypeBundle(int arg0, in android.os.Bundle arg1);
    boolean getModuleControlStateByTypeAdmin(int arg0, in android.content.ComponentName arg1, in android.os.Bundle arg2);
}
