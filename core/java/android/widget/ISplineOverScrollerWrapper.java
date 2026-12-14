package android.widget;

@android.annotation.Hide
public interface ISplineOverScrollerWrapper {
    default android.content.Context getContext() {
        return null;
    }
    default float getFlingFriction() {
        return 0f;
    }
    default float getPhysicalCoeff() {
        return 0f;
    }
    default double getSplineFlingDistance(int arg0) {
        return 0d;
    }
    default int getSplineFlingDuration(int arg0) {
        return 0;
    }
    default float[] getSplinePosition() {
        return null;
    }
}
