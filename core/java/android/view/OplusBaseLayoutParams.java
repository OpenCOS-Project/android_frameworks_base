package android.view;

import android.annotation.Hide;
import android.os.Parcel;

/** @hide */
@Hide
public class OplusBaseLayoutParams extends ViewGroup.LayoutParams {
    private static final int PARCEL_MAGIC = 0x4f4c5001;
    private static final int PARCEL_SIZE = 9 * Integer.BYTES;

    @Hide public static final int BACK_GESTURE_EXCLUSION_NO_RESTRICTION = 1;
    @Hide public static final int BACK_GESTURE_RESTRICTION_DEFAULT = 0;
    @Hide public static final int BACK_SWITCH_APP_GESTURE_DISABLED = 2;
    @Hide public static final int DEFAULT_STATUS_BAR = 0;
    @Hide public static final int DISABLE_STATUS_BAR = 1;
    @Hide public static final int ENABLE_STATUS_BAR = 2;
    @Hide public static final int FLAG_ALLOW_GESTURE_IGNORING_BAR_VISIBILITY = 4096;
    @Hide public static final int FLAG_AMEND_DROP_CUSTOM_ANIMATION = 2048;
    @Hide public static final int FLAG_DISABLE_STATUS_BAR = 1048576;
    @Hide public static final int FLAG_ENABLE_STATUS_BAR = 2097152;
    @Hide public static final int FLAG_FLEXIBLE_ACTIVITY = 2;
    @Hide public static final int FLAG_FLEXIBLE_WINDOW_MODE_CANVAS = 128;
    @Hide public static final int FLAG_FLEXIBLE_WINDOW_MODE_FLOAT = 16;
    @Hide public static final int FLAG_FLEXIBLE_WINDOW_MODE_MINIMIZED = 256;
    @Hide public static final int FLAG_FORCE_OVERRIDE_ORIENTATION_ON_SUB_DISPLAY = 8;
    @Hide public static final int FLAG_FORCE_SHOW_ON_SUB_DISPLAY = 4;
    @Hide public static final int FLAG_IGNORE_HOME_KEY = 33554432;
    @Hide public static final int FLAG_IGNORE_HOME_MENU = 16777216;
    @Hide public static final int FLAG_IMENU_KEY = 67108864;
    @Hide public static final int FLAG_INSENSIBLE_WINDOW = 2048;
    @Hide public static final int FLAG_NAVIGATION_AUTO_COLOR_REVERSAL_DISABLE = 32768;
    @Hide public static final int FLAG_NO_DROP_ANIMATION = 8192;
    @Hide public static final int FLAG_SET_CORNER_RADIUS = 32;
    @Hide public static final int FLAG_SET_SHADOW_RADIUS = 64;
    @Hide public static final int FLAG_STARTING_WINDOW_BIG_ICON = 768;
    @Hide public static final int FLAG_USB_DIALOG_BLOCKED = 16384;
    @Hide public static final int FLAG_WINDOW_EXPAND_TOUCH_REGION = 512;
    @Hide public static final int IGNORE_HOME_KEY = 2;
    @Hide public static final int IGNORE_HOME_MENU_KEY = 1;
    @Hide public static final int IGNORE_MENU_KEY = 3;
    @Hide public static final int OPLUS_FLAG_WINDOW_DEFAULT = 0;
    @Hide public static final int OPLUS_FLAG_WINDOW_SPRING = 65536;
    @Hide public static final int OPLUS_FLAG_WINDOW_USER_DEFINED_TOAST = 1;
    @Hide public static final int PRIVATE_FLAG_BOTTOM_ALERT_DIALOG = 16777216;
    @Hide public static final int PRIVATE_FLAG_NAVIGATION_BAR_LIGHT = -2147483648;
    @Hide public static final int TYPE_DRAG_SCREEN_BACKGROUND = 2301;
    @Hide public static final int TYPE_DRAG_SCREEN_FOREGROUND = 2302;
    @Hide public static final int TYPE_SYSTEM_DRAGDROP_OVERLAY = 2098;

    @Hide public int backGestureRestriction;
    @Hide public int ignoreHomeMenuKey;
    @Hide public int isDisableStatusBar;
    @Hide public int navigationBarColor;
    @Hide public int navigationBarVisibility;
    @Hide public int oplusFlags;
    @Hide public boolean scrollsToTop;
    @Hide public boolean supportColorPickFill;

    public OplusBaseLayoutParams() {
    }

    public OplusBaseLayoutParams(int width, int height) {
        super(width, height);
    }

    @Hide
    public final int copyFrom(OplusBaseLayoutParams other) {
        int changes = 0;
        if (backGestureRestriction != other.backGestureRestriction
                || ignoreHomeMenuKey != other.ignoreHomeMenuKey
                || oplusFlags != other.oplusFlags || scrollsToTop != other.scrollsToTop) {
            backGestureRestriction = other.backGestureRestriction;
            ignoreHomeMenuKey = other.ignoreHomeMenuKey;
            oplusFlags = other.oplusFlags;
            scrollsToTop = other.scrollsToTop;
            changes |= WindowManager.LayoutParams.FLAGS_CHANGED;
        }
        if (isDisableStatusBar != other.isDisableStatusBar
                || navigationBarColor != other.navigationBarColor
                || navigationBarVisibility != other.navigationBarVisibility
                || supportColorPickFill != other.supportColorPickFill) {
            isDisableStatusBar = other.isDisableStatusBar;
            navigationBarColor = other.navigationBarColor;
            navigationBarVisibility = other.navigationBarVisibility;
            supportColorPickFill = other.supportColorPickFill;
            changes |= WindowManager.LayoutParams.SYSTEM_UI_VISIBILITY_CHANGED;
        }
        return changes;
    }

    @Hide
    public void readFromParcel(Parcel in) {
        if (in.dataAvail() < PARCEL_SIZE) {
            return;
        }
        int position = in.dataPosition();
        if (in.readInt() != PARCEL_MAGIC) {
            in.setDataPosition(position);
            return;
        }
        backGestureRestriction = in.readInt();
        ignoreHomeMenuKey = in.readInt();
        isDisableStatusBar = in.readInt();
        navigationBarColor = in.readInt();
        navigationBarVisibility = in.readInt();
        oplusFlags = in.readInt();
        scrollsToTop = in.readBoolean();
        supportColorPickFill = in.readBoolean();
    }

    @Hide
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(PARCEL_MAGIC);
        out.writeInt(backGestureRestriction);
        out.writeInt(ignoreHomeMenuKey);
        out.writeInt(isDisableStatusBar);
        out.writeInt(navigationBarColor);
        out.writeInt(navigationBarVisibility);
        out.writeInt(oplusFlags);
        out.writeBoolean(scrollsToTop);
        out.writeBoolean(supportColorPickFill);
    }

    @Hide
    public String toString(String prefix) {
        return prefix + "oplusFlags=0x" + Integer.toHexString(oplusFlags)
                + " backGestureRestriction=" + backGestureRestriction
                + " ignoreHomeMenuKey=" + ignoreHomeMenuKey
                + " isDisableStatusBar=" + isDisableStatusBar
                + " navigationBarColor=0x" + Integer.toHexString(navigationBarColor)
                + " navigationBarVisibility=" + navigationBarVisibility
                + " scrollsToTop=" + scrollsToTop
                + " supportColorPickFill=" + supportColorPickFill;
    }

    public final com.oplus.view.OplusLayoutParams mOplusLayoutParams =
            new com.oplus.view.OplusLayoutParams();
}
