package android.view;

import java.util.concurrent.Executor;

/** @hide */
public class InfoMonitorListener {
    private final Executor mExecutor;

    public InfoMonitorListener(Executor executor) {
        mExecutor = executor;
    }

    public void onLayerStatus(String layer) {
    }

    public static void register(InfoMonitorListener listener, int type, String layer) {
    }

    public static void unregister(InfoMonitorListener listener) {
    }
}
