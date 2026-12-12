package android.common;

/** @hide */
@android.annotation.Hide
public interface IOplusCommonFeature {
    default IOplusCommonFeature getDefault() {
        return this;
    }

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.End;
    }
}
