package android.app.job;

@android.annotation.Hide
public interface IJobParametersExt {
    java.lang.String TAG = "JobParametersExt";
    default int getIntValue(java.lang.String arg0, int arg1) {
        return 0;
    }
    default java.lang.String getStringValue(java.lang.String arg0, java.lang.String arg1) {
        return null;
    }
    default void initJobParameters(java.lang.Object arg0) {
    }
    default void setIntValue(java.lang.String arg0, int arg1) {
    }
    default void setStringValue(java.lang.String arg0, java.lang.String arg1) {
    }
    default void writeToParcelJobParameters(java.lang.Object arg0) {
    }
}
