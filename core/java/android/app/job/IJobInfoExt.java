package android.app.job;

/** @hide */
public class IJobInfoExt {
    /** @hide */
    public static class JobBuilderExt {
        public boolean mHasCpuConstraint;
        public boolean mHasProtectSceneConstraint;
        public boolean mHasTemperatureConstraint;
        public boolean mIsOplusJob;
        public String mOplusExtraStr;
        public int mProtectForeType;
        public int mProtectScene;
        public boolean mRequiresBattIdle;
        public boolean mRequiresProtectFore;
        public boolean mIsFastIdle;
        public int mPriority;
        public boolean mRequireChargingRestriction;
        public int mWorkType;

        public JobBuilderExt setOplusJob(boolean value) { mIsOplusJob = value; return this; }
        public JobBuilderExt setHasTemperatureConstraint(boolean value) {
            mHasTemperatureConstraint = value;
            return this;
        }
        public JobBuilderExt setHasCpuConstraint(boolean value) {
            mHasCpuConstraint = value;
            return this;
        }
        public JobBuilderExt setHasProtectSceneConstraint(boolean value) {
            mHasProtectSceneConstraint = value;
            return this;
        }
        public JobBuilderExt setOplusExtraStr(String value) { mOplusExtraStr = value; return this; }
        public JobBuilderExt setProtectForeType(int value) { mProtectForeType = value; return this; }
        public JobBuilderExt setProtectScene(int value) { mProtectScene = value; return this; }
        public JobBuilderExt setRequiresProtectFore(boolean value) {
            mRequiresProtectFore = value;
            return this;
        }
        public JobBuilderExt setIsFastIdle(boolean value) { mIsFastIdle = value; return this; }
        public JobBuilderExt setRequiresBattIdle(boolean arg0, int arg1) {
            return this;
        }

        public JobBuilderExt setPriority(int value) {
            mPriority = value;
            return this;
        }

        public JobBuilderExt setRequireChargingRestriction(boolean value) {
            mRequireChargingRestriction = value;
            return this;
        }

        public JobBuilderExt setWorkType(int value) {
            mWorkType = value;
            return this;
        }
    }
}
