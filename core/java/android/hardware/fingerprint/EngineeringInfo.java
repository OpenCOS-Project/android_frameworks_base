package android.hardware.fingerprint;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class EngineeringInfo implements Parcelable {
    private final int[] mKey;
    private final String[] mValue;

    public EngineeringInfo(int[] key, String[] value) {
        mKey = key;
        mValue = value;
    }

    private EngineeringInfo(Parcel in) {
        mKey = in.createIntArray();
        mValue = in.createStringArray();
    }

    public int[] getKey() {
        return mKey;
    }

    public String[] getValue() {
        return mValue;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeIntArray(mKey);
        out.writeStringArray(mValue);
    }

    public static final Creator<EngineeringInfo> CREATOR = new Creator<EngineeringInfo>() {
        @Override
        public EngineeringInfo createFromParcel(Parcel in) {
            return new EngineeringInfo(in);
        }

        @Override
        public EngineeringInfo[] newArray(int size) {
            return new EngineeringInfo[size];
        }
    };
}
