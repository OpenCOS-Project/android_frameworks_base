package com.oplus.os;

/** @hide */
public class WaveformEffect {
    private boolean mEffectLoop;
    private boolean mIsRingtoneCustomized;
    private java.lang.String mRingtoneFilePath;
    private int mRingtoneVibrateType;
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
    
    public Builder(com.oplus.os.WaveformEffect arg0) {
    }

    public com.oplus.os.WaveformEffect.Builder setEffectLoop(boolean arg0) {
        this.mEffectLoop = arg0;
        return this;
    }

    public com.oplus.os.WaveformEffect.Builder setIsRingtoneCustomized(boolean arg0) {
        this.mIsRingtoneCustomized = arg0;
        return this;
    }

    public com.oplus.os.WaveformEffect.Builder setRingtoneFilePath(java.lang.String arg0) {
        this.mRingtoneFilePath = arg0;
        return this;
    }

    public com.oplus.os.WaveformEffect.Builder setRingtoneVibrateType(int arg0) {
        this.mRingtoneVibrateType = arg0;
        return this;
    }

    private boolean mEffectLoop;

    private boolean mIsRingtoneCustomized;

    private java.lang.String mRingtoneFilePath;

    private int mRingtoneVibrateType;
}

    public static final android.os.Parcelable.Creator CREATOR = null;

    public static final int EFFECT_AFGAME_DOUBLE_KILL = 76;

    public static final int EFFECT_AFGAME_NORMAL_KILL = 75;

    public static final int EFFECT_AFGAME_PANTA_KILL = 79;

    public static final int EFFECT_AFGAME_TRIPLE_KILL = 77;

    public static final int EFFECT_AFGAME_ULTRA_KILL = 78;

    public static final int EFFECT_ALARM_ALARM_CLOCK = 238;

    public static final int EFFECT_ALARM_BEEP = 239;

    public static final int EFFECT_ALARM_BREEZE = 240;

    public static final int EFFECT_ALARM_CLOUDSCAPE = 341;

    public static final int EFFECT_ALARM_DAWN = 241;

    public static final int EFFECT_ALARM_DREAM = 242;

    public static final int EFFECT_ALARM_FLUTTERING = 243;

    public static final int EFFECT_ALARM_FLYER = 244;

    public static final int EFFECT_ALARM_GOODENERGY = 342;

    public static final int EFFECT_ALARM_INTERESTING = 245;

    public static final int EFFECT_ALARM_IN_GAME_ALARM = 364;

    public static final int EFFECT_ALARM_LEISURELY = 246;

    public static final int EFFECT_ALARM_MEMORY = 247;

    public static final int EFFECT_ALARM_PACMAN = 317;

    public static final int EFFECT_ALARM_RELIEVED = 248;

    public static final int EFFECT_ALARM_RIPPLE = 249;

    public static final int EFFECT_ALARM_SLOWLY = 250;

    public static final int EFFECT_ALARM_SPRING = 251;

    public static final int EFFECT_ALARM_STARS = 252;

    public static final int EFFECT_ALARM_SURGING = 253;

    public static final int EFFECT_ALARM_TACTFULLY = 254;

    public static final int EFFECT_ALARM_THE_WIND = 255;

    public static final int EFFECT_ALARM_WAKE_UP_SAMURAI = 363;

    public static final int EFFECT_ALARM_WALKING_IN_THE_RAIN = 256;

    public static final int EFFECT_ALARM_WEATHER_CLOUDY = 145;

    public static final int EFFECT_ALARM_WEATHER_DEFAULT = 147;

    public static final int EFFECT_ALARM_WEATHER_RAIN = 151;

    public static final int EFFECT_ALARM_WEATHER_SMOG = 149;

    public static final int EFFECT_ALARM_WEATHER_SNOW = 150;

    public static final int EFFECT_ALARM_WEATHER_SUNNY = 148;

    public static final int EFFECT_ALARM_WEATHER_THUNDERSTORM = 146;

    public static final int EFFECT_ALARM_WEATHER_WIND = 144;

    public static final int EFFECT_ALERTSLIDER_DOWN = 308;

    public static final int EFFECT_ARTIST_ALARM = 313;

    public static final int EFFECT_ARTIST_NOTIFICATION = 310;

    public static final int EFFECT_ARTIST_RINGTONE = 311;

    public static final int EFFECT_ARTIST_TEXT = 312;

    public static final int EFFECT_CANYON_CALL = 351;

    public static final int EFFECT_CHASE = 269;

    public static final int EFFECT_CIRCLE_TO_SEARCH = 527;

    public static final int EFFECT_CLEAR_NOTIFICATION_HISTORY = 471;

    public static final int EFFECT_CLIMBER = 268;

    public static final int EFFECT_CUSTOMIZED_ATTACH_TO_MIDDLE = 73;

    public static final int EFFECT_CUSTOMIZED_BREATHE_SPREAD_OUT = 74;

    public static final int EFFECT_CUSTOMIZED_CONFLICT = 52;

    public static final int EFFECT_CUSTOMIZED_CONVERGE = 51;

    public static final int EFFECT_CUSTOMIZED_LONG_VIBRATE = 70;

    public static final int EFFECT_CUSTOMIZED_RUSH_LEFT_TO_RIGHT = 53;

    public static final int EFFECT_CUSTOMIZED_SPREAD_OUT = 50;

    public static final int EFFECT_CUSTOMIZED_STRONG_GRANULAR = 69;

    public static final int EFFECT_CUSTOMIZED_STRONG_ONE_SENCOND = 72;

    public static final int EFFECT_CUSTOMIZED_STRONG_POINTFOUR_SENCOND = 71;

    public static final int EFFECT_CUSTOMIZED_THREE_DIMENSION_TOUCH = 49;

    public static final int EFFECT_CUSTOMIZED_WEAK_GRANULAR = 68;

    public static final int EFFECT_EMULATION_KEYBOARD_DOWN = 302;

    public static final int EFFECT_EMULATION_KEYBOARD_UP = 303;

    public static final int EFFECT_ENROLL_FINGERPRINT_SUCCESS = 407;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_1 = 476;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_2 = 480;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_ATTACK2 = 483;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_ATTACK = 477;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_CONTINUOUS_STEPS = 486;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_CRISP = 473;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_CRISP_LONG = 485;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_LONG = 478;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_MICROWAVE_RIPPLES = 484;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_ORDERLY = 488;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_ROUNDABOUT = 479;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_SPORT = 481;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_STEPS = 474;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_STRONG = 489;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_STRONG_ATTACK = 482;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_STRONG_RHYTHM = 487;

    public static final int EFFECT_GAME_CUSTOM_VIBRATION_WEAK = 475;

    public static final int EFFECT_ID_THREE_STAGE_KEY = 430;

    public static final int EFFECT_INPUT_METHOD_LONG_PRESS = 490;

    public static final int EFFECT_INVALID = -1;

    public static final int EFFECT_LOCKSCREEN_FEEDBACK = 406;

    public static final int EFFECT_MODERATE_SHORT_VIBRATE_ONCE = 2;

    public static final int EFFECT_MODERATE_SHORT_VIBRATE_TRIPLE = 3;

    public static final int EFFECT_MODERATE_SHORT_VIBRATE_TWICE = 3;

    public static final int EFFECT_MYSTIC_STORE = 352;

    public static final int EFFECT_NOTIFICATION_ALLAY = 214;

    public static final int EFFECT_NOTIFICATION_ALLUSION = 215;

    public static final int EFFECT_NOTIFICATION_AMIABLE = 216;

    public static final int EFFECT_NOTIFICATION_AUDITION = 366;

    public static final int EFFECT_NOTIFICATION_BEATING = 334;

    public static final int EFFECT_NOTIFICATION_BLARE = 217;

    public static final int EFFECT_NOTIFICATION_BLINK = 343;

    public static final int EFFECT_NOTIFICATION_BLISSFUL = 218;

    public static final int EFFECT_NOTIFICATION_BLOCK = 338;

    public static final int EFFECT_NOTIFICATION_BOWLBELL = 330;

    public static final int EFFECT_NOTIFICATION_BRISK = 219;

    public static final int EFFECT_NOTIFICATION_BUBBLE = 220;

    public static final int EFFECT_NOTIFICATION_CHEERFUL = 221;

    public static final int EFFECT_NOTIFICATION_CIRCLE = 337;

    public static final int EFFECT_NOTIFICATION_CLEAR = 222;

    public static final int EFFECT_NOTIFICATION_COMELY = 223;

    public static final int EFFECT_NOTIFICATION_COZY = 224;

    public static final int EFFECT_NOTIFICATION_CRYSTALCLEAR = 129;

    public static final int EFFECT_NOTIFICATION_DING = 225;

    public static final int EFFECT_NOTIFICATION_EFFERVESCE = 226;

    public static final int EFFECT_NOTIFICATION_ELEGANT = 227;

    public static final int EFFECT_NOTIFICATION_EMERGE = 131;

    public static final int EFFECT_NOTIFICATION_FREE = 228;

    public static final int EFFECT_NOTIFICATION_FUN = 139;

    public static final int EFFECT_NOTIFICATION_GRANULES = 143;

    public static final int EFFECT_NOTIFICATION_HALLUCINATION = 229;

    public static final int EFFECT_NOTIFICATION_HARP = 133;

    public static final int EFFECT_NOTIFICATION_HEARTBEAT = 6;

    public static final int EFFECT_NOTIFICATION_HEY = 332;

    public static final int EFFECT_NOTIFICATION_INBOUND = 230;

    public static final int EFFECT_NOTIFICATION_INGENIOUS = 142;

    public static final int EFFECT_NOTIFICATION_INSTANT = 138;

    public static final int EFFECT_NOTIFICATION_IN_GAME_SMS = 365;

    public static final int EFFECT_NOTIFICATION_JOY = 136;

    public static final int EFFECT_NOTIFICATION_LIGHT = 231;

    public static final int EFFECT_NOTIFICATION_MEET = 232;

    public static final int EFFECT_NOTIFICATION_NAIVETY = 233;

    public static final int EFFECT_NOTIFICATION_NEWS = 333;

    public static final int EFFECT_NOTIFICATION_ONEPLUS_TWINKLE = 237;

    public static final int EFFECT_NOTIFICATION_OVERTONE = 134;

    public static final int EFFECT_NOTIFICATION_PACMAN = 316;

    public static final int EFFECT_NOTIFICATION_PERCUSSION = 135;

    public static final int EFFECT_NOTIFICATION_QUICKLY = 234;

    public static final int EFFECT_NOTIFICATION_RAPID = 8;

    public static final int EFFECT_NOTIFICATION_RECEIVE = 140;

    public static final int EFFECT_NOTIFICATION_REMIND = 7;

    public static final int EFFECT_NOTIFICATION_RHYTHM = 235;

    public static final int EFFECT_NOTIFICATION_RIPPLES = 132;

    public static final int EFFECT_NOTIFICATION_RISE = 331;

    public static final int EFFECT_NOTIFICATION_SHORT = 335;

    public static final int EFFECT_NOTIFICATION_SIMPLE = 128;

    public static final int EFFECT_NOTIFICATION_SPLASH = 141;

    public static final int EFFECT_NOTIFICATION_STREAK = 5;

    public static final int EFFECT_NOTIFICATION_SURPRISE = 236;

    public static final int EFFECT_NOTIFICATION_SYMPHONIC = 4;

    public static final int EFFECT_NOTIFICATION_TOP = 336;

    public static final int EFFECT_NOTIFICATION_TUNES = 130;

    public static final int EFFECT_NOTIFICATION_TWINKLE = 137;

    public static final int EFFECT_NOTIFICATION_WHOOPDOOP = 344;

    public static final int EFFECT_NOTIFICATION_ZANZA = 339;

    public static final int EFFECT_ONE_KEY_CLEAR_RECENT_TASK = 472;

    public static final int EFFECT_OTHER_BIG_SCALE = 9;

    public static final int EFFECT_OTHER_BREATH_SIMULATION = 165;

    public static final int EFFECT_OTHER_BULB = 285;

    public static final int EFFECT_OTHER_CHARGING_SIMULATION = 166;

    public static final int EFFECT_OTHER_CLOSE = 274;

    public static final int EFFECT_OTHER_COMPATIBLE_1 = 278;

    public static final int EFFECT_OTHER_COMPATIBLE_2 = 279;

    public static final int EFFECT_OTHER_COMPLETE = 284;

    public static final int EFFECT_OTHER_ELASTICITY = 286;

    public static final int EFFECT_OTHER_FINGERPRINT_CORRECT_EFFECT = 156;

    public static final int EFFECT_OTHER_HALF_LAP = 275;

    public static final int EFFECT_OTHER_KEYBOARD_MEDIUM = 158;

    public static final int EFFECT_OTHER_KEYBOARD_STRONG = 159;

    public static final int EFFECT_OTHER_KEYBOARD_WEAK = 157;

    public static final int EFFECT_OTHER_SMALL_SCALE = 10;

    public static final int EFFECT_OTHER_STRENGTH_LEVEL_BAR_EDGE = 154;

    public static final int EFFECT_OTHER_STYLESWITCH = 280;

    public static final int EFFECT_OTHER_STYLESWITCH_SOFT = 287;

    public static final int EFFECT_OTHER_SUSPENDBUTTON_BOTTOMOUT = 282;

    public static final int EFFECT_OTHER_SUSPENDBUTTON_MENU = 283;

    public static final int EFFECT_OTHER_THREEFINGERS_LONG = 270;

    public static final int EFFECT_OTHER_THREEFINGERS_SCREENSHOT = 272;

    public static final int EFFECT_OTHER_THREEFINGERS_UP = 271;

    public static final int EFFECT_OTHER_TWOFINGERS_DOWN = 276;

    public static final int EFFECT_OTHER_TWOFINGERS_LONG = 277;

    public static final int EFFECT_OTHER_UNFOLD = 273;

    public static final int EFFECT_OTHER_VOICE_ASSISTANT = 167;

    public static final int EFFECT_OTHER_VOICE_LEVEL_BAR_EDGE = 153;

    public static final int EFFECT_OTHER_WATERRIPPLE = 281;

    public static final int EFFECT_PUBG_RIFLE = 11;

    public static final int EFFECT_PUBG_SHORT_GUN = 12;

    public static final int EFFECT_PUBG_SNIPER = 13;

    public static final int EFFECT_RAZER_CLICKY_PRESS = 288;

    public static final int EFFECT_RAZER_LINEAR_PRESS = 289;

    public static final int EFFECT_RECENT_TASK_FEEDBACK = 367;

    public static final int EFFECT_RINGTONE_ALACRITY = 180;

    public static final int EFFECT_RINGTONE_AMENITY = 181;

    public static final int EFFECT_RINGTONE_BLISS = 106;

    public static final int EFFECT_RINGTONE_BLUES = 182;

    public static final int EFFECT_RINGTONE_BOUNCE = 183;

    public static final int EFFECT_RINGTONE_CALM = 100;

    public static final int EFFECT_RINGTONE_CHILDHOOD = 121;

    public static final int EFFECT_RINGTONE_CLASSIC = 108;

    public static final int EFFECT_RINGTONE_CLOUD = 185;

    public static final int EFFECT_RINGTONE_COMMUTE = 123;

    public static final int EFFECT_RINGTONE_CYCLOTRON = 186;

    public static final int EFFECT_RINGTONE_DANCE = 110;

    public static final int EFFECT_RINGTONE_DAZZLE = 119;

    public static final int EFFECT_RINGTONE_DELIGHT = 107;

    public static final int EFFECT_RINGTONE_DISTINCT = 187;

    public static final int EFFECT_RINGTONE_DREAM = 103;

    public static final int EFFECT_RINGTONE_DREAMJAZZ = 321;

    public static final int EFFECT_RINGTONE_DYNAMIC = 188;

    public static final int EFFECT_RINGTONE_EAGER = 209;

    public static final int EFFECT_RINGTONE_EASTERN_TRANQUILITY = 329;

    public static final int EFFECT_RINGTONE_EBULLITION = 210;

    public static final int EFFECT_RINGTONE_ECHO = 189;

    public static final int EFFECT_RINGTONE_ECLUB = 323;

    public static final int EFFECT_RINGTONE_EXPECT = 190;

    public static final int EFFECT_RINGTONE_FAIRVIEWS = 125;

    public static final int EFFECT_RINGTONE_FANATICAL = 191;

    public static final int EFFECT_RINGTONE_FEELING = 345;

    public static final int EFFECT_RINGTONE_FIREFLY = 112;

    public static final int EFFECT_RINGTONE_FRESHMORNING = 325;

    public static final int EFFECT_RINGTONE_FRIENDSHIP = 211;

    public static final int EFFECT_RINGTONE_FUNK = 324;

    public static final int EFFECT_RINGTONE_FUNKY = 192;

    public static final int EFFECT_RINGTONE_GAZINGOUT = 118;

    public static final int EFFECT_RINGTONE_GUITAR = 193;

    public static final int EFFECT_RINGTONE_HARPING = 194;

    public static final int EFFECT_RINGTONE_HIGHLIGHT = 195;

    public static final int EFFECT_RINGTONE_HOLIDAY = 326;

    public static final int EFFECT_RINGTONE_HOUSEMUSIC = 322;

    public static final int EFFECT_RINGTONE_INNOCENCE = 197;

    public static final int EFFECT_RINGTONE_IN_GAME_RINGTON = 361;

    public static final int EFFECT_RINGTONE_JAZZ_LIFE = 212;

    public static final int EFFECT_RINGTONE_JOURNEY = 198;

    public static final int EFFECT_RINGTONE_JOYOUS = 199;

    public static final int EFFECT_RINGTONE_LAKESIDE = 117;

    public static final int EFFECT_RINGTONE_LAZY = 200;

    public static final int EFFECT_RINGTONE_LDYL = 196;

    public static final int EFFECT_RINGTONE_LONGING = 105;

    public static final int EFFECT_RINGTONE_MARIMBA = 201;

    public static final int EFFECT_RINGTONE_MEMORIES = 115;

    public static final int EFFECT_RINGTONE_MODERN = 328;

    public static final int EFFECT_RINGTONE_MYSTICAL = 202;

    public static final int EFFECT_RINGTONE_NATURE = 346;

    public static final int EFFECT_RINGTONE_NIGHT = 116;

    public static final int EFFECT_RINGTONE_NOSTALGIC = 101;

    public static final int EFFECT_RINGTONE_NOVIBRATE = 67;

    public static final int EFFECT_RINGTONE_OLD_TELEPHONE = 203;

    public static final int EFFECT_RINGTONE_ONEPLUS_CALM = 184;

    public static final int EFFECT_RINGTONE_ONEPLUS_TUNE = 204;

    public static final int EFFECT_RINGTONE_OPTIMISTIC = 206;

    public static final int EFFECT_RINGTONE_PACMAN = 315;

    public static final int EFFECT_RINGTONE_PIANO = 207;

    public static final int EFFECT_RINGTONE_PLAYPARK = 109;

    public static final int EFFECT_RINGTONE_PURE = 127;

    public static final int EFFECT_RINGTONE_REALME_ITSREALME = 82;

    public static final int EFFECT_RINGTONE_REALME_JINGLE = 81;

    public static final int EFFECT_RINGTONE_REALME_TUNE = 80;

    public static final int EFFECT_RINGTONE_RELAX = 120;

    public static final int EFFECT_RINGTONE_RHYTHM = 205;

    public static final int EFFECT_RINGTONE_RM_ITSRM = 82;

    public static final int EFFECT_RINGTONE_RM_JINGLE = 81;

    public static final int EFFECT_RINGTONE_RM_TUNE = 80;

    public static final int EFFECT_RINGTONE_ROCK = 360;

    public static final int EFFECT_RINGTONE_ROMANCE = 102;

    public static final int EFFECT_RINGTONE_SCHOOL = 122;

    public static final int EFFECT_RINGTONE_SILENCE = 114;

    public static final int EFFECT_RINGTONE_SOLITUDE = 126;

    public static final int EFFECT_RINGTONE_STARS = 113;

    public static final int EFFECT_RINGTONE_SUMMER = 124;

    public static final int EFFECT_RINGTONE_SUN_GLITTERING = 213;

    public static final int EFFECT_RINGTONE_TEMPLESOUND = 320;

    public static final int EFFECT_RINGTONE_TRINKETS = 111;

    public static final int EFFECT_RINGTONE_T_JINGLE = 307;

    public static final int EFFECT_RINGTONE_VISIONS = 104;

    public static final int EFFECT_RINGTONE_WATERCICADE = 327;

    public static final int EFFECT_RINGTONE_WHIRL = 208;

    public static final int EFFECT_SCREENSHOT_FEEDBACK = 409;

    public static final int EFFECT_SCROLL_ON_TIME_PICKER = 408;

    public static final int EFFECT_SGAME_2ND_DOUBLE_KILL_CRISP = 492;

    public static final int EFFECT_SGAME_2ND_DOUBLE_KILL_SOFT = 520;

    public static final int EFFECT_SGAME_2ND_GAME_FAILED_CRISP = 497;

    public static final int EFFECT_SGAME_2ND_GAME_FAILED_SOFT = 525;

    public static final int EFFECT_SGAME_2ND_GAME_START_CRISP = 496;

    public static final int EFFECT_SGAME_2ND_GAME_START_SOFT = 524;

    public static final int EFFECT_SGAME_2ND_GAME_VICTORY_CRISP = 498;

    public static final int EFFECT_SGAME_2ND_GAME_VICTORY_SOFT = 526;

    public static final int EFFECT_SGAME_2ND_NORMAL_KILL_CRISP = 491;

    public static final int EFFECT_SGAME_2ND_NORMAL_KILL_SOFT = 519;

    public static final int EFFECT_SGAME_2ND_PENTA_KILL_CRISP = 495;

    public static final int EFFECT_SGAME_2ND_PENTA_KILL_SOFT = 523;

    public static final int EFFECT_SGAME_2ND_QUAD_KILL_CRISP = 494;

    public static final int EFFECT_SGAME_2ND_QUAD_KILL_SOFT = 522;

    public static final int EFFECT_SGAME_2ND_TRIPLE_KILL_CRISP = 493;

    public static final int EFFECT_SGAME_2ND_TRIPLE_KILL_SOFT = 521;

    public static final int EFFECT_SGAME_DOUBLE_KILL = 55;

    public static final int EFFECT_SGAME_FIRST_BLOOD = 54;

    public static final int EFFECT_SGAME_GODLIKE = 62;

    public static final int EFFECT_SGAME_KILLING_SPREE = 59;

    public static final int EFFECT_SGAME_LEGENDARY = 63;

    public static final int EFFECT_SGAME_PANTA_KILL = 58;

    public static final int EFFECT_SGAME_RAMPAGE = 60;

    public static final int EFFECT_SGAME_TRIBLE_KILL = 56;

    public static final int EFFECT_SGAME_ULTRA_KILL = 57;

    public static final int EFFECT_SGAME_UNSTOPPABLE = 61;

    public static final int EFFECT_TELCEL_RIE = 350;

    public static final int EFFECT_VIBRATE_WITH_GT = 314;

    public static final int EFFECT_VIBRATE_WITH_RINGTONE = 64;

    public static final int EFFECT_VIRTUAL_KEY_FEEDBACK = 368;

    public static final int EFFECT_WEAKEST_SHORT_VIBRATE_ONCE = 0;

    public static final int EFFECT_WEAK_EMULATION_KEYBOARD_DOWN = 304;

    public static final int EFFECT_WEAK_EMULATION_KEYBOARD_UP = 305;

    public static final int EFFECT_WEAK_SHORT_VIBRATE_ONCE = 1;

    public static final int EFFFCT_OTHER_STEPABLE_REGULATE = 152;

    public static final int SETTINGS_VALUE_EFFECT_STRONG = 2400;

    public static final int STRENGTH_LIGHT = 0;

    public static final int STRENGTH_MEDIUM = 1;

    public static final int STRENGTH_STRONG = 2;

    public static final int WAVEFORM_INDEX_INVALID = -1;

    public static final int WAVEFORM_NODE_INVALID = -1;

    public static final int WAVEFORM_NODE_RAM = 1;

    public static final int WAVEFORM_NODE_RTP = 2;

    public boolean getAsynchronous() {
        return mAsynchronous;
    }

    public boolean getEffectLoop() {
        return mEffectLoop;
    }

    public boolean getIsRingtoneCustomized() {
        return mIsRingtoneCustomized;
    }

    public java.lang.String getRingtoneFilePath() {
        return mRingtoneFilePath;
    }

    public static java.lang.String getRingtoneTitle(java.lang.String arg0) {
        return "";
    }

    public int getRingtoneVibrateType() {
        return mRingtoneVibrateType;
    }

    public static int getRingtoneWaveFormEffect(java.lang.String arg0) {
        return 0;
    }

    public boolean getStrengthSettingEnabled() {
        return mStrengthSettingEnabled;
    }

    public long[] getWaveFormDurationArray() {
        return new long[0];
    }

    public long[] getWaveFormDurationArray(int arg0) {
        return new long[0];
    }

    public int[] getWaveFormIndexArray() {
        return new int[0];
    }

    public int[] getWaveFormIndexArray(int arg0) {
        return new int[0];
    }

    public int getWaveFormNodeType() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
