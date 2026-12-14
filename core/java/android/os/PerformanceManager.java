package android.os;

@android.annotation.Hide
public class PerformanceManager {
    public static final int PROC_MS_32BIT = 16;
    public static final int PROC_MS_ALL_MEMINFO = 141311;
    public static final int PROC_MS_ANON = 128;
    public static final int PROC_MS_ASHMEM = 4096;
    public static final int PROC_MS_COMM = 32;
    public static final int PROC_MS_COMMON = 2047;
    public static final int PROC_MS_DMABUF = 8192;
    public static final int PROC_MS_FILE = 256;
    public static final int PROC_MS_GPU = 131072;
    public static final int PROC_MS_INFO = 63;
    public static final int PROC_MS_JAVAHEAP = 65536;
    public static final int PROC_MS_MM = 1984;
    public static final int PROC_MS_NATIVEHEAP = 32768;
    public static final int PROC_MS_NR_FDS = 2048;
    public static final int PROC_MS_OOM_SCORE_ADJ = 8;
    public static final int PROC_MS_PID = 2;
    public static final int PROC_MS_PPID = 4;
    public static final int PROC_MS_PSS = 16384;
    public static final int PROC_MS_SHMEM = 512;
    public static final int PROC_MS_SWAP = 1024;
    public static final int PROC_MS_UID = 1;
    public static final int PROC_MS_VSS = 64;
    private static final java.lang.String TAG = "PerformanceManager";
    private static vendor.oplus.hardware.performance.IPerformance sPerformanceService = null;
    public PerformanceManager() {
    }
    public static void addTaskTrackPid(int arg0, int arg1, boolean arg2) {
    }
    public static void clearTaskTrackGroup(int arg0) {
    }
    public static void disableDamonReclaim() {
    }
    public static void disableKmallocDebug() {
    }
    public static void disableMultiThreadOptimize() {
    }
    public static void disableProcessReclaim() {
    }
    public static int disableTaskCpustats() {
        return 0;
    }
    public static void disableTaskPlacementDecision() {
    }
    public static void disableVmallocDebug() {
    }
    public static int enableAudioPerf(java.lang.String arg0) {
        return 0;
    }
    public static void enableDamonReclaim() {
    }
    public static void enableKmallocDebug() {
    }
    public static void enableMultiThreadOptimize() {
    }
    public static void enableProcessReclaim() {
    }
    public static int enableTaskCpustats() {
        return 0;
    }
    public static void enableTaskPlacementDecision() {
    }
    public static void enableVmallocDebug() {
    }
    public static int existMemMonitor() {
        return 0;
    }
    public static java.lang.String getAllocwait() {
        return null;
    }
    public static java.lang.String getClmMuxSwitch() {
        return null;
    }
    public static java.lang.String getClmThreshold(int arg0) {
        return null;
    }
    public static java.lang.String getDdrResidency() {
        return null;
    }
    public static java.lang.String getDevinfoDDRInfo() {
        return null;
    }
    public static java.lang.String getDevinfoUfsInfo() {
        return null;
    }
    public static java.lang.String getDevinfoUfsVersionInfo() {
        return null;
    }
    public static java.lang.String getDstate() {
        return null;
    }
    public static java.lang.String getFsyncwait() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIAllocWait() {
        return null;
    }
    public static java.lang.String getHICpuInfo() {
        return null;
    }
    public static java.lang.String getHICpuLoading() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIDState() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIEmcdrvIowait() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIFsyncWait() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIIonWait() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIIowait() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIIowaitHung() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIKswapdLoading() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHISchedLatency() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIScmCall() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcReqHal getHIUfsFeature() {
        return null;
    }
    public static java.lang.String getIonwait() {
        return null;
    }
    public static java.lang.String getIowait() {
        return null;
    }
    public static int getKernelVersion() {
        return 0;
    }
    public static java.lang.String getKmallocOrigin() {
        return null;
    }
    public static java.lang.String getKmallocUsed() {
        return null;
    }
    public static java.lang.String getMemMonitor() {
        return null;
    }
    public static int getOswapVersion() {
        return 0;
    }
    private static vendor.oplus.hardware.performance.IPerformance getPerformanceService() {
        return null;
    }
    public static java.lang.String getSchedlatency() {
        return null;
    }
    public static java.lang.String getUfsSignalRecordUpload() {
        return null;
    }
    public static int getUfsplusHpbStatus() {
        return 0;
    }
    public static int getUfsplusTwStatus() {
        return 0;
    }
    public static java.lang.String getVmallocDebug() {
        return null;
    }
    public static java.lang.String getVmallocHashCal() {
        return null;
    }
    public static java.lang.String getVmallocUsed() {
        return null;
    }
    public static java.lang.String getallocwait() {
        return null;
    }
    public static java.lang.String hybridswapMemcgParaRead(int arg0, java.lang.String arg1) {
        return null;
    }
    public static int hybridswapMemcgParaWrite(int arg0, java.lang.String arg1, java.lang.String arg2) {
        return 0;
    }
    public static java.lang.String hybridswapZramParaRead(int arg0) {
        return null;
    }
    public static int hybridswapZramParaWrite(int arg0, java.lang.String arg1) {
        return 0;
    }
    public static boolean isJankTaskTrackEnable() {
        return false;
    }
    public static java.lang.String readCallStack() {
        return null;
    }
    public static java.lang.String readClmEnable() {
        return null;
    }
    public static java.lang.String readClmHighLoadAll() {
        return null;
    }
    public static java.lang.String readClmHighLoadGrp() {
        return null;
    }
    public static java.lang.String readClmLowLoadGrp() {
        return null;
    }
    public static java.lang.String readCpuTaskstats() {
        return null;
    }
    public static java.lang.String readDConvert() {
        return null;
    }
    public static java.lang.String readFgFreqsThreshold() {
        return null;
    }
    public static java.lang.String readIomonitorInfo(java.lang.String arg0) {
        return null;
    }
    public static java.lang.String readJankCpuIndicator() {
        return null;
    }
    public static java.lang.String readJankCpuInfo() {
        return null;
    }
    public static java.lang.String readJankCpuInfoSig() {
        return null;
    }
    public static java.lang.String readJankCpuLoad() {
        return null;
    }
    public static java.lang.String readJankCpuLoad32() {
        return null;
    }
    public static java.lang.String readJankCpuLoad32Scale() {
        return null;
    }
    public static java.lang.String readJankTaskTrack() {
        return null;
    }
    public static java.lang.String readJankTaskTrackByPid(int arg0) {
        return null;
    }
    public static java.lang.String readJankVersion() {
        return null;
    }
    public static java.lang.String readKmallocDebugCreate() {
        return null;
    }
    public static java.lang.String readMemleakDetectThread() {
        return null;
    }
    public static vendor.oplus.hardware.performance.ProcMemStatRet readMemoryByPids(int[] arg0, int arg1) {
        return null;
    }
    public static java.lang.String readNandswapProc(java.lang.String arg0) {
        return null;
    }
    public static java.lang.String readOplusReserve3(int arg0, int arg1) {
        return null;
    }
    public static vendor.oplus.hardware.performance.OsvelteVersionRet readOsvelteVersion() {
        return null;
    }
    public static java.lang.String readPidsSet() {
        return null;
    }
    public static java.lang.String readSchedInfoThreshold() {
        return null;
    }
    public static java.lang.String readSgeFreqInfo() {
        return null;
    }
    public static java.lang.String readSgeInfo() {
        return null;
    }
    public static java.lang.String readStorageFeature(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        return null;
    }
    public static java.lang.String readTaskSchedInfo() {
        return null;
    }
    public static java.lang.String readTmemoryDirtypages() {
        return null;
    }
    public static java.lang.String readTmemoryErrorStat() {
        return null;
    }
    public static java.lang.String readTmemoryIoLatency() {
        return null;
    }
    public static java.lang.String readTmemorySysdirtypages() {
        return null;
    }
    public static java.lang.String readUxTaskTrack(int arg0, int arg1) {
        return null;
    }
    public static java.lang.String readVaFeature() {
        return null;
    }
    public static void removeTaskTrackPid(int arg0, int arg1) {
    }
    public static void setClmMuxSwitch(java.lang.String arg0) {
    }
    public static void setClmThreshold(java.lang.String arg0, int arg1) {
    }
    public static void setDamonReclaimColdTime(int arg0) {
    }
    public static void setDamonReclaimMonitoring(int arg0, int arg1) {
    }
    public static void setDamonReclaimQuota(int arg0, int arg1, int arg2) {
    }
    public static void setDamonReclaimWmarks(int arg0, int arg1, int arg2, int arg3) {
    }
    public static void setExtSchedProp(int arg0, long arg1) {
    }
    public static void setFgUids(java.lang.String arg0) {
    }
    public static void setFrameRate(java.lang.String arg0) {
    }
    public static int setFreqGoverner(java.lang.String arg0, int[] arg1) {
        return 0;
    }
    public static void setImFlag(int arg0, int arg1) {
    }
    public static int setProcessReclaim(java.lang.String arg0) {
        return 0;
    }
    public static void setSchedAssistImptTask(java.lang.String arg0) {
    }
    public static void setSchedAssistScene(java.lang.String arg0) {
    }
    public static void setSlideboost(java.lang.String arg0) {
    }
    public static void setTpdID(java.lang.String arg0) {
    }
    public static void setTpdSerialParams(java.lang.String arg0) {
    }
    public static void writeClmEnable(java.lang.String arg0) {
    }
    public static void writeClmHighLoadAll(java.lang.String arg0) {
    }
    public static void writeClmHighLoadGrp(java.lang.String arg0) {
    }
    public static void writeClmLowLoadGrp(java.lang.String arg0) {
    }
    public static void writeFgFreqsThreshold(java.lang.String arg0) {
    }
    public static void writeJankTaskTrackEnable(boolean arg0) {
    }
    public static int writeKmallocDebugCreate(int arg0) {
        return 0;
    }
    public static int writeMemMonitor(java.lang.String arg0) {
        return 0;
    }
    public static int writeMemleakDetectThread(int arg0) {
        return 0;
    }
    public static int writeNandswapProc(java.lang.String arg0, java.lang.String arg1) {
        return 0;
    }
    public static int writeOplusReserve3(int arg0, int arg1, java.lang.String arg2) {
        return 0;
    }
    public static void writePidsSet(java.lang.String arg0) {
    }
    public static void writeSchedInfoThreshold(java.lang.String arg0) {
    }
    public static int writeStorageFeature(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        return 0;
    }
    public static void writeTaskSchedInfo(java.lang.String arg0) {
    }
    public static int writeTmemoryCapacity(int arg0) {
        return 0;
    }
    public static int writeTmemoryFlushBusy(int arg0) {
        return 0;
    }
    public static int writeTmemoryFlushIdle(int arg0) {
        return 0;
    }
    public static int writeTmemoryMemory(java.lang.String arg0) {
        return 0;
    }
    public static int writeTmemorySwitch(int arg0) {
        return 0;
    }
    public static int writeUxState(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        return 0;
    }
    public static int writeVaFeature(int arg0) {
        return 0;
    }
}
