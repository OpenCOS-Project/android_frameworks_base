package android.os;

@android.annotation.Hide
public interface IMessageStackWrapper {
    default android.os.Message getStackTopMessage() {
        return null;
    }
    default android.os.Message getSyncHeapHeadMessage() {
        return null;
    }
    default int getSyncHeapMessageCount() {
        return 0;
    }
}
