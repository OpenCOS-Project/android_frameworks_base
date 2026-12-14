package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class ProcMemStatRet implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcMemStatRet> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcMemStatRet>() {
                @Override
                public vendor.oplus.hardware.performance.ProcMemStatRet createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.ProcMemStatRet();
                }
                @Override
                public vendor.oplus.hardware.performance.ProcMemStatRet[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.ProcMemStatRet[size];
                }
            };
    public vendor.oplus.hardware.performance.ProcMemStat[] arr_ms;
    public int status;
    public ProcMemStatRet() {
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
