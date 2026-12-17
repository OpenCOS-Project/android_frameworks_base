package com.oplus.screenshot;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusLongshotDump implements Parcelable {
    public static final Creator<OplusLongshotDump> CREATOR = new Creator<OplusLongshotDump>() {
        @Override
        public OplusLongshotDump createFromParcel(Parcel in) {
            return new OplusLongshotDump(in);
        }

        @Override
        public OplusLongshotDump[] newArray(int size) {
            return new OplusLongshotDump[size];
        }
    };

    public OplusLongshotDump() {
    }

    protected OplusLongshotDump(Parcel in) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    public static final boolean DBG = false;

    public static final java.lang.String JSON_POSTFIX_LIST = "_list";

    public static final java.lang.String JSON_POSTFIX_RECT = "_rect";

    public static final java.lang.String JSON_PREFIX_CHILD = "child_";

    public static final java.lang.String JSON_PREFIX_PARENT = "parent_";

    public static final java.lang.String JSON_PREFIX_SCROLL = "scroll_";

    public static final java.lang.String JSON_PREFIX_WINDOW = "window_";

    public static final java.lang.String TAG = "LongshotDump";

    public int getDumpCount() {
        return mDumpCount;
    }

    public long getTotalSpend() {
        return 0L;
    }

    public void readFromParcel(android.os.Parcel arg0) {
    }

    public void setDumpCount(int arg0) {
        this.mDumpCount = arg0;
    }

    public void setScrollComponent(com.oplus.screenshot.OplusLongshotComponentName arg0) {
    }

    public void setScrollCount(int arg0) {
        this.mScrollCount = arg0;
    }

    public void setScrollRect(android.graphics.Rect arg0) {
        this.mScrollRect = arg0;
    }

    public void setSpendCalc(long arg0) {
        this.mSpendCalc = arg0;
    }

    public void setSpendDump(long arg0) {
        this.mSpendDump = arg0;
    }

    public void setSpendPack(long arg0) {
        this.mSpendPack = arg0;
    }

    private int mDumpCount;

    private int mScrollCount;

    private android.graphics.Rect mScrollRect;

    private long mSpendCalc;

    private long mSpendDump;

    private long mSpendPack;
}
