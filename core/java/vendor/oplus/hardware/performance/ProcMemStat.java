package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class ProcMemStat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcMemStat> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcMemStat>() {
                @Override
                public vendor.oplus.hardware.performance.ProcMemStat createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.ProcMemStat();
                }
                @Override
                public vendor.oplus.hardware.performance.ProcMemStat[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.ProcMemStat[size];
                }
            };
    public int anon;
    public int ashmem;
    public java.lang.String comm;
    public int dmabuf;
    public int file;
    public int gpu;
    public boolean is_32bit;
    public int javaheap;
    public int nativeheap;
    public int nr_fds;
    public char oom_score_adj;
    public int pid;
    public int ppid;
    public int pss;
    public int shmem;
    public int swap;
    public int swap_rss;
    public int uid;
    public int vss;
    public ProcMemStat() {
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
