package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class ThreadInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ThreadInfo> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ThreadInfo>() {
                @Override
                public vendor.oplus.hardware.performance.ThreadInfo createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.ThreadInfo();
                }
                @Override
                public vendor.oplus.hardware.performance.ThreadInfo[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.ThreadInfo[size];
                }
            };
    public int SourcePid;
    public int WakeCnt;
    public int nice;
    public int pid;
    public int tid;
    public int totalWakeCnt;
    public int utils;
    public ThreadInfo() {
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
