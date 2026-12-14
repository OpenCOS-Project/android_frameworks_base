package android.hardware;

@android.annotation.Hide
public interface ISystemSensorManagerExt {
    int FLAG_SENSOR_EVENT_IN_MIRAGE = 64;
    int FLAG_SENSOR_EVENT_NEED_LOG_ON = 32;
    int REASON_IGNORE_SENSOR_DATA_IN_COMPACT_WINDOW = 6;
    int REASON_IGNORE_SENSOR_DATA_IN_MIRAGE = 5;
    int REASON_IGNORE_SENSOR_DATA_IN_ZOOM_WINDOW = 4;
    int REASON_INVALID_DEVICE_ORIENTATION_EVENT = 3;
    int REASON_SENSOR_EVENT_DISPATCH_DONE = 0;
    int REASON_SENSOR_EVENT_NOT_FOUND = 2;
    int REASON_SENSOR_NOT_FOUND = 1;
    public interface IStaticExt {
        default void cancelTriggerSensorImplHook(android.hardware.TriggerEventListener arg0, android.hardware.Sensor arg1, boolean arg2) {
        }
        default void enableSensorStatsLog(int arg0, int arg1, int arg2, java.lang.String arg3, java.lang.String arg4) {
        }
        default void injectForSmartOrientation(android.hardware.SensorEventListener arg0, android.hardware.Sensor arg1, android.hardware.SensorEvent arg2) {
        }
        default void logDispatchSensorEvent(int arg0, java.lang.String arg1, android.hardware.Sensor arg2, java.lang.Object arg3, int arg4, int arg5) {
        }
        default boolean registerListenerImplHook(android.content.Context arg0, android.hardware.SensorEventListener arg1, android.hardware.Sensor arg2, int arg3) {
            return false;
        }
        default void requestTriggerSensorImplHook(android.content.Context arg0, android.hardware.TriggerEventListener arg1, android.hardware.Sensor arg2) {
        }
        default void sensorDispatchEventStasLog(android.hardware.SensorEvent arg0, float[] arg1) {
        }
        default boolean shouldIgnoreSensorEvent(android.content.Context arg0, android.hardware.SensorEventListener arg1, android.hardware.Sensor arg2, android.hardware.SensorEvent arg3, int arg4) {
            return false;
        }
        default boolean unregisterListenerImplHook(android.hardware.SensorEventListener arg0, android.hardware.Sensor arg1) {
            return false;
        }
    }
}
