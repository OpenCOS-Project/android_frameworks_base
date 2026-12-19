package android.hardware.fingerprint;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/** @hide */
public final class EngineeringInfo implements Parcelable {
    private int[] mKey;
    private String[] mValue;
    private int mLength;
    private HashMap<Integer, String> mEngineeringInfoMap = new HashMap<>();

    public EngineeringInfo(int key, String value) {
        mLength = 1;
        mKey = new int[mLength];
        mValue = new String[mLength];
        mKey[0] = key;
        mValue[0] = value;
        mEngineeringInfoMap.put(key, value);
    }

    public EngineeringInfo(HashMap<Integer, String> map) {
        mEngineeringInfoMap = map;
        mLength = mEngineeringInfoMap.size();
        mKey = new int[mLength];
        mValue = new String[mLength];
        int i = 0;
        for (Map.Entry<Integer, String> entry : mEngineeringInfoMap.entrySet()) {
            mKey[i] = entry.getKey();
            mValue[i] = entry.getValue();
            i++;
        }
    }

    public EngineeringInfo(int length, ArrayList<Integer> keys, ArrayList<String> values) {
        mLength = length;
        mKey = new int[mLength];
        mValue = new String[mLength];
        for (int i = 0; i < mLength; i++) {
            mKey[i] = keys.get(i);
            mValue[i] = values.get(i);
            mEngineeringInfoMap.put(mKey[i], mValue[i]);
        }
    }

    public EngineeringInfo(int[] key, String[] value) {
        mKey = key;
        mValue = value;
        mLength = key != null ? key.length : 0;
        for (int i = 0; i < mLength; i++) {
            mEngineeringInfoMap.put(mKey[i], mValue[i]);
        }
    }

    private EngineeringInfo(Parcel in) {
        mKey = in.createIntArray();
        mValue = in.createStringArray();
        mLength = mKey != null ? mKey.length : 0;
        for (int i = 0; i < mLength; i++) {
            mEngineeringInfoMap.put(mKey[i], mValue[i]);
        }
    }

    public int getLength() {
        return mLength;
    }

    public int[] getKey() {
        return mKey;
    }

    public String[] getValue() {
        return mValue;
    }

    public HashMap<Integer, String> getEngineeringInfoMap() {
        return mEngineeringInfoMap;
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
