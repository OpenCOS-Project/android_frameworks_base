package android.view;

import android.os.Parcel;

/** @hide */
public interface IRemoteAnimationTargetExt {
    default void readFromParcel(Parcel in) {
    }

    default Object getOplusLaunchViewInfo() {
        return null;
    }
}
