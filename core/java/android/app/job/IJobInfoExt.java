package android.app.job;

/** @hide */
public class IJobInfoExt {
    public static class JobBuilderExt {
    public boolean mHasCpuConstraint;

    public boolean mHasProtectSceneConstraint;

    public boolean mHasTemperatureConstraint;

    public boolean mIsOplusJob;

    public java.lang.String mOplusExtraStr;

    public int mProtectForeType;

    public int mProtectScene;

    public boolean mRequiresBattIdle;

    public boolean mRequiresProtectFore;

    public android.app.job.IJobInfoExt.JobBuilderExt setRequiresBattIdle(boolean arg0, int arg1) {
        return this;
    }
    }
}
