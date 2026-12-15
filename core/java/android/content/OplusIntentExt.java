package android.content;

import android.annotation.Hide;
import android.os.Parcel;

@Hide
public final class OplusIntentExt implements IIntentExt {
    private final OplusBaseIntent mBase;
    private int mLaunchStackId;
    private int mRealCallingUid = -1;
    private int mRealCallingPid = -1;
    private int mGlobalDragTargetUserId = -1;
    private int mGlobalDragTargetTaskId = -1;
    private boolean mStartFromSafeController;
    private String mTopActivityCmp = "";

    OplusIntentExt(OplusBaseIntent base) {
        mBase = base;
    }

    void copyLocalFields(IIntentExt other) {
        mLaunchStackId = other != null ? other.getLaunchStackId() : 0;
        mRealCallingUid = other != null ? other.getRealCallingUid() : -1;
        mRealCallingPid = other != null ? other.getRealCallingPid() : -1;
        mGlobalDragTargetUserId = other != null ? other.getGlobalDragTargetUserIdOrNot(-1) : -1;
        mGlobalDragTargetTaskId = other != null ? other.getGlobalDragTargetTaskIdOrNot(-1) : -1;
        mStartFromSafeController = other != null && other.getStartFromSafeController();
        setTopActivityCmp(other != null ? other.getTopActivityCmp() : null);
    }

    @Override
    public int fillIn(IIntentExt other, int flags) {
        if (other != null) {
            addOplusFlags(other.getOplusFlags());
            setOplusUserId(other.getOplusUserId());
            setIsFromGameSpace(other.getIsFromGameSpace());
            setIsForFreeForm(other.getIsForFreeForm());
            setCallingUid(other.getCallingUid());
            setStartFromOcar(other.getStartFromOcar());
            setPairLaunchWindowingMode(other.getPairLaunchWindowingMode());
            copyLocalFields(other);
        }
        return 0;
    }

    @Override
    public void readIntentExt(Intent intent) {
        if (intent != null) {
            fillIn(intent.getIntentExt(), 0);
        }
    }

    @Override
    public int getOplusFlags() {
        return mBase.getOplusFlags();
    }

    @Override
    public void setOplusFlags(int flags) {
        mBase.setOplusFlags(flags);
    }

    @Override
    public void addOplusFlags(int flags) {
        mBase.addOplusFlags(flags);
    }

    @Override
    public void removeOplusFlags(int flags) {
        mBase.removeOplusFlags(flags);
    }

    @Override
    public int getOplusUserId() {
        return mBase.getOplusUserId();
    }

    @Override
    public void setOplusUserId(int userId) {
        mBase.setOplusUserId(userId);
    }

    @Override
    public int getCallingUid() {
        return mBase.getCallingUid();
    }

    @Override
    public void setCallingUid(int callingUid) {
        mBase.setCallingUid(callingUid);
    }

    @Override
    public int getUid() {
        return mBase.getUid();
    }

    @Override
    public void setUid(int uid) {
        mBase.setUid(uid);
    }

    @Override
    public int getPid() {
        return mBase.getPid();
    }

    @Override
    public void setPid(int pid) {
        mBase.setPid(pid);
    }

    @Override
    public int getIsFromGameSpace() {
        return mBase.getIsFromGameSpace();
    }

    @Override
    public void setIsFromGameSpace(int fromGameSpace) {
        mBase.setIsFromGameSpace(fromGameSpace);
    }

    @Override
    public int getIsForFreeForm() {
        return mBase.getIsForFreeForm();
    }

    @Override
    public void setIsForFreeForm(int forFreeForm) {
        mBase.setIsForFreeForm(forFreeForm);
    }

    @Override
    public int getPairLaunchWindowingMode() {
        return mBase.getPairLaunchWindowingMode();
    }

    @Override
    public void setPairLaunchWindowingMode(int mode) {
        mBase.setPairLaunchWindowingMode(mode);
    }

    @Override
    public int getStartFromOcar() {
        return mBase.getStartFromOcar();
    }

    @Override
    public void setStartFromOcar(int startFromOcar) {
        mBase.setStartFromOcar(startFromOcar);
    }

    @Override
    public int getLaunchStackId() {
        return mLaunchStackId;
    }

    @Override
    public void setLaunchStackId(int launchStackId) {
        mLaunchStackId = launchStackId;
    }

    @Override
    public int getRealCallingUid() {
        return mRealCallingUid;
    }

    @Override
    public void setRealCallingUid(int realCallingUid) {
        mRealCallingUid = realCallingUid;
    }

    @Override
    public int getRealCallingPid() {
        return mRealCallingPid;
    }

    @Override
    public void setRealCallingPid(int realCallingPid) {
        mRealCallingPid = realCallingPid;
    }

    @Override
    public int getGlobalDragTargetUserIdOrNot(int fallback) {
        return mGlobalDragTargetUserId != -1 ? mGlobalDragTargetUserId : fallback;
    }

    @Override
    public void setGlobalDragTargetUserId(int globalDragTargetUserId) {
        mGlobalDragTargetUserId = globalDragTargetUserId;
    }

    @Override
    public int getGlobalDragTargetTaskIdOrNot(int fallback) {
        return mGlobalDragTargetTaskId > 0 ? mGlobalDragTargetTaskId : fallback;
    }

    @Override
    public void setGlobalDragTargetTaskId(int globalDragTargetTaskId) {
        mGlobalDragTargetTaskId = globalDragTargetTaskId;
    }

    @Override
    public boolean getStartFromSafeController() {
        return mStartFromSafeController;
    }

    @Override
    public void setStartFromSafeController(boolean startFromSafeController) {
        mStartFromSafeController = startFromSafeController;
    }

    @Override
    public String getTopActivityCmp() {
        return mTopActivityCmp;
    }

    @Override
    public void setTopActivityCmp(String topActivityCmp) {
        mTopActivityCmp = topActivityCmp != null ? topActivityCmp : "";
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(getOplusUserId());
        out.writeInt(getIsFromGameSpace());
        out.writeInt(getIsForFreeForm());
        out.writeInt(getOplusFlags());
        out.writeInt(getCallingUid());
        out.writeInt(getStartFromOcar());
        out.writeInt(getPairLaunchWindowingMode());
        out.writeBoolean(mStartFromSafeController);
        out.writeInt(mRealCallingUid);
        out.writeInt(mRealCallingPid);
        out.writeInt(mGlobalDragTargetUserId);
        out.writeInt(mGlobalDragTargetTaskId);
        out.writeString(mTopActivityCmp);
    }

    @Override
    public void readFromParcel(Parcel in) {
        setOplusUserId(in.readInt());
        setIsFromGameSpace(in.readInt());
        setIsForFreeForm(in.readInt());
        setOplusFlags(in.readInt());
        setCallingUid(in.readInt());
        setStartFromOcar(in.readInt());
        setPairLaunchWindowingMode(in.readInt());
        mStartFromSafeController = in.readBoolean();
        mRealCallingUid = in.readInt();
        mRealCallingPid = in.readInt();
        mGlobalDragTargetUserId = in.readInt();
        mGlobalDragTargetTaskId = in.readInt();
        setTopActivityCmp(in.readString());
    }

    public static final Creator<OplusIntentExt> CREATOR = new Creator<>() {
        @Override
        public OplusIntentExt createFromParcel(Parcel in) {
            OplusIntentExt ext = new OplusBaseIntent().getOrCreateIntentExt();
            ext.readFromParcel(in);
            return ext;
        }

        @Override
        public OplusIntentExt[] newArray(int size) {
            return new OplusIntentExt[size];
        }
    };
}
