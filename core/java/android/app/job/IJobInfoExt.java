package android.app.job;

@android.annotation.Hide
public class IJobInfoExt {
    @android.annotation.Hide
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
