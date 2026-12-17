package com.oplus.direct;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusDirectFindCmd implements Parcelable {
    public static final Creator<OplusDirectFindCmd> CREATOR = new Creator<OplusDirectFindCmd>() {
        @Override
        public OplusDirectFindCmd createFromParcel(Parcel in) {
            return new OplusDirectFindCmd(in);
        }

        @Override
        public OplusDirectFindCmd[] newArray(int size) {
            return new OplusDirectFindCmd[size];
        }
    };

    public OplusDirectFindCmd() {
    }

    protected OplusDirectFindCmd(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public static final java.lang.String EXTRA_CMD = "direct_find_cmd";

    public static final java.lang.String EXTRA_ID_NAMES = "id_names";

    public OplusDirectFindCmd(com.oplus.direct.IOplusDirectFindCallback arg0) {
        this.mCallback = arg0;
    }

    public OplusDirectFindCmd(com.oplus.direct.IOplusDirectFindCallback arg0, java.lang.String arg1) {
        this.mCallback = arg0;
        this.mOplusDirectFindParam = arg1;
    }

    public android.os.Bundle getBundle() {
        return mBundle;
    }

    public com.oplus.direct.IOplusDirectFindCallback getCallback() {
        return mCallback;
    }

    public static com.oplus.direct.OplusDirectFindCmds getCmdTypeFromJSON(java.lang.String arg0) {
        return null;
    }

    public com.oplus.direct.OplusDirectFindCmds getCommand() {
        return null;
    }

    public java.lang.String getOplusDirectFindParam() {
        return mOplusDirectFindParam;
    }

    public java.lang.String getPackageName() {
        return "";
    }

    public static java.lang.String getRuleParamFromJSON(java.lang.String arg0) {
        return "";
    }

    public void putCommand(java.lang.String arg0) {
    }

    public void readFromParcel(android.os.Parcel arg0) {
    }

    public void setCallback(com.oplus.direct.IOplusDirectFindCallback arg0) {
        this.mCallback = arg0;
    }

    public void setOplusDirectFindParam(java.lang.String arg0) {
        this.mOplusDirectFindParam = arg0;
    }

    private final android.os.Bundle mBundle = null;

    private com.oplus.direct.IOplusDirectFindCallback mCallback;

    private java.lang.String mOplusDirectFindParam;
}
