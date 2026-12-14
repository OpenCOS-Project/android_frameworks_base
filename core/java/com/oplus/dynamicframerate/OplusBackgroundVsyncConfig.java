package com.oplus.dynamicframerate;

@android.annotation.Hide
public class OplusBackgroundVsyncConfig implements android.os.Parcelable {
    public static final java.lang.String ATTR_COMMON = "common";
    public static final java.lang.String ATTR_COMMON_ENABLE = "common-enable";
    public static final java.lang.String ATTR_ENABLE = "enable";
    public static final java.lang.String ATTR_ITEM = "item";
    public static final java.lang.String ATTR_SPECIAL = "special";
    public static final java.lang.String ATTR_VERSION = "version";
    public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusBackgroundVsyncConfig> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusBackgroundVsyncConfig>() {
                @Override
                public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig createFromParcel(android.os.Parcel source) {
                    return new com.oplus.dynamicframerate.OplusBackgroundVsyncConfig(source);
                }
                @Override
                public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig[] newArray(int size) {
                    return new com.oplus.dynamicframerate.OplusBackgroundVsyncConfig[size];
                }
            };
    public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.PackageItem commonItem;
    public boolean mCommonEnable;
    public boolean mEnable;
    public long mVersion;
    public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.PackageItem packageItems;
    public OplusBackgroundVsyncConfig() {
    }
    protected OplusBackgroundVsyncConfig(android.os.Parcel arg0) {
    }
    public void clear() {
    }
    public int describeContents() {
        return 0;
    }
    public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.PackageItem getPackageItem() {
        return null;
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
    public static class PackageItem {
        public static final java.lang.String COMMON_PROC_NAME = "";
        public java.util.Map mProcItems;
        public PackageItem() {
        }
        public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.PackageItem addProcItem(com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.PackageItem arg0) {
            return this;
        }
    }
    public static class ProcItem implements android.os.Parcelable {
        public static final java.lang.String ATTR_PROC_NAME = "procName";
        public static final java.lang.String ATTR_STATSD_ENABLE = "statsdEnable";
        public static final java.lang.String ATTR_TARGET_FRAMERATE = "targetFramerate";
        public static final java.lang.String ATTR_UPDATE_FRAMERATE_THRESHOLD = "updateFramerateThreshold";
        public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem> CREATOR =
                new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem>() {
                    @Override
                    public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem createFromParcel(android.os.Parcel source) {
                        return new com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem(source);
                    }
                    @Override
                    public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem[] newArray(int size) {
                        return new com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem[size];
                    }
                };
        public boolean mStatsdEnable;
        public java.lang.String procName;
        public int[] targetFramerate;
        public java.lang.String targetFramerateList;
        public int updateFramerateThreshold;
        public ProcItem() {
        }
        protected ProcItem(android.os.Parcel arg0) {
        }
        public com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem copy(com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem arg0) {
            return this;
        }
        public int describeContents() {
            return 0;
        }
        public void writeToParcel(android.os.Parcel arg0, int arg1) {
        }
    }
}
