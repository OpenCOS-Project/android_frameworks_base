package android.hardware.fingerprint;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusFingerprint implements Parcelable {
    private static final String EMPTY_NAME = "NULL";

    private final CharSequence mName;
    private final int mBiometricId;
    private final long mDeviceId;
    private final int mGroupId;
    private final int mFingerFlags;

    public OplusFingerprint(CharSequence name, int groupId, int fingerId, long deviceId,
            int fingerFlags) {
        mName = name;
        mGroupId = groupId;
        mBiometricId = fingerId;
        mDeviceId = deviceId;
        mFingerFlags = fingerFlags;
    }

    private OplusFingerprint(Parcel in) {
        mName = in.readString();
        mBiometricId = in.readInt();
        mDeviceId = in.readLong();
        mGroupId = in.readInt();
        mFingerFlags = in.readInt();
    }

    public CharSequence getName() {
        return mName;
    }

    public int getBiometricId() {
        return mBiometricId;
    }

    public long getDeviceId() {
        return mDeviceId;
    }

    public int getGroupId() {
        return mGroupId;
    }

    public int getFingerFlags() {
        return mFingerFlags;
    }

    @Override
    public String toString() {
        return "{flag=" + Integer.toHexString(mFingerFlags) + ",mGroupId=" + mGroupId
                + ",fingerId=" + mBiometricId + ",deviceId=" + mDeviceId + "}";
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(mName != null ? mName.toString() : EMPTY_NAME);
        out.writeInt(mBiometricId);
        out.writeLong(mDeviceId);
        out.writeInt(mGroupId);
        out.writeInt(mFingerFlags);
    }

    public static final Creator<OplusFingerprint> CREATOR = new Creator<OplusFingerprint>() {
        @Override
        public OplusFingerprint createFromParcel(Parcel in) {
            return new OplusFingerprint(in);
        }

        @Override
        public OplusFingerprint[] newArray(int size) {
            return new OplusFingerprint[size];
        }
    };
}
