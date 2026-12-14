package android.app;

@android.annotation.Hide
public interface IApplicationExt {
    default void hookAttach(android.app.Application arg0) {
    }
    default void hookBeforeAttach(android.content.Context arg0) {
    }
    default void hookOnCreate(android.app.Application arg0) {
    }
}
