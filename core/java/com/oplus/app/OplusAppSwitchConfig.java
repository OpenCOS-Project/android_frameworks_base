package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppSwitchConfig implements Parcelable {
    public static final Creator<OplusAppSwitchConfig> CREATOR = new Creator<OplusAppSwitchConfig>() {
        @Override
        public OplusAppSwitchConfig createFromParcel(Parcel in) {
            return new OplusAppSwitchConfig(in);
        }

        @Override
        public OplusAppSwitchConfig[] newArray(int size) {
            return new OplusAppSwitchConfig[size];
        }
    };

    public OplusAppSwitchConfig() {
    }

    private OplusAppSwitchConfig(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
