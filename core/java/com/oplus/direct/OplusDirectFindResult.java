package com.oplus.direct;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusDirectFindResult implements Parcelable {
    public static final Creator<OplusDirectFindResult> CREATOR =
            new Creator<OplusDirectFindResult>() {
        @Override
        public OplusDirectFindResult createFromParcel(Parcel in) {
            return new OplusDirectFindResult(in);
        }

        @Override
        public OplusDirectFindResult[] newArray(int size) {
            return new OplusDirectFindResult[size];
        }
    };

    public static final String ERROR_NO_MAINWIN = "no_mainwin";
    public static final String ERROR_NO_TEXT = "no_text";
    public static final String ERROR_NO_VIEW = "no_view";
    public static final String ERROR_NO_VIEWROOT = "no_viewroot";
    public static final String ERROR_UNKNOWN_CMD = "unknown_cmd";
    public static final String EXTRA_ERROR = "direct_find_error";
    public static final String EXTRA_NO_IDNAMES = "no_idnames";
    public static final String EXTRA_RESULT_TEXT = "result_text";
    private static final String TAG = "OplusDirectFindResult";

    private Bundle mBundle;

    public OplusDirectFindResult() {
        mBundle = new Bundle();
    }

    public OplusDirectFindResult(Parcel in) {
        readFromParcel(in);
    }

    public Bundle getBundle() {
        return mBundle;
    }

    public void readFromParcel(Parcel in) {
        mBundle = in.readBundle(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBundle(mBundle);
    }
}
