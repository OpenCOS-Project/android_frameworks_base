package android.window;

import android.os.Parcel;

/** @hide */
public interface ITransitionInfoExt {
    int TRANSIT_OPLUS_FIRST_CUSTOM = 100;

    default Object getExtendedInfo() {
        return null;
    }

    default void setExtendedInfo(Object info) {
    }

    default void readFromParcel(Parcel in) {
    }

    default void writeToParcel(Parcel dest, int flags) {
    }
}
