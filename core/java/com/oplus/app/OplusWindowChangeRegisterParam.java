package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusWindowChangeRegisterParam implements Parcelable {
    public static final Creator<OplusWindowChangeRegisterParam> CREATOR = new Creator<OplusWindowChangeRegisterParam>() {
        @Override
        public OplusWindowChangeRegisterParam createFromParcel(Parcel in) {
            return new OplusWindowChangeRegisterParam(in);
        }

        @Override
        public OplusWindowChangeRegisterParam[] newArray(int size) {
            return new OplusWindowChangeRegisterParam[size];
        }
    };

    public OplusWindowChangeRegisterParam() {
    }

    private OplusWindowChangeRegisterParam(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
