package android.window;

import android.os.Parcel;

@android.annotation.Hide
public interface ITransitionInfoExt {
    int TRANSIT_OPLUS_FIRST_CUSTOM = 100;

    default Object getExtendedInfo() {
        return new OplusTransitionExtendedInfo();
    }

    default void setExtendedInfo(Object info) {
    }

    default void readFromParcel(Parcel in) {
    }

    default void writeToParcel(Parcel dest, int flags) {
    }
}
