package android.content;

import android.annotation.Hide;
import android.os.Parcel;

/** @hide */
@Hide
public class OplusBaseIntent {
    private static final int PARCEL_MAGIC = 0x4f494e01;
    private static final int PARCEL_SIZE = 10 * Integer.BYTES;

    @Hide public static final int FLAG_RECEIVER_OPLUSQUEUE = 524288;
    @Hide public static final int FLAG_RECEIVER_QUEUE_PRIOR = 1048576;
    @Hide public static final int OPLUS_FLAG_ACTIVITY_CONTINUE_PRIVACY = 536870912;
    @Hide public static final int OPLUS_FLAG_ACTIVITY_CONTINUE_REQUIRED = 268435456;
    @Hide public static final int OPLUS_FLAG_ACTIVITY_KEEP_RESUM_WHEN_SLEEPING = 1073741824;
    @Hide public static final int OPLUS_FLAG_ACTIVITY_SECURE_POLICY = -2147483648;
    @Hide public static final int OPLUS_FLAG_BELONG_TASKVIEW = 262144;
    @Hide public static final int OPLUS_FLAG_KEEP_CHOOSER_LABEL_FOR_MULTI_APP = 8192;
    @Hide public static final int OPLUS_FLAG_MULTI_APP_DIRECT_MULTI_APP = 4096;
    @Hide public static final int OPLUS_FLAG_MULTI_APP_SKIP_CHOOSER = 2048;
    @Hide public static final int OPLUS_FLAG_MUTIL_APP = 1024;
    @Hide public static final int OPLUS_FLAG_MUTIL_CHOOSER = 512;
    @Hide public static final int OPLUS_FLAG_RECEIVER_OPLUSQUEUE = 2;
    @Hide public static final int OPLUS_FLAG_RECEIVER_QUEUE_PRIOR = 1;

    private OplusIntentExt mIntentExt;
    private int mOplusFlags;
    private int mOplusUserId = -1;
    private int mCallingUid = -1;
    private int mUid = -1;
    private int mPid = -1;
    private int mIsFromGameSpace;
    private int mIsForFreeForm;
    private int mPairLaunchWindowingMode;
    private int mStartFromOcar;

    protected OplusBaseIntent() {
    }

    protected OplusBaseIntent(OplusBaseIntent other, int copyMode) {
        copyOplusFields(other);
    }

    final synchronized OplusIntentExt getOrCreateIntentExt() {
        if (mIntentExt == null) {
            mIntentExt = new OplusIntentExt(this);
        }
        return mIntentExt;
    }

    final void copyOplusFields(OplusBaseIntent other) {
        mOplusFlags = other.mOplusFlags;
        mOplusUserId = other.mOplusUserId;
        mCallingUid = other.mCallingUid;
        mUid = other.mUid;
        mPid = other.mPid;
        mIsFromGameSpace = other.mIsFromGameSpace;
        mIsForFreeForm = other.mIsForFreeForm;
        mPairLaunchWindowingMode = other.mPairLaunchWindowingMode;
        mStartFromOcar = other.mStartFromOcar;
        if (other.mIntentExt != null || mIntentExt != null) {
            getOrCreateIntentExt().copyLocalFields(other.mIntentExt);
        }
    }

    @Hide
    public int fillIn(OplusBaseIntent other, int flags) {
        int oldFlags = mOplusFlags;
        copyOplusFields(other);
        mOplusFlags |= oldFlags;
        return 0;
    }

    @Hide
    public int getOplusFlags() {
        return mOplusFlags;
    }

    @Hide
    public void setOplusFlags(int flags) {
        mOplusFlags = flags;
    }

    @Hide
    public void addOplusFlags(int flags) {
        mOplusFlags |= flags;
    }

    @Hide
    public void removeOplusFlags(int flags) {
        mOplusFlags &= ~flags;
    }

    @Hide
    public int getOplusUserId() {
        return mOplusUserId;
    }

    @Hide
    public void setOplusUserId(int userId) {
        mOplusUserId = userId;
    }

    @Hide
    public int getCallingUid() {
        return mCallingUid;
    }

    @Hide
    public void setCallingUid(int callingUid) {
        mCallingUid = callingUid;
    }

    @Hide
    public int getUid() {
        return mUid;
    }

    @Hide
    public void setUid(int uid) {
        mUid = uid;
    }

    @Hide
    public int getPid() {
        return mPid;
    }

    @Hide
    public void setPid(int pid) {
        mPid = pid;
    }

    @Hide
    public int getIsFromGameSpace() {
        return mIsFromGameSpace;
    }

    @Hide
    public void setIsFromGameSpace(int fromGameSpace) {
        mIsFromGameSpace = fromGameSpace;
    }

    @Hide
    public int getIsForFreeForm() {
        return mIsForFreeForm;
    }

    @Hide
    public void setIsForFreeForm(int forFreeForm) {
        mIsForFreeForm = forFreeForm;
    }

    @Hide
    public int getPairLaunchWindowingMode() {
        return mPairLaunchWindowingMode;
    }

    @Hide
    public void setPairLaunchWindowingMode(int mode) {
        mPairLaunchWindowingMode = mode;
    }

    @Hide
    public int getStartFromOcar() {
        return mStartFromOcar;
    }

    @Hide
    public void setStartFromOcar(int startFromOcar) {
        mStartFromOcar = startFromOcar;
    }

    @Hide
    public void readFromParcel(Parcel in) {
        if (in.dataAvail() >= PARCEL_SIZE) {
            int position = in.dataPosition();
            if (in.readInt() == PARCEL_MAGIC) {
                mOplusFlags = in.readInt();
                mOplusUserId = in.readInt();
                mCallingUid = in.readInt();
                mUid = in.readInt();
                mPid = in.readInt();
                mIsFromGameSpace = in.readInt();
                mIsForFreeForm = in.readInt();
                mPairLaunchWindowingMode = in.readInt();
                mStartFromOcar = in.readInt();
                if (mIntentExt != null) {
                    mIntentExt.copyLocalFields(null);
                }
                return;
            }
            in.setDataPosition(position);
        }
        copyOplusFields(new OplusBaseIntent());
    }

    @Hide
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(PARCEL_MAGIC);
        out.writeInt(mOplusFlags);
        out.writeInt(mOplusUserId);
        out.writeInt(mCallingUid);
        out.writeInt(mUid);
        out.writeInt(mPid);
        out.writeInt(mIsFromGameSpace);
        out.writeInt(mIsForFreeForm);
        out.writeInt(mPairLaunchWindowingMode);
        out.writeInt(mStartFromOcar);
    }

    @Override
    public String toString() {
        return "OplusBaseIntent{oplusFlags=0x" + Integer.toHexString(mOplusFlags)
                + " oplusUserId=" + mOplusUserId + " callingUid=" + mCallingUid
                + " uid=" + mUid + " pid=" + mPid + " isFromGameSpace=" + mIsFromGameSpace
                + " isForFreeForm=" + mIsForFreeForm
                + " pairLaunchWindowingMode=" + mPairLaunchWindowingMode
                + " startFromOcar=" + mStartFromOcar + "}";
    }
}
