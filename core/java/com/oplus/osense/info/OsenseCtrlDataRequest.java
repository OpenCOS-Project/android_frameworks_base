package com.oplus.osense.info;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OsenseCtrlDataRequest implements Parcelable {
    public static final Creator<OsenseCtrlDataRequest> CREATOR =
            new Creator<OsenseCtrlDataRequest>() {
        @Override
        public OsenseCtrlDataRequest createFromParcel(Parcel in) {
            return new OsenseCtrlDataRequest(in);
        }

        @Override
        public OsenseCtrlDataRequest[] newArray(int size) {
            return new OsenseCtrlDataRequest[size];
        }
    };

    public OsenseCtrlDataRequest() {
    }

    protected OsenseCtrlDataRequest(Parcel in) {
        cpuClusterNum = in.readInt();
        cpuCoreCtrlData = (int[][]) in.readValue(getClass().getClassLoader());
        cpuCtrlType = (int[]) in.readValue(getClass().getClassLoader());
        cpuFreqCtrlData = (int[][]) in.readValue(getClass().getClassLoader());
        cpuMigData = (int[][]) in.readValue(getClass().getClassLoader());
        gpuClusterNum = in.readInt();
        gpuCoreCtrlData = (int[][]) in.readValue(getClass().getClassLoader());
        gpuCtrlType = (int[]) in.readValue(getClass().getClassLoader());
        gpuFreqCtrlData = (int[][]) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(cpuClusterNum);
        dest.writeValue(cpuCoreCtrlData);
        dest.writeValue(cpuCtrlType);
        dest.writeValue(cpuFreqCtrlData);
        dest.writeValue(cpuMigData);
        dest.writeInt(gpuClusterNum);
        dest.writeValue(gpuCoreCtrlData);
        dest.writeValue(gpuCtrlType);
        dest.writeValue(gpuFreqCtrlData);
    }

    public int cpuClusterNum;

    public int[][] cpuCoreCtrlData;

    public int[] cpuCtrlType;

    public int[][] cpuFreqCtrlData;

    public int[][] cpuMigData;

    public int gpuClusterNum;

    public int[][] gpuCoreCtrlData;

    public int[] gpuCtrlType;

    public int[][] gpuFreqCtrlData;

    public void readFromParcel(android.os.Parcel arg0) {
    }
}
