package android.content.pm;

@android.annotation.Hide
public interface IPackagePartitionsWrapper {
    default android.content.pm.IPackagePartitionsExt getExtImpl() {
        return null;
    }
    default android.content.pm.PackagePartitions.SystemPartition newSystemPartitionInstance(java.io.File arg0, int arg1, java.lang.String arg2, boolean arg3, boolean arg4) {
        return null;
    }
}
