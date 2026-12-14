package com.oplus.dynamicframerate;

@android.annotation.Hide
public class OplusDynamicFrameRateConfig implements android.os.Parcelable {
    public static final java.lang.String ATTR_COMMON = "common";
    public static final java.lang.String ATTR_ENABLE = "enable";
    public static final java.lang.String ATTR_IS_OPEN = "isOpen";
    public static final java.lang.String ATTR_ITEM = "item";
    public static final java.lang.String ATTR_SKIP_FRAME = "skip-frame";
    public static final java.lang.String ATTR_SPECIAL = "special";
    public static final java.lang.String ATTR_THERMAL_LIMIT = "thermalLimit";
    public static final java.lang.String ATTR_VERSION = "version";
    public static final java.lang.String ATTR_VIEW_AWARE = "view-aware";
    public static final java.lang.String ATTR_VIEW_SCENE = "view-scene";
    public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig> CREATOR =
            new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig>() {
                @Override
                public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig createFromParcel(android.os.Parcel source) {
                    return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig(source);
                }
                @Override
                public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig[] newArray(int size) {
                    return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig[size];
                }
            };
    public static final java.lang.String[] DISABLE_SCENE_PACKAGE = new java.lang.String[0];
    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem commonItem;
    public java.util.Set mDisableScenePackageSet;
    public boolean mEnable;
    public int mOpen;
    public int mThermalLimit;
    public long mVersion;
    public android.util.ArrayMap packageItems;
    public OplusDynamicFrameRateConfig() {
    }
    protected OplusDynamicFrameRateConfig(android.os.Parcel arg0) {
    }
    public void clear() {
    }
    public int describeContents() {
        return 0;
    }
    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem getPackageItem(java.lang.String arg0) {
        return null;
    }
    public boolean isDisableScenePackage(java.lang.String arg0) {
        return false;
    }
    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
    public static class PackageItem implements android.os.Parcelable {
        public static final java.lang.String ATTR_IS_DISABLE_SCENE = "isDisableScene";
        public static final java.lang.String ATTR_PACKAGE = "package";
        public static final java.lang.String ATTR_STATSD_ENABLE = "statsdEnable";
        public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem> CREATOR =
                new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem>() {
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem createFromParcel(android.os.Parcel source) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem(source);
                    }
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem[] newArray(int size) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem[size];
                    }
                };
        public boolean mStatsdEnable;
        public int mThermalLimit;
        public java.util.List mTypeItems;
        public java.util.List mTypeSkipFrames;
        public java.util.List mTypeViewAwares;
        public android.util.ArrayMap mTypeViewScenes;
        public PackageItem(int arg0) {
        }
        protected PackageItem(android.os.Parcel arg0) {
        }
        private static java.lang.String normalizeActivityName(java.lang.String arg0) {
            return null;
        }
        public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem addTypeItem(com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem arg0) {
            return this;
        }
        public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem addTypeSkipFrame(com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem arg0) {
            return this;
        }
        public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem addTypeViewAware(com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem arg0) {
            return this;
        }
        public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem addTypeViewScene(com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem arg0) {
            return this;
        }
        public int describeContents() {
            return 0;
        }
        public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem getType(int arg0) {
            return null;
        }
        public void writeToParcel(android.os.Parcel arg0, int arg1) {
        }
    }
    public static class TypeItem implements android.os.Parcelable {
        public static final java.lang.String ATTR_ENABLE = "enable";
        public static final java.lang.String ATTR_ENABLE_ACTIVITY_LIST = "enableActivityList";
        public static final java.lang.String ATTR_ENABLE_BREAK_APP_RATE_LIMIT60 = "enableBreakAppRate60";
        public static final java.lang.String ATTR_ENABLE_BREAK_APP_RATE_LIMIT90 = "enableBreakAppRate90";
        public static final java.lang.String ATTR_ENABLE_END_LOW_RATE = "enableEndLowRate";
        public static final java.lang.String ATTR_ENABLE_INVALID_REQUEST = "enableInvalidRequest";
        public static final java.lang.String ATTR_IS_INGAME_ANIM = "isInGameAnim";
        public static final java.lang.String ATTR_IS_LAUNCHER_ANIM = "isLauncherAnim";
        public static final java.lang.String ATTR_IS_WIDESPREAD_ANIM = "isWidespreadAnim";
        public static final java.lang.String ATTR_PACKAGE = "package";
        public static final java.lang.String ATTR_TARGET_FRAMERATE = "targetFramerate";
        public static final java.lang.String ATTR_TYPE = "type";
        public static final java.lang.String ATTR_VELOCITY_FRAMERATE = "velocityFramerate";
        public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem> CREATOR =
                new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem>() {
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem createFromParcel(android.os.Parcel source) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem(source);
                    }
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem[] newArray(int size) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem[size];
                    }
                };
        private static final int DEFAULT_FLAGS = 20;
        static final int FLAG_ENABLE = 1;
        static final int FLAG_ENABLE_BREAK_APP_RATE60 = 4;
        static final int FLAG_ENABLE_BREAK_APP_RATE90 = 8;
        static final int FLAG_ENABLE_END_LOW_RATE = 16;
        static final int FLAG_ENABLE_INVALID_REQUEST = 2;
        static final int FLAG_IS_IN_GAME_ANIM = 32;
        static final int FLAG_IS_LAUNCHER_ANIM = 128;
        static final int FLAG_IS_WIDESPREAD_ANIM = 64;
        static final int FLAG_VELOCITY_FRAMERATE = 256;
        public java.util.Set enableActivities;
        public java.lang.String enableActivitiyList;
        int mFlags;
        public int targetFramerate;
        public int type;
        public TypeItem() {
        }
        protected TypeItem(android.os.Parcel arg0) {
        }
        public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem copy(com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeItem arg0) {
            return this;
        }
        public int describeContents() {
            return 0;
        }
        public boolean isEnable() {
            return false;
        }
        public boolean isEnableBreakAppRate60() {
            return false;
        }
        public boolean isEnableBreakAppRate90() {
            return false;
        }
        public boolean isEnableEndLowRate() {
            return false;
        }
        public boolean isEnableInvalidRequest() {
            return false;
        }
        public boolean isInGameAnim() {
            return false;
        }
        public boolean isLauncherAnim() {
            return false;
        }
        public boolean isVelocityFramerate() {
            return false;
        }
        public boolean isWidespreadAnim() {
            return false;
        }
        public void setEnable(boolean arg0) {
        }
        public void setEnableBreakAppRate60(boolean arg0) {
        }
        public void setEnableBreakAppRate90(boolean arg0) {
        }
        public void setEnableEndLowRate(boolean arg0) {
        }
        public void setEnableInvalidRequest(boolean arg0) {
        }
        public void setInGameAnim(boolean arg0) {
        }
        public void setLauncherAnim(boolean arg0) {
        }
        public void setVelocityFramerate(boolean arg0) {
        }
        public void setWidespreadAnim(boolean arg0) {
        }
        public void writeToParcel(android.os.Parcel arg0, int arg1) {
        }
    }
    public static class TypeSkipFrame implements android.os.Parcelable {
        public static final java.lang.String ATTR_ACTIVITY_SKIP_FRAME = "activity";
        public static final java.lang.String ATTR_ID = "id";
        public static final java.lang.String ATTR_SKIP_DO_FRAME_ENABLE = "skipDoFrameEnable";
        public static final java.lang.String ATTR_TARGET_FRAMERATE_LIST = "targetFrameRate";
        public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeSkipFrame> CREATOR =
                new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeSkipFrame>() {
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeSkipFrame createFromParcel(android.os.Parcel source) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeSkipFrame(source);
                    }
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeSkipFrame[] newArray(int size) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeSkipFrame[size];
                    }
                };
        public java.lang.String activity;
        public int id;
        public boolean skipDoFrameEnable;
        public int[] targetFrameRate;
        public java.lang.String targetFrameRateList;
        public TypeSkipFrame() {
        }
        protected TypeSkipFrame(android.os.Parcel arg0) {
        }
        public int describeContents() {
            return 0;
        }
        public void writeToParcel(android.os.Parcel arg0, int arg1) {
        }
    }
    public static class TypeViewAware implements android.os.Parcelable {
        public static final java.lang.String ATTR_BIG_AREA_RATIO_VIEW_AWARE = "bigAreaRatio";
        public static final java.lang.String ATTR_DO_FRAME_RATIO = "doFrameRatio";
        public static final java.lang.String ATTR_DO_FRAME_SIDE = "doFrameSide";
        public static final java.lang.String ATTR_ID = "id";
        public static final java.lang.String ATTR_MAX_SIDE_AWARE = "maxSideAware";
        public static final java.lang.String ATTR_MIN_SIDE_UNAWARE = "minSideUnaware";
        public static final java.lang.String ATTR_SMALL_AREA_RATIO_VIEW_AWARE = "smallAreaRatio";
        public static final java.lang.String ATTR_VEL_THRESHOLD = "velThreshold";
        public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewAware> CREATOR =
                new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewAware>() {
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewAware createFromParcel(android.os.Parcel source) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewAware(source);
                    }
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewAware[] newArray(int size) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewAware[size];
                    }
                };
        public int bigAreaRatio;
        public int doFrameRatio;
        public int doFrameSide;
        public int id;
        public int maxSideAware;
        public int minSideUnaware;
        public int smallAreaRatio;
        public int velThreshold;
        public TypeViewAware() {
        }
        protected TypeViewAware(android.os.Parcel arg0) {
        }
        public int describeContents() {
            return 0;
        }
        public void writeToParcel(android.os.Parcel arg0, int arg1) {
        }
    }
    public static class TypeViewScene implements android.os.Parcelable {
        public static final java.lang.String ATTR_ACTIVITY_VIEW_SCENE = "activity";
        public static final java.lang.String ATTR_ANIM_SKIP_ID = "animSkipId";
        public static final java.lang.String ATTR_AWARE_CONFIG_ID = "awareConfigId";
        public static final java.lang.String ATTR_TYPE_VIEW_SCENE = "type";
        public static final java.lang.String ATTR_VIEW = "view";
        public static final android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewScene> CREATOR =
                new android.os.Parcelable.Creator<com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewScene>() {
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewScene createFromParcel(android.os.Parcel source) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewScene(source);
                    }
                    @Override
                    public com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewScene[] newArray(int size) {
                        return new com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.TypeViewScene[size];
                    }
                };
        public java.lang.String activity;
        public int animSkipId;
        public int awareConfigId;
        public int itemType;
        public int type;
        public java.lang.String view;
        public TypeViewScene() {
        }
        protected TypeViewScene(android.os.Parcel arg0) {
        }
        public int describeContents() {
            return 0;
        }
        public void writeToParcel(android.os.Parcel arg0, int arg1) {
        }
    }
}
