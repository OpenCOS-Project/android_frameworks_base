package android.os;

import android.content.pm.ApplicationInfo;

@android.annotation.Hide
public interface IOneTraceExt {
    void begin(long tag, String name);
    void beginAsync(long tag, String name, int cookie);
    void end(long tag);
    void endAsync(long tag, String name, int cookie);
    void filterSpecialApplication(ApplicationInfo info);
    boolean isEnable(long tag);
    String matchDescriptor(String descriptor);
    void setActiveState(boolean active);
}
