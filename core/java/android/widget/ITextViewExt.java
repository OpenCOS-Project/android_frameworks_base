package android.widget;

@android.annotation.Hide
public interface ITextViewExt {
    default void enableRtTextPaint(boolean enabled) {
    }

    default android.graphics.Paint getRtTextPaint() {
        return null;
    }

    default void updateRtTextPaint(android.graphics.Paint paint) {
    }
}
