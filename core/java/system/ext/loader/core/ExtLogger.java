package system.ext.loader.core;

@android.annotation.Hide
public class ExtLogger {
    private static final system.ext.loader.core.ExtLogger.ILogger DEFAULT = null;
    private static system.ext.loader.core.ExtLogger.ILogger sLogger = null;
    public ExtLogger() {
    }
    public static void d(java.lang.String arg0, java.lang.String arg1) {
    }
    public static void d(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
    }
    public static void e(java.lang.String arg0, java.lang.String arg1) {
    }
    public static void e(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
    }
    public static void i(java.lang.String arg0, java.lang.String arg1) {
    }
    public static void i(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
    }
    private static system.ext.loader.core.ExtLogger.ILogger logger() {
        return null;
    }
    public static void set(system.ext.loader.core.ExtLogger.ILogger arg0) {
    }
    public static void v(java.lang.String arg0, java.lang.String arg1) {
    }
    public static void v(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
    }
    public static void w(java.lang.String arg0, java.lang.String arg1) {
    }
    public static void w(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
    }
    public interface ILogger {
        default void d(java.lang.String arg0, java.lang.String arg1) {
        }
        default void d(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        }
        default void e(java.lang.String arg0, java.lang.String arg1) {
        }
        default void e(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        }
        default void i(java.lang.String arg0, java.lang.String arg1) {
        }
        default void i(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        }
        default void v(java.lang.String arg0, java.lang.String arg1) {
        }
        default void v(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        }
        default void w(java.lang.String arg0, java.lang.String arg1) {
        }
        default void w(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        }
    }
}
