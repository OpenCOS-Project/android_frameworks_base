package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

import java.util.HashSet;
import java.util.List;

@android.annotation.Hide
public class OplusAppSwitchConfig implements Parcelable {
    public static final Creator<OplusAppSwitchConfig> CREATOR = new Creator<OplusAppSwitchConfig>() {
        @Override
        public OplusAppSwitchConfig createFromParcel(Parcel in) {
            return new OplusAppSwitchConfig(in);
        }

        @Override
        public OplusAppSwitchConfig[] newArray(int size) {
            return new OplusAppSwitchConfig[size];
        }
    };

    public static final int TYPE_ACTIVITY = 1;
    public static final int TYPE_PACKAGE = 2;
    public final HashSet<String> mActivitySet = new HashSet<>();
    public final HashSet<String> mPackageSet = new HashSet<>();
    public int observerFingerPrint;
    private final SparseArray<List<String>> mConfigs = new SparseArray<>();

    public OplusAppSwitchConfig() {
    }

    public OplusAppSwitchConfig(Parcel in) {
        SparseArray<List<String>> configs = in.readSparseArray(null);
        if (configs != null) {
            for (int i = 0; i < configs.size(); i++) {
                addAppConfig(configs.keyAt(i), configs.valueAt(i));
            }
        }
        observerFingerPrint = in.readInt();
    }

    public void addAppConfig(int type, List<String> values) {
        mConfigs.put(type, values);
        updateSearchSet(type, values);
    }

    public void removeAppConfig(int type) {
        mConfigs.remove(type);
        updateSearchSet(type, null);
    }

    public List<String> getConfigs(int type) {
        return mConfigs.get(type);
    }

    private void updateSearchSet(int type, List<String> values) {
        if (type != TYPE_ACTIVITY && type != TYPE_PACKAGE) {
            return;
        }
        HashSet<String> set = type == TYPE_ACTIVITY ? mActivitySet : mPackageSet;
        set.clear();
        if (values != null) {
            set.addAll(values);
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeSparseArray(mConfigs);
        dest.writeInt(observerFingerPrint);
    }
}
