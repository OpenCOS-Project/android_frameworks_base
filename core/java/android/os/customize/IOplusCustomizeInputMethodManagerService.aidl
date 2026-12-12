package android.os.customize;

/** @hide */
interface IOplusCustomizeInputMethodManagerService {
    boolean setDefaultInputMethod(String arg0);
    String getDefaultInputMethod();
    boolean clearDefaultInputMethod();
}
