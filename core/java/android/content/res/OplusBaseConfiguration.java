package android.content.res;

import oplus.content.res.OplusExtraConfiguration;

/** @hide */
public class OplusBaseConfiguration {
    private final OplusExtraConfiguration mExtraConfiguration =
            new OplusExtraConfiguration();

    public OplusBaseConfiguration() {
    }

    public OplusExtraConfiguration getOplusExtraConfiguration() {
        return mExtraConfiguration;
    }
}
