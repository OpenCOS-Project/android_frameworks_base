package com.oplus.media;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMediaEvent implements Parcelable {
    public static final Creator<OplusMediaEvent> CREATOR = new Creator<OplusMediaEvent>() {
        @Override
        public OplusMediaEvent createFromParcel(Parcel in) {
            return new OplusMediaEvent(in);
        }

        @Override
        public OplusMediaEvent[] newArray(int size) {
            return new OplusMediaEvent[size];
        }
    };

    public OplusMediaEvent() {
    }

    protected OplusMediaEvent(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public static final int TYPE_FAVORITE_STATE_CHANGED = 5;

    public static final int TYPE_MEDIA_METADATA_CHANGED = 3;

    public static final int TYPE_MEDIA_PLAYER_INFO_CHANGED = 6;

    public static final int TYPE_PLAYBACK_COMMAND = 1;

    public static final int TYPE_PLAYBACK_INFO_REQUEST = 2;

    public static final int TYPE_PLAYBACK_STATE_CHANGED = 4;

    public com.oplus.media.OplusMediaEventData getData() {
        return mData;
    }

    public java.lang.String getDeviceId() {
        return mDeviceId;
    }

    public int getEventType() {
        return mEventType;
    }

    public java.lang.Object getExtra(java.lang.String arg0) {
        return null;
    }

    public java.lang.String getPlayerId() {
        return mPlayerId;
    }

    private com.oplus.media.OplusMediaEventData mData;

    private java.lang.String mDeviceId;

    private int mEventType;

    private java.lang.String mPlayerId;
}
