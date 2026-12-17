package com.oplus.keyguard.config;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/** @hide */
public final class ClockColor implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    private final int colorMode;
    private final int color;
    private final float[] colorHSL;
    private final Integer colorSeed;

    public ClockColor() {
        this(0, 0, new float[0], null);
    }

    public ClockColor(int colorMode, int color, float[] colorHSL) {
        this(colorMode, color, colorHSL, null);
    }

    public ClockColor(int colorMode, int color, float[] colorHSL, Integer colorSeed) {
        this.colorMode = colorMode;
        this.color = color;
        this.colorHSL = colorHSL;
        this.colorSeed = colorSeed;
    }

    public ClockColor(int colorMode, int color, float[] colorHSL, int mask,
            kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(colorMode, color, colorHSL, null);
    }

    public ClockColor(int colorMode, int color, float[] colorHSL, Integer colorSeed, int mask,
            kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(colorMode, color, colorHSL, colorSeed);
    }

    protected ClockColor(Parcel in) {
        colorMode = in.readInt();
        color = in.readInt();
        colorHSL = in.createFloatArray();
        colorSeed = (Integer) in.readValue(null);
    }

    public int component1() {
        return colorMode;
    }

    public int component2() {
        return color;
    }

    public float[] component3() {
        return colorHSL;
    }

    public ClockColor copy(int colorMode, int color, float[] colorHSL) {
        return new ClockColor(colorMode, color, colorHSL, colorSeed);
    }

    public static ClockColor copy$default(ClockColor source, int colorMode, int color,
            float[] colorHSL, int mask, Object marker) {
        return new ClockColor(
                (mask & 1) != 0 ? source.colorMode : colorMode,
                (mask & 2) != 0 ? source.color : color,
                (mask & 4) != 0 ? source.colorHSL : colorHSL,
                source.colorSeed);
    }

    public int getColorMode() {
        return colorMode;
    }

    public int getColor() {
        return color;
    }

    public float[] getColorHSL() {
        return colorHSL;
    }

    public Integer getColorSeed() {
        return colorSeed;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(colorMode);
        dest.writeInt(color);
        dest.writeFloatArray(colorHSL);
        dest.writeValue(colorSeed);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockColor)) {
            return false;
        }
        ClockColor that = (ClockColor) other;
        return colorMode == that.colorMode && color == that.color
                && Arrays.equals(colorHSL, that.colorHSL)
                && Objects.equals(colorSeed, that.colorSeed);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(colorMode, color, colorSeed);
        result = 31 * result + Arrays.hashCode(colorHSL);
        return result;
    }

    @Override
    public String toString() {
        return "ClockColor(colorMode=" + colorMode + ", color=" + color
                + ", colorHSL=" + Arrays.toString(colorHSL) + ", colorSeed=" + colorSeed + ")";
    }

    public static final class CREATOR implements Parcelable.Creator<ClockColor> {
        @Override
        public ClockColor createFromParcel(Parcel in) {
            return new ClockColor(in);
        }

        @Override
        public ClockColor[] newArray(int size) {
            return new ClockColor[size];
        }
    }
}
