package com.oplus.util;

@android.annotation.Hide
public final class OplusUXIconData implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.oplus.util.OplusUXIconData> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.util.OplusUXIconData>() {
                @Override
                public com.oplus.util.OplusUXIconData createFromParcel(android.os.Parcel source) {
                    return new com.oplus.util.OplusUXIconData(source);
                }
                @Override
                public com.oplus.util.OplusUXIconData[] newArray(int size) {
                    return new com.oplus.util.OplusUXIconData[size];
                }
            };
    private java.util.List mList;
    public OplusUXIconData() {
    }
    public OplusUXIconData(android.os.Parcel arg0) {
    }
    public int describeContents() {
        return 0;
    }
    public java.util.List getPresetAppList() {
        return null;
    }
    public void readFromParcel(android.os.Parcel arg0) {
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
