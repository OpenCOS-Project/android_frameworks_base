package oplus.content.res;

import android.os.Parcel;

/** @hide */
public class OplusExtraConfiguration implements Comparable {
    public static final int ACESSIBLE_OPLUS_MODE_CHANGED = 0x4000000;
    public static final int CONFIG_FLIPFONT = 0x2000000;
    public static final int FLAG_APP_SELF_ROTATION_ANIM = 0x20;
    public static final int FLAG_CONTAINS_CAR_MODE_DOCK_BAR = 0x10;
    public static final int FLAG_DEVICE_FOLDING = 0x8;
    public static final int FLAG_FLEXIBLE_ACTIVITY = 0x4;
    public static final int FLAG_OPLUS_COMPAT_WINDOW = 0x2;
    public static final int FONT_VARIATION_SETTINGS_CHANGED = 0x1000000;
    private static final int MATERIAL_COLOR_CHANGED = 0x80000000;
    public static final long MAX_MATERIAL_HIGH = 0x6fffffffL;
    public static final int OPLUS_CONFIG_CHANGED = 0x10000000;
    public static final int OPLUS_CONFIG_FOLER_ANGLE = 0x10000;
    public static final int OPLUS_DARKMODE_RANK_CHANGED = 0x1;
    public static final int THEME_NEW_SKIN_CHANGED = 0x9000000;
    public static final int THEME_OLD_SKIN_CHANGED = 0x8000000;
    public static final int UX_ICON_CONFIG_CHANGED = 0x800000;
    public static final int WINDOW_CONFIG_EXTRA_FLAG = 0x40000;
    public static final int WINDOW_CONFIG_SCENARIO = 0x80000;

    public int mThemeChanged;
    public long mThemeChangedFlags;
    public int mFlipFont;
    public int mAccessibleChanged;
    public long mUxIconConfig;
    public long mOplusConfigType;
    public long mOplusChangedConfigs;
    public int mUserId = -1;
    public int mFontUserId = -1;
    public long mMaterialColor = -1L;
    public int mFontVariationSettings = -1;
    public String mIconPackName = "";
    public float mDarkModeDialogBgMaxL = -1f;
    public float mDarkModeBackgroundMaxL = -1f;
    public float mDarkModeForegroundMinL = -1f;
    public int mBurmeseFontFlag;
    public int mFontOpSansSettings = -1;
    public float mFoldingAngle = -1f;
    public String mThemePrefix = "";

    private int mFlag;
    private int mExtraFlag;
    private int mScenario;
    private int mFlexibleActivitySuitable = -1;
    private int mPuttDisplayFlag = -1;

    public OplusExtraConfiguration() {
    }

    @Override
    public int compareTo(Object obj) {
        return compareTo((OplusExtraConfiguration) obj);
    }

    public int compareTo(OplusExtraConfiguration extraconfiguration) {
        int i = 0;
        i = mThemeChanged - extraconfiguration.mThemeChanged;
        if (i != 0) {
            return i;
        }
        i = mFlipFont - extraconfiguration.mFlipFont;
        if (i != 0) {
            return i;
        }
        boolean same = ((Object) mIconPackName).equals(extraconfiguration.mIconPackName);
        if (!same) {
            return -1;
        }
        i = mUserId - extraconfiguration.mUserId;
        if (i != 0) {
            return i;
        }
        i = mFontUserId - extraconfiguration.mFontUserId;
        if (i != 0) {
            return i;
        }
        i = mAccessibleChanged - extraconfiguration.mAccessibleChanged;
        if (i != 0) {
            return i;
        }
        i = Long.compare(mMaterialColor, extraconfiguration.mMaterialColor);
        if (i != 0) {
            return i;
        }
        i = Long.compare(mUxIconConfig, extraconfiguration.mUxIconConfig);
        if (i != 0) {
            return i;
        }
        i = Float.compare(mDarkModeBackgroundMaxL, extraconfiguration.mDarkModeBackgroundMaxL);
        if (i != 0) {
            return i;
        }
        i = Float.compare(mDarkModeDialogBgMaxL, extraconfiguration.mDarkModeDialogBgMaxL);
        if (i != 0) {
            return i;
        }
        i = Float.compare(mDarkModeForegroundMinL, extraconfiguration.mDarkModeForegroundMinL);
        if (i != 0) {
            return i;
        }
        i = Float.compare(mFoldingAngle, extraconfiguration.mFoldingAngle);
        if (i != 0) {
            return i;
        }
        i = mFontVariationSettings - extraconfiguration.mFontVariationSettings;
        if (i != 0) {
            return i;
        }
        i = mFontOpSansSettings - extraconfiguration.mFontOpSansSettings;
        if (i != 0) {
            return i;
        }
        if (mThemePrefix != null
                && !((Object) mThemePrefix).equals(extraconfiguration.mThemePrefix)) {
            return -1;
        }
        i = mBurmeseFontFlag - extraconfiguration.mBurmeseFontFlag;
        if (i != 0) {
            return i;
        }
        i = mScenario - extraconfiguration.mScenario;
        if (i != 0) {
            return i;
        }
        i = mFlexibleActivitySuitable - extraconfiguration.mFlexibleActivitySuitable;
        if (i != 0) {
            return i;
        }
        i = mPuttDisplayFlag - extraconfiguration.mPuttDisplayFlag;
        if (i != 0) {
            return i;
        }
        i = mExtraFlag - extraconfiguration.mExtraFlag;
        if (i != 0) {
            return i;
        }
        return i;
    }

