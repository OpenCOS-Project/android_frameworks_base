package android.os;

import java.util.Objects;

@android.annotation.Hide
public interface ILooperStaticWrapper {
    default Looper newVirtualLooper(String name, int id) {
        HandlerThread thread = new HandlerThread(name + "-" + id);
        thread.start();
        Looper looper = Objects.requireNonNull(thread.getLooper());
        looper.getQueue().mMessageQueueExt = new OplusMessageQueueExt();
        return looper;
    }
}
