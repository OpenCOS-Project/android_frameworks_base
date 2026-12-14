package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class TaskWakeInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.TaskWakeInfo> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.TaskWakeInfo>() {
                @Override
                public vendor.oplus.hardware.performance.TaskWakeInfo createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.TaskWakeInfo();
                }
                @Override
                public vendor.oplus.hardware.performance.TaskWakeInfo[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.TaskWakeInfo[size];
                }
            };
    public vendor.oplus.hardware.performance.ThreadInfo[] list;
    public int ret;
    public TaskWakeInfo() {
    }
    private int describeContents(java.lang.Object arg0) {
        return 0;
    }
    public int describeContents() {
        return 0;
    }
    public int getStability() {
        return 0;
    }
    public void readFromParcel(android.os.Parcel arg0) {
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
