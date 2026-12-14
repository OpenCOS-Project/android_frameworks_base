package android.os;

@android.annotation.Hide
public interface IAnrLogEnhancementHelperExt {
    java.lang.String ATTACHAPPLICATIONLOCKED = "attachApplicationLocked";
    java.lang.String BINDSERVICE = "bindService";
    java.lang.String BINDSERVICELOCKED = "bindServiceLocked";
    java.lang.String BROADCASTINTENTLOCKED = "broadcastIntentLocked";
    java.lang.String CREATESERVICE = "createService";
    java.lang.String DELIVERINPUTEVENT = "deliverInputEvent";
    java.lang.String DYNAMICRECEIVER = "dynamic_receiver";
    java.lang.String GETCONTENTPROVIDER = "getContentProvider";
    java.lang.String INPUT_POKEUSERACTIVITY = "input_pokeUserActivity";
    java.lang.String INSTALLPROVIDER = "installProvider";
    java.lang.String PUBLISHCONTENTPROVIDERS = "publishContentProviders";
    java.lang.String STARTSERVICELOCKED = "startServiceLocked";
    java.lang.String STATICRECEIVER = "static_receiver";
    default long getCallStartTime() {
        return 0L;
    }
    default void printSlowLog(long arg0, java.lang.String arg1, int arg2, boolean arg3) {
    }
    default void recordBarrierMessageInfo(android.os.MessageQueue arg0, android.os.Message arg1) {
    }
}
