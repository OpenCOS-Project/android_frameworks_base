package android.common;

import android.common.OplusFeatureList.OplusIndex;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Objects;

/** @hide */
@android.annotation.Hide
public class OplusFeatureCache {
    private static final EnumMap<OplusIndex, IOplusCommonFeature> sFeatures =
            new EnumMap<>(OplusIndex.class);
    private static final ArrayList<IOplusCommonFactory> sFactories = new ArrayList<>();

    public static void addFactory(IOplusCommonFactory factory) {
        synchronized (sFeatures) {
            sFactories.add(Objects.requireNonNull(factory));
        }
    }

    public static IOplusCommonFeature get(IOplusCommonFeature feature) {
        synchronized (sFeatures) {
            return sFeatures.get(feature.index());
        }
    }

    public static IOplusCommonFeature getOrCreate(IOplusCommonFeature feature, Object... params) {
        OplusIndex index = feature.index();
        synchronized (sFeatures) {
            IOplusCommonFeature result = sFeatures.get(index);
            if (result != null) {
                return result;
            }
            for (IOplusCommonFactory factory : sFactories) {
                if (factory.isValid(index.ordinal())) {
                    result = IOplusCommonFactory.getFeature(feature, params);
                    if (result != null) {
                        break;
                    }
                }
            }
            if (result == null) {
                result = feature.getDefault();
            }
            if (result == null) {
                result = feature;
            }
            sFeatures.put(index, result);
            return result;
        }
    }

    public static void set(IOplusCommonFeature feature) {
        synchronized (sFeatures) {
            sFeatures.put(feature.index(), feature);
        }
    }
}
