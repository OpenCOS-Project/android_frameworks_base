package android.app;

@android.annotation.Hide
public interface IInstrumentationExt {
    default boolean beginHookExecStartActivity(android.content.Intent arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default android.os.Bundle hookExecStartActivity(android.app.Activity arg0, android.content.Context arg1, android.os.Bundle arg2, android.content.Intent arg3) {
        return null;
    }
}
