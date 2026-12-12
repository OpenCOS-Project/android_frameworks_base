package com.oplus.os;

/** @hide */
public class WaveformEffect {
    private final int mEffectType;
    private final int mEffectStrength;
    private final boolean mStrengthSettingEnabled;
    private final boolean mAsynchronous;
    private final int mUsageHint;

    private WaveformEffect(Builder builder) {
        mEffectType = builder.mEffectType;
        mEffectStrength = builder.mEffectStrength;
        mStrengthSettingEnabled = builder.mStrengthSettingEnabled;
        mAsynchronous = builder.mAsynchronous;
        mUsageHint = builder.mUsageHint;
    }

    public int getEffectType() {
        return mEffectType;
    }

    public int getEffectStrength() {
        return mEffectStrength;
    }

    public boolean isStrengthSettingEnabled() {
        return mStrengthSettingEnabled;
    }

    public boolean isAsynchronous() {
        return mAsynchronous;
    }

    public int getUsageHint() {
        return mUsageHint;
    }

    public static class Builder {
        private int mEffectType;
        private int mEffectStrength;
        private boolean mStrengthSettingEnabled;
        private boolean mAsynchronous;
        private int mUsageHint;

        public Builder() {
        }

        public Builder setStrengthSettingEnabled(boolean enabled) {
            mStrengthSettingEnabled = enabled;
            return this;
        }

        public Builder setEffectStrength(int strength) {
            mEffectStrength = strength;
            return this;
        }

        public Builder setEffectType(int type) {
            mEffectType = type;
            return this;
        }

        public Builder setAsynchronous(boolean asynchronous) {
            mAsynchronous = asynchronous;
            return this;
        }

        public Builder setUsageHint(int hint) {
            mUsageHint = hint;
            return this;
        }

        public WaveformEffect build() {
            return new WaveformEffect(this);
        }
    }
}
