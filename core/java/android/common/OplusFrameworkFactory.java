package android.common;

import android.common.OplusFeatureList.OplusIndex;

@android.annotation.Hide
public class OplusFrameworkFactory implements IOplusCommonFactory {
    private static final OplusFrameworkFactory INSTANCE = new OplusFrameworkFactory();

    public static OplusFrameworkFactory getInstance() {
        return INSTANCE;
    }

    @Override
    public boolean isValid(int index) {
        return index > OplusIndex.StartOplusFrameworkFactory.ordinal()
                && index < OplusIndex.EndOplusFrameworkFactory.ordinal();
    }

    @Override
    public IOplusCommonFeature getFeature(IOplusCommonFeature feature, Object... params) {
        return IOplusCommonFactory.super.getFeature(feature, params);
    }
}
