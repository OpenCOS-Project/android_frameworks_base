package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class ProcReqHal implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcReqHal> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcReqHal>() {
                @Override
                public vendor.oplus.hardware.performance.ProcReqHal createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.ProcReqHal();
                }
                @Override
                public vendor.oplus.hardware.performance.ProcReqHal[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.ProcReqHal[size];
                }
            };
    public vendor.oplus.hardware.performance.ProcReqItemHal[] items;
    public java.lang.String proc;
    public ProcReqHal() {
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
