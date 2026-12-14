package android.view;

@android.annotation.Hide
public interface IOrientationEventListenerExt {
    int INDEX_DATA_X = 0;
    int INDEX_DATA_Y = 1;
    int INDEX_DATA_Z = 2;
    int SENSOR_EVENT_LENGTH = 3;
    default void enableHook() {
    }
    default int getOrientationSensorType() {
        return 0;
    }
    default int getSampleDelay(int arg0) {
        return 0;
    }
    default void init(android.content.Context arg0) {
    }
    default void onOrientationChanged(int arg0) {
    }
    default float[] preProcessSensorData(android.hardware.SensorEvent arg0) {
        return null;
    }
}
