package android.app.job;

/** @hide */
public interface IJobInfoWrapper {
    default android.app.job.IJobInfoExt getExtImpl() {
        return null;
    }
    /** @hide */
    public interface IBuilderWrapper {
        default android.app.job.IJobInfoExt.JobBuilderExt getExtImpl() {
            return null;
        }
        default android.app.job.IJobInfoExt.JobBuilderExt makeBuilderExt() {
            return null;
        }
    }
}