    public void setTo(OplusExtraConfiguration extraconfiguration) {
        mThemeChanged = extraconfiguration.mThemeChanged;
        mThemeChangedFlags = extraconfiguration.mThemeChangedFlags;
        mFlipFont = extraconfiguration.mFlipFont;
        mUserId = extraconfiguration.mUserId;
        mAccessibleChanged = extraconfiguration.mAccessibleChanged;
        mUxIconConfig = extraconfiguration.mUxIconConfig;
        mFontUserId = extraconfiguration.mFontUserId;
        mMaterialColor = extraconfiguration.mMaterialColor;
        mFontVariationSettings = extraconfiguration.mFontVariationSettings;
        mFoldingAngle = extraconfiguration.mFoldingAngle;
        mIconPackName = extraconfiguration.mIconPackName;
        mOplusConfigType = extraconfiguration.mOplusConfigType;
        mDarkModeDialogBgMaxL = extraconfiguration.mDarkModeDialogBgMaxL;
        mDarkModeForegroundMinL = extraconfiguration.mDarkModeForegroundMinL;
        mDarkModeBackgroundMaxL = extraconfiguration.mDarkModeBackgroundMaxL;
        mOplusChangedConfigs = extraconfiguration.mOplusChangedConfigs;
        mFontOpSansSettings = extraconfiguration.mFontOpSansSettings;
        mThemePrefix = extraconfiguration.mThemePrefix;
        mBurmeseFontFlag = extraconfiguration.mBurmeseFontFlag;
        mFlag = extraconfiguration.mFlag;
        mScenario = extraconfiguration.mScenario;
        mFlexibleActivitySuitable = extraconfiguration.mFlexibleActivitySuitable;
        mPuttDisplayFlag = extraconfiguration.mPuttDisplayFlag;
        mExtraFlag = extraconfiguration.mExtraFlag;
    }

    @Override
    public String toString() {
        StringBuilder stringbuilder = new StringBuilder();
        stringbuilder.append("mThemeChanged= ").append(mThemeChanged)
                .append(", mThemeChangedFlags= ").append(Long.toHexString(mThemeChangedFlags))
                .append(", mFlipFont= ").append(mFlipFont)
                .append(", mScenario= ").append(mScenario)
                .append(", mAccessibleChanged= ").append(mAccessibleChanged)
                .append(", mUxIconConfig= ").append(Long.toHexString(mUxIconConfig))
                .append(", mMaterialColor= ").append(Long.toHexString(mMaterialColor))
                .append(", mUserId= ").append(mUserId)
                .append(", mFontUserId= ").append(mFontUserId)
                .append(", mFontVariationSettings= ")
                .append(Integer.toHexString(mFontVariationSettings))
                .append(", mFoldingAngle = ").append(mFoldingAngle)
                .append(", mIconPackName= ").append(mIconPackName)
                .append(", mDarkModeBackgroundMaxL= ").append(mDarkModeBackgroundMaxL)
                .append(", mDarkModeDialogBgMaxL= ").append(mDarkModeDialogBgMaxL)
                .append(", mDarkModeForegroundMinL= ").append(mDarkModeForegroundMinL)
                .append(", mOplusConfigType= ").append(mOplusConfigType)
                .append(", mOplusChangedConfigs= ").append(mOplusChangedConfigs)
                .append(", OpSans= ").append(mFontOpSansSettings)
                .append(", mBurmeseFontFlag= ").append(mBurmeseFontFlag)
                .append(", mFlag= ").append(Integer.toHexString(mFlag))
                .append(", mExtraFlag= ").append(Integer.toHexString(mExtraFlag))
                .append(", mFlexibleActivitySuitable= ").append(mFlexibleActivitySuitable)
                .append(", mPuttDisplayFlag= ").append(mPuttDisplayFlag);
        if ((mFlag & FLAG_OPLUS_COMPAT_WINDOW) != 0) {
            stringbuilder.append(", extraMode=").append("oplus-magic-windows");
        }
        return stringbuilder.toString();
    }

