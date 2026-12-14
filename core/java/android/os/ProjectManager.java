package android.os;

@android.annotation.Hide
public class ProjectManager {
    public static final int PMIC_ID_MAX = 7;
    public static final int PMIC_ID_MIN = 0;
    private static final java.lang.String TAG = "ProjectManager";
    public static final int THEIA_NODE_ID_BLACK_SWITCH = 3;
    public static final int THEIA_NODE_ID_BRIGHT_SWITCH = 4;
    public static final int THEIA_NODE_ID_MONITOR_PARAM = 1;
    public static final int THEIA_NODE_ID_POWERKEY_REPORT = 2;
    private static vendor.oplus.hardware.stability.oplus_project.IOplusProject sProjectService = null;
    public ProjectManager() {
    }
    public static int getEngVersion() {
        return 0;
    }
    public static int getFtmMode() {
        return 0;
    }
    public static java.lang.String getHungtask() {
        return null;
    }
    public static java.lang.String getOcpReason() {
        return null;
    }
    public static int getOperatorName() {
        return 0;
    }
    public static int getPcbVersion() {
        return 0;
    }
    public static java.util.Map getPmicStatus() {
        return null;
    }
    public static java.util.Map getPmicStatusforMTK() {
        return null;
    }
    public static java.util.Map getPmicStatusforUNISOC() {
        return null;
    }
    public static java.lang.String getPoffReason() {
        return null;
    }
    public static java.lang.String getPonReason() {
        return null;
    }
    public static int getProject() {
        return 0;
    }
    private static vendor.oplus.hardware.stability.oplus_project.IOplusProject getProjectService() {
        return null;
    }
    public static int getRFType() {
        return 0;
    }
    public static java.lang.String readTheiaNode(int arg0) {
        return null;
    }
    public static boolean setOpBoot(java.lang.String arg0) {
        return false;
    }
    public static boolean setShutdownDetect(java.lang.String arg0) {
        return false;
    }
    public static boolean writeTheiaNode(int arg0, java.lang.String arg1) {
        return false;
    }
}
