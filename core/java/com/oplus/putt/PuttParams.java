package com.oplus.putt;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class PuttParams implements Parcelable {
    public static final Creator<PuttParams> CREATOR = new Creator<PuttParams>() {
        @Override
        public PuttParams createFromParcel(Parcel in) {
            return new PuttParams(in);
        }

        @Override
        public PuttParams[] newArray(int size) {
            return new PuttParams[size];
        }
    };

    public PuttParams() {
    }

    protected PuttParams(Parcel in) {
        clientPackage = (java.lang.String) in.readValue(getClass().getClassLoader());
        clientService = (java.lang.String) in.readValue(getClass().getClassLoader());
        enterAction = in.readInt();
        exitAction = in.readInt();
        exitAnimation = in.readInt();
        extension = (android.os.Bundle) in.readValue(getClass().getClassLoader());
        intent = (android.content.Intent) in.readValue(getClass().getClassLoader());
        puttHash = (java.lang.String) in.readValue(getClass().getClassLoader());
        taskId = in.readInt();
        type = in.readInt();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(clientPackage);
        dest.writeValue(clientService);
        dest.writeInt(enterAction);
        dest.writeInt(exitAction);
        dest.writeInt(exitAnimation);
        dest.writeValue(extension);
        dest.writeValue(intent);
        dest.writeValue(puttHash);
        dest.writeInt(taskId);
        dest.writeInt(type);
    }

    public static final int ACTION_ENTER_ONEPUTT_GESTURE = 11000;

    public static final int ACTION_ENTER_RECENTS = 11001;

    public static final int ACTION_ENTER_START_ACTIVITY = 21000;

    public static final int ACTION_EXIT_APP_CRASH = 12005;

    public static final int ACTION_EXIT_BY_REMOVE_TASK = 12000;

    public static final int ACTION_EXIT_BY_VICE_DISPLAY_HANDLE = 12001;

    public static final int ACTION_EXIT_ONEPUTT_BY_DEFAULT_DISPLAY_HANDLE = 12101;

    public static final int ACTION_EXIT_RESTART_BY_LAUNCH = 12002;

    public static final int ACTION_EXIT_RESTART_BY_SPLITSCREEN = 12004;

    public static final int ACTION_EXIT_RESTART_BY_ZOOM = 12003;

    public static final int ANIMATION_EXIT_RETURN_BACKGROUND_NO_ANIMATION = 14000;

    public static final int ANIMATION_EXIT_RETURN_FOREGROUND_ANIMATION = 14002;

    public static final int ANIMATION_EXIT_RETURN_FOREGROUND_NO_ANIMATION = 14001;

    public static final java.lang.String PUTT_HASH = "Putt";

    public static final java.lang.String TRANSIENT_STATE_HASH = "TransientState";

    public static final int TYPE_ONE_PYTT = 1;

    public static final int TYPE_PUTT = 3;

    public static final int TYPE_TRANSIENT_STATE = 2;

    public java.lang.String clientPackage;

    public java.lang.String clientService;

    public int enterAction;

    public int exitAction;

    public int exitAnimation;

    public android.os.Bundle extension;

    public android.content.Intent intent;

    public java.lang.String puttHash;

    public int taskId;

    public int type;

    public PuttParams(com.oplus.putt.PuttParams arg0) {
        this.clientPackage = arg0.clientPackage;
        this.clientService = arg0.clientService;
        this.enterAction = arg0.enterAction;
        this.exitAction = arg0.exitAction;
        this.exitAnimation = arg0.exitAnimation;
        this.extension = arg0.extension;
        this.intent = arg0.intent;
        this.puttHash = arg0.puttHash;
        this.taskId = arg0.taskId;
        this.type = arg0.type;
    }
}
