package android.content.res;

import oplus.content.res.OplusExtraConfiguration;

/** @hide */
public class OplusBaseConfiguration {
    public OplusExtraConfiguration mOplusExtraConfiguration =
            new OplusExtraConfiguration();

    public OplusBaseConfiguration() {
    }

    public OplusExtraConfiguration getOplusExtraConfiguration() {
        return mOplusExtraConfiguration;
    }
}
