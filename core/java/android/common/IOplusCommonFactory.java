package android.common;

/** @hide */
@android.annotation.Hide
public interface IOplusCommonFactory {
    default IOplusCommonFeature getFeature(IOplusCommonFeature feature, Object... params) {
        if (feature == null) {
            return null;
        }
        IOplusCommonFeature result = feature.getDefault();
        return result != null ? result : feature;
    }

    boolean isValid(int index);

    default void verityParams(IOplusCommonFeature feature) {
    }

    default void verityParamsType(String name, Object[] params, int count, Class<?>... types) {
    }
}
