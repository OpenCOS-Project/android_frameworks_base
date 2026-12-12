package android.os;

@android.annotation.Hide
public interface IMessageQueueExt {
    IMessageQueueExt EMPTY = new IMessageQueueExt() {};

    default void setOCDMessageQueue(Object queue) {}

    default Object getOCDMessageQueueObj() {
        return null;
    }

    default boolean hasOCDQueue() {
        return getOCDMessageQueueObj() != null;
    }
}

final class OplusMessageQueueExt implements IMessageQueueExt {
    private volatile Object mOcdMessageQueue;

    @Override
    public void setOCDMessageQueue(Object queue) {
        mOcdMessageQueue = queue;
    }

    @Override
    public Object getOCDMessageQueueObj() {
        return mOcdMessageQueue;
    }
}
