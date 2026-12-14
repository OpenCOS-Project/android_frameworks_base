package android.view;

@android.annotation.Hide
public interface IScrollabilityCacheWrapper {
    default int getCacheState() {
        return 0;
    }
    default int getFadingStateValue() {
        return 0;
    }
}
