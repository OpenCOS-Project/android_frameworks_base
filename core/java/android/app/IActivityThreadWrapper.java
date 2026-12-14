package android.app;

@android.annotation.Hide
public interface IActivityThreadWrapper {
    default java.util.List getAllApplications() {
        return null;
    }
    default java.lang.String getProcessNameSafely() {
        return null;
    }
    default void scheduleTrimMemory(int arg0) {
    }
    default void setInstrumentation(android.app.Instrumentation arg0) {
    }
}
