package com.oplus.miragewindow;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusMirageDisplayCastInfo implements Parcelable {
    public static final Creator<OplusMirageDisplayCastInfo> CREATOR = new Creator<OplusMirageDisplayCastInfo>() {
        @Override
        public OplusMirageDisplayCastInfo createFromParcel(Parcel in) {
            return new OplusMirageDisplayCastInfo(in);
        }

        @Override
        public OplusMirageDisplayCastInfo[] newArray(int size) {
            return new OplusMirageDisplayCastInfo[size];
        }
    };

    public OplusMirageDisplayCastInfo() {
    }

    protected OplusMirageDisplayCastInfo(Parcel in) {
        castFlag = in.readInt();
        castMode = in.readInt();
        displayId = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        flag = in.readInt();
        height = in.readInt();
        stackIds = (int[]) in.readValue(getClass().getClassLoader());
        taskIds = (int[]) in.readValue(getClass().getClassLoader());
        width = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(castFlag);
        dest.writeInt(castMode);
        dest.writeInt(displayId);
        dest.writeValue(extension);
        dest.writeInt(flag);
        dest.writeInt(height);
        dest.writeValue(stackIds);
        dest.writeValue(taskIds);
        dest.writeInt(width);
    }

    public static final int OPLUS_MIRAGE_APP_KEEP_MODE = 7;

    public static final int OPLUS_MIRAGE_APP_SHARE_MODE = 3;

    public static final int OPLUS_MIRAGE_BACKGROUND_STREAM_MODE = 4;

    public static final int OPLUS_MIRAGE_BASE_DISPLAY_ID = 2020;

    public static final int OPLUS_MIRAGE_CAR_MODE = 5;

    public static final int OPLUS_MIRAGE_DEFAULT_MODE = 0;

    public static final int OPLUS_MIRAGE_PAD_MODE = 8;

    public static final int OPLUS_MIRAGE_PC_GAME_MODE = 6;

    public static final int OPLUS_MIRAGE_PC_MODE = 2;

    public static final int OPLUS_MIRAGE_TV_MODE = 1;

    public int castFlag;

    public int castMode;

    public int displayId;

    public android.os.Bundle extension;

    public int flag;

    public int height;

    public int[] stackIds;

    public int[] taskIds;

    public int width;
}