    public void setToDefaults() {
        mThemeChanged = 0;
        mThemeChangedFlags = 0L;
        mFlipFont = 0;
        mUserId = -1;
        mAccessibleChanged = 0;
        mUxIconConfig = 0L;
        mFontUserId = -1;
        mMaterialColor = -1L;
        mFontVariationSettings = -1;
        mFoldingAngle = -1f;
        mIconPackName = "";
        mOplusConfigType = 0L;
        mDarkModeBackgroundMaxL = -1f;
        mDarkModeForegroundMinL = -1f;
        mDarkModeDialogBgMaxL = -1f;
        mOplusChangedConfigs = 0L;
        mBurmeseFontFlag = -1;
        mFontOpSansSettings = -1;
        mThemePrefix = "";
        mFlag = 0;
        mScenario = -1;
        mFlexibleActivitySuitable = -1;
        mPuttDisplayFlag = -1;
        mExtraFlag = 0;
    }

    public int updateFrom(OplusExtraConfiguration extraconfiguration) {
        int i = 0;
        if (extraconfiguration.mThemeChanged > 0
                && mThemeChanged != extraconfiguration.mThemeChanged) {
            i |= THEME_OLD_SKIN_CHANGED;
            mThemeChanged = extraconfiguration.mThemeChanged;
            mThemeChangedFlags = extraconfiguration.mThemeChangedFlags;
            if (extraconfiguration.mUserId >= 0) {
                mUserId = extraconfiguration.mUserId;
            }
            mThemePrefix = extraconfiguration.mThemePrefix;
        }
        if (extraconfiguration.mAccessibleChanged != 0
                && mAccessibleChanged != extraconfiguration.mAccessibleChanged) {
            i |= ACESSIBLE_OPLUS_MODE_CHANGED;
            mAccessibleChanged = extraconfiguration.mAccessibleChanged;
            if (extraconfiguration.mUserId >= 0) {
                mUserId = extraconfiguration.mUserId;
            }
        }
        if (extraconfiguration.mFlipFont > 0 && mFlipFont != extraconfiguration.mFlipFont) {
            i |= CONFIG_FLIPFONT;
            mFlipFont = extraconfiguration.mFlipFont;
        }
        if (extraconfiguration.mUserId >= 0 && mUserId != extraconfiguration.mUserId) {
            i |= OPLUS_CONFIG_CHANGED;
            mUserId = extraconfiguration.mUserId;
        }
        if (extraconfiguration.mFontUserId >= 0 && mFontUserId != extraconfiguration.mFontUserId) {
            i |= OPLUS_CONFIG_CHANGED;
            mFontUserId = extraconfiguration.mFontUserId;
        }
        if (extraconfiguration.mUxIconConfig > 0
                && extraconfiguration.mUxIconConfig != mUxIconConfig) {
            i |= UX_ICON_CONFIG_CHANGED;
            mUxIconConfig = extraconfiguration.mUxIconConfig;
            if (extraconfiguration.mUserId >= 0) {
                mUserId = extraconfiguration.mUserId;
            }
        }
        if (isMaterialChanged(extraconfiguration)) {
            i |= MATERIAL_COLOR_CHANGED;
            i |= ACESSIBLE_OPLUS_MODE_CHANGED;
            mMaterialColor = extraconfiguration.mMaterialColor;
            if (extraconfiguration.mUserId >= 0) {
                mUserId = extraconfiguration.mUserId;
            }
        }
        if (extraconfiguration.mFontVariationSettings > 0
                && extraconfiguration.mFontVariationSettings != mFontVariationSettings) {
            i |= FONT_VARIATION_SETTINGS_CHANGED;
            mFontVariationSettings = extraconfiguration.mFontVariationSettings;
        }
        if (extraconfiguration.mFoldingAngle > -1f
                && extraconfiguration.mFoldingAngle != mFoldingAngle) {
            i |= OPLUS_CONFIG_FOLER_ANGLE;
            mFoldingAngle = extraconfiguration.mFoldingAngle;
        }
        if (extraconfiguration.mIconPackName != null
                && !((Object) extraconfiguration.mIconPackName).equals("")
                && !((Object) extraconfiguration.mIconPackName).equals(mIconPackName)) {
            i |= UX_ICON_CONFIG_CHANGED;
            mIconPackName = extraconfiguration.mIconPackName;
            if (extraconfiguration.mUserId >= 0) {
                mUserId = extraconfiguration.mUserId;
            }
        }
        if (isDarkModeBgChanged(extraconfiguration)) {
            i |= OPLUS_CONFIG_CHANGED;
            mDarkModeBackgroundMaxL = extraconfiguration.mDarkModeBackgroundMaxL;
            mOplusConfigType = OPLUS_DARKMODE_RANK_CHANGED;
        }
        if (isDarkModeDialogBgChanged(extraconfiguration)) {
            i |= OPLUS_CONFIG_CHANGED;
            mDarkModeDialogBgMaxL = extraconfiguration.mDarkModeDialogBgMaxL;
            mOplusConfigType = OPLUS_DARKMODE_RANK_CHANGED;
        }
        if (isDarkModeFgChanged(extraconfiguration)) {
            i |= OPLUS_CONFIG_CHANGED;
            mDarkModeForegroundMinL = extraconfiguration.mDarkModeForegroundMinL;
            mOplusConfigType = OPLUS_DARKMODE_RANK_CHANGED;
        }
        if (isOpSansSettingsChanged(extraconfiguration)) {
            i |= FONT_VARIATION_SETTINGS_CHANGED;
            mFontOpSansSettings = extraconfiguration.mFontOpSansSettings;
        }
        if (extraconfiguration.mBurmeseFontFlag > 0
                && mBurmeseFontFlag != extraconfiguration.mBurmeseFontFlag) {
            i |= CONFIG_FLIPFONT;
            mBurmeseFontFlag = extraconfiguration.mBurmeseFontFlag;
        }
        if (extraconfiguration.mFlag > 0 && extraconfiguration.mFlag != mFlag) {
            mFlag = extraconfiguration.mFlag;
        }
        if (extraconfiguration.mScenario >= 0 && extraconfiguration.mScenario != mScenario) {
            i |= WINDOW_CONFIG_SCENARIO;
            setScenario(extraconfiguration.mScenario);
        }
        if (extraconfiguration.mFlexibleActivitySuitable != -1
                && mFlexibleActivitySuitable != extraconfiguration.mFlexibleActivitySuitable) {
            setFlexibleActivitySuitable(extraconfiguration.mFlexibleActivitySuitable);
        }
        if (extraconfiguration.mPuttDisplayFlag != -1
                && mPuttDisplayFlag != extraconfiguration.mPuttDisplayFlag) {
            setPuttDisplayFlag(extraconfiguration.mPuttDisplayFlag);
        }
        if (extraconfiguration.mExtraFlag > 0 && extraconfiguration.mExtraFlag != mExtraFlag) {
            i |= WINDOW_CONFIG_EXTRA_FLAG;
            setExtraFlag(extraconfiguration.mExtraFlag);
        }
        return i;
    }

