package com.oplus.compactwindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusCompactWindowInfo implements Parcelable {
    public static final Creator<OplusCompactWindowInfo> CREATOR = new Creator<OplusCompactWindowInfo>() {
        @Override
        public OplusCompactWindowInfo createFromParcel(Parcel in) {
            return new OplusCompactWindowInfo(in);
        }

        @Override
        public OplusCompactWindowInfo[] newArray(int size) {
            return new OplusCompactWindowInfo[size];
        }
    };

    public OplusCompactWindowInfo() {
    }

    protected OplusCompactWindowInfo(Parcel in) {
        compactPkg = (java.lang.String) in.readValue(getClass().getClassLoader());
        compactWindowPosition = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        popUpWizard = in.readBoolean();
        showButton = in.readBoolean();
        windowType = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(compactPkg);
        dest.writeInt(compactWindowPosition);
        dest.writeValue(extension);
        dest.writeBoolean(popUpWizard);
        dest.writeBoolean(showButton);
        dest.writeInt(windowType);
    }

    public java.lang.String compactPkg;

    public int compactWindowPosition;

    public android.os.Bundle extension;

    public boolean popUpWizard;

    public boolean showButton;

    public int windowType;

    public OplusCompactWindowInfo(com.oplus.compactwindow.OplusCompactWindowInfo arg0) {
        this.compactPkg = arg0.compactPkg;
        this.compactWindowPosition = arg0.compactWindowPosition;
        this.extension = arg0.extension;
        this.popUpWizard = arg0.popUpWizard;
        this.showButton = arg0.showButton;
        this.windowType = arg0.windowType;
    }
}
