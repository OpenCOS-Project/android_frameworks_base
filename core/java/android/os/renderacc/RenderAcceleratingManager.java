package android.os.renderacc;

@android.annotation.Hide
public class RenderAcceleratingManager {
    private static final java.lang.String TAG = "RAManager";
    private android.content.Context mContext;
    private java.util.HashMap mDelegates;
    private android.os.renderacc.IRenderAcceleratingService mRenderAcceleratingService;
    public RenderAcceleratingManager(android.content.Context arg0, android.os.renderacc.IRenderAcceleratingService arg1) {
    }
    public void addStateListener(java.util.concurrent.ExecutorService arg0, android.os.renderacc.RenderAcceleratingStateListener arg1) {
    }
    public int getDeviceCapability() {
        return 0;
    }
    public java.lang.String getDeviceCommand(java.lang.String arg0) {
        return null;
    }
    public int getDeviceType() {
        return 0;
    }
    public int getDeviceWorkMode() {
        return 0;
    }
    public int isGameInPqEnhanceList(java.lang.String arg0) {
        return 0;
    }
    public int isSupportGameFrc() {
        return 0;
    }
    public int isSupportSuperResolution() {
        return 0;
    }
    public void removeStateListener(android.os.renderacc.RenderAcceleratingStateListener arg0) {
    }
    public int setDeviceBuffer(java.lang.String arg0, android.os.SharedMemory arg1) {
        return 0;
    }
    public void setDeviceCommand(java.lang.String arg0) {
    }
    public int setGameFps(int arg0) {
        return 0;
    }
    public void setPqEnhanceListMode(int arg0) {
    }
    public int turnOffGameFrc() {
        return 0;
    }
    public int turnOffSuperResolution() {
        return 0;
    }
    public int turnOnGameFrc(int arg0, int arg1) {
        return 0;
    }
    public int turnOnSuperResolution() {
        return 0;
    }
    public void updatePqEnhanceList(java.lang.String arg0, java.util.List arg1) {
    }
}