    public int diff(OplusExtraConfiguration extraconfiguration) {
        int i = 0;
        if (extraconfiguration.mThemeChanged > 0
                && mThemeChanged != extraconfiguration.mThemeChanged) {
            i |= THEME_OLD_SKIN_CHANGED;
        } else if (mThemeChanged > 0 && extraconfiguration.mThemeChanged <= 0) {
            i |= THEME_OLD_SKIN_CHANGED;
        }
        if (extraconfiguration.mAccessibleChanged != 0
                && mAccessibleChanged != extraconfiguration.mAccessibleChanged) {
            i |= ACESSIBLE_OPLUS_MODE_CHANGED;
        }
        if (extraconfiguration.mFlipFont > 0 && mFlipFont != extraconfiguration.mFlipFont) {
            i |= CONFIG_FLIPFONT;
        }
        if (extraconfiguration.mUserId >= 0 && mUserId != extraconfiguration.mUserId) {
            i |= OPLUS_CONFIG_CHANGED;
        }
        if (extraconfiguration.mFontUserId >= 0 && mFontUserId != extraconfiguration.mFontUserId) {
            i |= OPLUS_CONFIG_CHANGED;
        }
        if (extraconfiguration.mUxIconConfig > 0
                && mUxIconConfig != extraconfiguration.mUxIconConfig) {
            i |= UX_ICON_CONFIG_CHANGED;
        }
        if (isMaterialChanged(extraconfiguration)) {
            i |= MATERIAL_COLOR_CHANGED;
            i |= ACESSIBLE_OPLUS_MODE_CHANGED;
        }
        if (extraconfiguration.mFontVariationSettings > 0
                && mFontVariationSettings != extraconfiguration.mFontVariationSettings) {
            i |= FONT_VARIATION_SETTINGS_CHANGED;
        }
        if (extraconfiguration.mFoldingAngle > -1f
                && extraconfiguration.mFoldingAngle != mFoldingAngle) {
            i |= OPLUS_CONFIG_FOLER_ANGLE;
        }
        if (extraconfiguration.mIconPackName != null
                && !((Object) extraconfiguration.mIconPackName).equals("")
                && !((Object) extraconfiguration.mIconPackName).equals(mIconPackName)) {
            i |= UX_ICON_CONFIG_CHANGED;
        }
        if (isDarkModeBgChanged(extraconfiguration)) {
            i |= OPLUS_CONFIG_CHANGED;
        }
        if (isDarkModeDialogBgChanged(extraconfiguration)) {
            i |= OPLUS_CONFIG_CHANGED;
        }
        if (isDarkModeFgChanged(extraconfiguration)) {
            i |= OPLUS_CONFIG_CHANGED;
        }
        if (isOpSansSettingsChanged(extraconfiguration)) {
            i |= FONT_VARIATION_SETTINGS_CHANGED;
        }
        if (extraconfiguration.mBurmeseFontFlag > 0
                && mBurmeseFontFlag != extraconfiguration.mBurmeseFontFlag) {
            i |= CONFIG_FLIPFONT;
        }
        if (extraconfiguration.mScenario >= 0 && extraconfiguration.mScenario != mScenario) {
            i |= WINDOW_CONFIG_SCENARIO;
        }
        if (extraconfiguration.mExtraFlag > 0 && extraconfiguration.mExtraFlag != mExtraFlag) {
            i |= WINDOW_CONFIG_EXTRA_FLAG;
        }
        return i;
    }

