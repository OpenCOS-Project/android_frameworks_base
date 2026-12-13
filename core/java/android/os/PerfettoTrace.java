package android.os;

/** @hide */
public class PerfettoTrace {
    public static class Category {
        public Category(String name) {
        }
    }

    public static final Category CC_CATEGORY = new Category("cc");
    public static final com.android.internal.dev.perfetto.sdk.PerfettoTrace.Category CC_CATEGORY_V3 = null;
    public static final boolean IS_USE_SDK_TRACING_API_V3 = false;

    public static PerfettoTrackEventExtra.Builder begin(Category category, String name) {
        return new PerfettoTrackEventExtra.Builder();
    }

    public static PerfettoTrackEventExtra.Builder end(Category category) {
        return new PerfettoTrackEventExtra.Builder();
    }

    public static boolean isCcCategoryEnabled() {
        return false;
    }
}
