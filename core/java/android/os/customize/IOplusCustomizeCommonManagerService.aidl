package android.os.customize;

/** @hide */
interface IOplusCustomizeCommonManagerService {
    oneway void handleCmd(int arg0, in android.os.Bundle arg1);
    android.os.Bundle handleCmdExt(int arg0, in android.os.Bundle arg1);
    android.os.Bundle getPolicy(int arg0, in android.os.Bundle arg1);
}