    public static boolean needNewResources(int i) {
        boolean flag = false;
        if ((i & THEME_OLD_SKIN_CHANGED) != 0) {
            flag = true;
        } else if ((i & CONFIG_FLIPFONT) != 0) {
            flag = true;
        } else if ((i & 0x200) != 0) {
            flag = true;
        } else if ((i & UX_ICON_CONFIG_CHANGED) != 0) {
            flag = true;
        } else {
            flag = false;
        }
        return flag;
    }

    public static boolean needAccessNewResources(int i) {
        return (i & ACESSIBLE_OPLUS_MODE_CHANGED) != 0 || (i & MATERIAL_COLOR_CHANGED) != 0
                || (i & UX_ICON_CONFIG_CHANGED) != 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(mThemeChanged);
        parcel.writeLong(mThemeChangedFlags);
        parcel.writeInt(mFlipFont);
        parcel.writeInt(mUserId);
        parcel.writeInt(mAccessibleChanged);
        parcel.writeLong(mUxIconConfig);
        parcel.writeInt(mFontUserId);
        parcel.writeLong(mMaterialColor);
        parcel.writeInt(mFontVariationSettings);
        parcel.writeString(mIconPackName);
        parcel.writeLong(mOplusConfigType);
        parcel.writeFloat(mDarkModeForegroundMinL);
        parcel.writeFloat(mDarkModeBackgroundMaxL);
        parcel.writeFloat(mDarkModeDialogBgMaxL);
        parcel.writeFloat(mFoldingAngle);
        parcel.writeLong(mOplusChangedConfigs);
        parcel.writeInt(mBurmeseFontFlag);
        parcel.writeInt(mFontOpSansSettings);
        parcel.writeString(mThemePrefix);
        parcel.writeInt(mFlag);
        parcel.writeInt(mScenario);
        parcel.writeInt(mFlexibleActivitySuitable);
        parcel.writeInt(mPuttDisplayFlag);
        parcel.writeInt(mExtraFlag);
    }

