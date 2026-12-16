package android.graphics;

@android.annotation.Hide
public interface IBitmapStaticExt {
    int DEFAULT_TRACE_BACKTRACE_MAX_LENGTH = 10;
    int DEFAULT_TRACE_CREATE_THRESHOLD = 1048576;
    int DEFAULT_TRACE_FLAG = 0;
    default void clearIgnoreAllocation() {
    }
    default java.util.Map getAllBitmapWithCreateInfo() {
        return java.util.Collections.emptyMap();
    }
    default java.util.Map getRedundancyBitmaps() {
        return java.util.Collections.emptyMap();
    }
    default java.util.List getRedundancyWithCreateInfos() {
        return java.util.Collections.emptyList();
    }
    default int getTraceBacktraceMaxLength() {
        return DEFAULT_TRACE_BACKTRACE_MAX_LENGTH;
    }
    default int getTraceFlag() {
        return DEFAULT_TRACE_FLAG;
    }
    default int getTrackCreateThreshold() {
        return DEFAULT_TRACE_CREATE_THRESHOLD;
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
        return arg0 == null ? null : android.graphics.Bitmap.wrapHardwareBuffer(arg0, arg1);
    }
    public static class BitmapCreateInfo {
        private long mCreateTime;
        private int mSize;
        private java.util.List mTraces;
        public BitmapCreateInfo(java.util.List arg0, long arg1, int arg2) {
            mTraces = arg0;
            mCreateTime = arg1;
            mSize = arg2;
        }
        public long getCreateTime() {
            return mCreateTime;
        }
        public int getSize() {
            return mSize;
        }
        public java.util.List getTraces() {
            return mTraces != null ? mTraces : java.util.Collections.emptyList();
        }
    }
}
