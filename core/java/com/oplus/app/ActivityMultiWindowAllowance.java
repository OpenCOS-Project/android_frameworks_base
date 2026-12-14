package com.oplus.app;

@android.annotation.Hide
public class ActivityMultiWindowAllowance implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.oplus.app.ActivityMultiWindowAllowance> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.app.ActivityMultiWindowAllowance>() {
                @Override
                public com.oplus.app.ActivityMultiWindowAllowance createFromParcel(android.os.Parcel source) {
                    return new com.oplus.app.ActivityMultiWindowAllowance(source);
                }
                @Override
                public com.oplus.app.ActivityMultiWindowAllowance[] newArray(int size) {
                    return new com.oplus.app.ActivityMultiWindowAllowance[size];
                }
            };
    public boolean allowSelfSplitToSplitScreen;
    public boolean allowSwitchToFullScreen;
    public boolean allowSwitchToSplitScreen;
    public ActivityMultiWindowAllowance() {
    }
    private ActivityMultiWindowAllowance(android.os.Parcel arg0) {
    }
    private void readFromParcel(android.os.Parcel arg0) {
    }
    public int describeContents() {
        return 0;
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
