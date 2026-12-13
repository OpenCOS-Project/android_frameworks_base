package android.window;

import android.os.Parcel;

/** @hide */
public interface IStartingWindowInfoExt {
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
