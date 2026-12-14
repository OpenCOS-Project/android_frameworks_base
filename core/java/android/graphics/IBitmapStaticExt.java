package android.graphics;

@android.annotation.Hide
public interface IBitmapStaticExt {
    int DEFAULT_TRACE_BACKTRACE_MAX_LENGTH = 10;
    int DEFAULT_TRACE_CREATE_THRESHOLD = 1048576;
    int DEFAULT_TRACE_FLAG = 0;
    default void clearIgnoreAllocation() {
    }
    default java.util.Map getAllBitmapWithCreateInfo() {
        return null;
    }
    default java.util.Map getRedundancyBitmaps() {
        return null;
    }
    default java.util.List getRedundancyWithCreateInfos() {
        return null;
    }
    default int getTraceBacktraceMaxLength() {
        return 0;
    }
    default int getTraceFlag() {
        return 0;
    }
    default int getTrackCreateThreshold() {
        return 0;
    }
    default boolean isIgnoreAllocation(boolean arg0) {
        return false;
    }
    default void openTrace(int arg0) {
    }
    default void setTraceBacktraceMaxLength(int arg0) {
    }
    default void setTrackCreateThreshold(int arg0) {
    }
    default void traceCreateBitmap(android.graphics.Bitmap arg0) {
    }
    default android.graphics.Bitmap wrapHardwareBufferWithoutAllocation(android.hardware.HardwareBuffer arg0, android.graphics.ColorSpace arg1) {
        return null;
    }
    public static class BitmapCreateInfo {
        private long mCreateTime;
        private int mSize;
        private java.util.List mTraces;
        public BitmapCreateInfo(java.util.List arg0, long arg1, int arg2) {
        }
        public long getCreateTime() {
            return 0L;
        }
        public int getSize() {
            return 0;
        }
        public java.util.List getTraces() {
            return null;
        }
    }
}