    public void readFromParcel(Parcel parcel) {
        mThemeChanged = parcel.readInt();
        mThemeChangedFlags = parcel.readLong();
        mFlipFont = parcel.readInt();
        mUserId = parcel.readInt();
        mAccessibleChanged = parcel.readInt();
        mUxIconConfig = parcel.readLong();
        mFontUserId = parcel.readInt();
        mMaterialColor = parcel.readLong();
        mFontVariationSettings = parcel.readInt();
        mIconPackName = parcel.readString();
        mOplusConfigType = parcel.readLong();
        mDarkModeForegroundMinL = parcel.readFloat();
        mDarkModeBackgroundMaxL = parcel.readFloat();
        mDarkModeDialogBgMaxL = parcel.readFloat();
        mFoldingAngle = parcel.readFloat();
        mOplusChangedConfigs = parcel.readLong();
        mBurmeseFontFlag = parcel.readInt();
        mFontOpSansSettings = parcel.readInt();
        mThemePrefix = parcel.readString();
        mFlag = parcel.readInt();
        mScenario = parcel.readInt();
        mFlexibleActivitySuitable = parcel.readInt();
        mPuttDisplayFlag = parcel.readInt();
        mExtraFlag = parcel.readInt();
    }

    @Override
    public int hashCode() {
        int i = 0;
        i = mThemeChanged + (int) mThemeChangedFlags;
        i = 31 * i + mFlipFont + mAccessibleChanged * 16 + mUserId * 8 + (int) mUxIconConfig;
        i = 31 * i + mScenario;
        i += ((Object) mIconPackName).hashCode();
        return i;
    }

    private boolean isDarkModeBgChanged(OplusExtraConfiguration extraConfiguration) {
        return extraConfiguration.mDarkModeBackgroundMaxL >= 0
                && extraConfiguration.mDarkModeBackgroundMaxL != mDarkModeBackgroundMaxL;
    }

    private boolean isDarkModeFgChanged(OplusExtraConfiguration extraConfiguration) {
        return extraConfiguration.mDarkModeForegroundMinL >= 0
                && extraConfiguration.mDarkModeForegroundMinL != mDarkModeForegroundMinL;
    }

    private boolean isDarkModeDialogBgChanged(OplusExtraConfiguration extraConfiguration) {
        return extraConfiguration.mDarkModeDialogBgMaxL >= 0
                && extraConfiguration.mDarkModeDialogBgMaxL != mDarkModeDialogBgMaxL;
    }

    public static boolean shouldReportExtra(int i, int real) {
        return false;
    }

    private boolean isOpSansSettingsChanged(OplusExtraConfiguration newExtraCfg) {
        return newExtraCfg.mFontOpSansSettings >= 0
                && newExtraCfg.mFontOpSansSettings != mFontOpSansSettings;
    }

    private boolean isMaterialChanged(OplusExtraConfiguration extraConfig) {
        long oldHigh = mMaterialColor >> 32;
        long newHigh = extraConfig.mMaterialColor >> 32;
        return (oldHigh < newHigh || (oldHigh >= MAX_MATERIAL_HIGH - 1 && newHigh <= 1))
                && extraConfig.mMaterialColor >= 0;
    }

    public int getFlag() {
        return mFlag;
    }

    public void setFlag(int flag) {
        mFlag = flag;
    }

    public void setScenario(int scenario) {
        mScenario = scenario;
    }

    public int getScenario() {
        return mScenario;
    }

    public boolean isFlexibleActivitySuitable() {
        return mFlexibleActivitySuitable == 1;
    }

    public void setFlexibleActivitySuitable(int flexibleActivitySuitable) {
        mFlexibleActivitySuitable = flexibleActivitySuitable;
    }

    public boolean isPuttDisplay() {
        return mPuttDisplayFlag == 1;
    }

    public void setPuttDisplayFlag(int puttDisplayFlag) {
        mPuttDisplayFlag = puttDisplayFlag;
    }

    public void setExtraFlag(int extraFlag) {
        mExtraFlag = extraFlag;
    }

    public int getExtraFlag() {
        return mExtraFlag;
    }
}
