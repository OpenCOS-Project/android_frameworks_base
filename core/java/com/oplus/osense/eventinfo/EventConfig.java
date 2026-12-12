package com.oplus.osense.eventinfo;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class EventConfig implements Parcelable {
    public static final Creator<EventConfig> CREATOR =
            new Creator<EventConfig>() {
        @Override
        public EventConfig createFromParcel(Parcel in) {
            return new EventConfig(in);
        }

        @Override
        public EventConfig[] newArray(int size) {
            return new EventConfig[size];
        }
    };

    public EventConfig() {
    }

    private EventConfig(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}
