package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class ProcReqItemHal implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcReqItemHal> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.ProcReqItemHal>() {
                @Override
                public vendor.oplus.hardware.performance.ProcReqItemHal createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.ProcReqItemHal();
                }
                @Override
                public vendor.oplus.hardware.performance.ProcReqItemHal[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.ProcReqItemHal[size];
                }
            };
    public java.lang.String key;
    public java.lang.String label;
    public int uploadType;
    public ProcReqItemHal() {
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
