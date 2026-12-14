package vendor.oplus.hardware.performance;

@android.annotation.Hide
public class OsvelteVersionRet implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<vendor.oplus.hardware.performance.OsvelteVersionRet> CREATOR =
            new android.os.Parcelable.Creator<vendor.oplus.hardware.performance.OsvelteVersionRet>() {
                @Override
                public vendor.oplus.hardware.performance.OsvelteVersionRet createFromParcel(android.os.Parcel source) {
                    return new vendor.oplus.hardware.performance.OsvelteVersionRet();
                }
                @Override
                public vendor.oplus.hardware.performance.OsvelteVersionRet[] newArray(int size) {
                    return new vendor.oplus.hardware.performance.OsvelteVersionRet[size];
                }
            };
    public int major;
    public int minor;
    public int status;
    public OsvelteVersionRet() {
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
