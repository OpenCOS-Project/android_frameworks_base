package android.app.job;

@android.annotation.Hide
public interface IJobInfoWrapper {
    default android.app.job.IJobInfoExt getExtImpl() {
        return null;
    }
    public interface IBuilderWrapper {
        default android.app.job.IJobInfoExt.JobBuilderExt getExtImpl() {
            return null;
        }
        default android.app.job.IJobInfoExt.JobBuilderExt makeBuilderExt() {
            return null;
        }
    }
}
