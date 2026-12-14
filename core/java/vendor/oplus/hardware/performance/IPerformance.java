package vendor.oplus.hardware.performance;

@android.annotation.Hide
public interface IPerformance extends android.os.IInterface {
    java.lang.String DESCRIPTOR = null;
    java.lang.String HASH = "ae5dbae1f1d35dcb2c795c46ea9d9950f813e739";
    int VERSION = 5;
    default int addAcmDirName(java.lang.String arg0, long arg1) {
        return 0;
    }
    default int addAcmNomediaDirName(java.lang.String arg0) {
        return 0;
    }
    default int addAcmPkgName(java.lang.String arg0, long arg1) {
        return 0;
    }
    default int addTaskTrackPid(int arg0, int arg1, boolean arg2) {
        return 0;
    }
    default void clearTaskTrackGroup(int arg0) {
    }
    default int delAcmDirName(java.lang.String arg0) {
        return 0;
    }
    default int delAcmNomediaDirName(java.lang.String arg0) {
        return 0;
    }
    default int delAcmPkgName(java.lang.String arg0) {
        return 0;
    }
    default int disableDamonReclaim() {
        return 0;
    }
    default int disableKmallocDebug() {
        return 0;
    }
    default int disableMultiThreadOptimize() {
        return 0;
    }
    default int disableProcessReclaim() {
        return 0;
    }
    default int disableTaskCpustats() {
        return 0;
    }
    default int disableTaskPlacementDecision() {
        return 0;
    }
    default int disableVmallocDebug() {
        return 0;
    }
    default int enableAudioPerf(java.lang.String arg0) {
        return 0;
    }
    default int enableDamonReclaim() {
        return 0;
    }
    default int enableKmallocDebug() {
        return 0;
    }
    default int enableMultiThreadOptimize() {
        return 0;
    }
    default int enableProcessReclaim() {
        return 0;
    }
    default int enableTaskCpustats() {
        return 0;
    }
    default int enableTaskPlacementDecision() {
        return 0;
    }
    default int enableVmallocDebug() {
        return 0;
    }
    default int existMemMonitor() {
        return 0;
    }
    default long getAcmDirFlag(java.lang.String arg0) {
        return 0L;
    }
    default int getAcmOpstat() {
        return 0;
    }
    default long getAcmPkgFlag(java.lang.String arg0) {
        return 0L;
    }
    default java.lang.String getClmMuxSwitch() {
        return null;
    }
    default java.lang.String getClmThreshold(int arg0) {
        return null;
    }
    default java.lang.String getDdrResidency() {
        return null;
    }
    default java.lang.String getDevinfoDDRInfo() {
        return null;
    }
    default java.lang.String getDevinfoUfsInfo() {
        return null;
    }
    default java.lang.String getDevinfoUfsVersionInfo() {
        return null;
    }
    default java.lang.String getExt4FragScore(java.lang.String arg0) {
        return null;
    }
    default java.lang.String getExt4FreefragInfo(java.lang.String arg0) {
        return null;
    }
    default java.lang.String getF2fsMovedBlks() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIAllocWait() {
        return null;
    }
    default java.lang.String getHICpuInfo() {
        return null;
    }
    default java.lang.String getHICpuLoading() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIDState() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIEmcdrvIowait() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIFsyncWait() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIIonWait() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIIowait() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIIowaitHung() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIKswapdLoading() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHISchedLatency() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIScmCall() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcReqHal getHIUfsFeature() {
        return null;
    }
    default java.lang.String getInterfaceHash() {
        return null;
    }
    default int getInterfaceVersion() {
        return 0;
    }
    default int getKernelVersion() {
        return 0;
    }
    default java.lang.String getKmallocDebug() {
        return null;
    }
    default java.lang.String getKmallocOrigin() {
        return null;
    }
    default java.lang.String getKmallocUsed() {
        return null;
    }
    default java.lang.String getMemMonitor() {
        return null;
    }
    default int getOswapVersion() {
        return 0;
    }
    default java.lang.String getUfsSignalRecordUpload() {
        return null;
    }
    default int getUfsplusHpbStatus() {
        return 0;
    }
    default int getUfsplusTwStatus() {
        return 0;
    }
    default java.lang.String getVmallocDebug() {
        return null;
    }
    default java.lang.String getVmallocHashCal() {
        return null;
    }
    default java.lang.String getVmallocUsed() {
        return null;
    }
    default vendor.oplus.hardware.performance.TaskWakeInfo getWakeThreadsAffinityOrdered(java.lang.String arg0, int arg1) {
        return null;
    }
    default java.lang.String getallocwait() {
        return null;
    }
    default java.lang.String getdstate() {
        return null;
    }
    default java.lang.String getfsyncwait() {
        return null;
    }
    default java.lang.String getionwait() {
        return null;
    }
    default java.lang.String getiowait() {
        return null;
    }
    default java.lang.String getschedlatency() {
        return null;
    }
    default java.lang.String hybridswap_memcg_para_read(int arg0, java.lang.String arg1) {
        return null;
    }
    default int hybridswap_memcg_para_write(int arg0, java.lang.String arg1, java.lang.String arg2) {
        return 0;
    }
    default java.lang.String hybridswap_zram_para_read(int arg0) {
        return null;
    }
    default int hybridswap_zram_para_write(int arg0, java.lang.String arg1) {
        return 0;
    }
    default boolean isJankTaskTrackEnable() {
        return false;
    }
    default int perProcessMemReadahead(int arg0, int arg1, int arg2) {
        return 0;
    }
    default int perProcessMemReclaim(int arg0, int arg1, int arg2) {
        return 0;
    }
    default java.lang.String readCallStack() {
        return null;
    }
    default java.lang.String readClmEnable() {
        return null;
    }
    default java.lang.String readClmHighLoadAll() {
        return null;
    }
    default java.lang.String readClmHighLoadGrp() {
        return null;
    }
    default java.lang.String readClmLowLoadGrp() {
        return null;
    }
    default java.lang.String readCpuTaskstats() {
        return null;
    }
    default java.lang.String readDBacktrace() {
        return null;
    }
    default java.lang.String readDConvert() {
        return null;
    }
    default java.lang.String readFgFreqsThreshold() {
        return null;
    }
    default java.lang.String readIOBacktrace() {
        return null;
    }
    default java.lang.String readIomonitorInfo(java.lang.String arg0) {
        return null;
    }
    default java.lang.String readJankCpuIndicator() {
        return null;
    }
    default java.lang.String readJankCpuInfo() {
        return null;
    }
    default java.lang.String readJankCpuInfoSig() {
        return null;
    }
    default java.lang.String readJankCpuLoad() {
        return null;
    }
    default java.lang.String readJankCpuLoad32() {
        return null;
    }
    default java.lang.String readJankCpuLoad32Scale() {
        return null;
    }
    default java.lang.String readJankTaskTrack() {
        return null;
    }
    default java.lang.String readJankTaskTrackByPid(int arg0) {
        return null;
    }
    default java.lang.String readJankVersion() {
        return null;
    }
    default java.lang.String readKmallocDebugCreate() {
        return null;
    }
    default java.lang.String readLimitTable() {
        return null;
    }
    default java.lang.String readMMParameters(int arg0) {
        return null;
    }
    default java.lang.String readMemleakDetectThread() {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcMemStatRet readMemoryByPids(int[] arg0, int arg1) {
        return null;
    }
    default vendor.oplus.hardware.performance.ProcMemStatRet readMemoryByUids(int[] arg0, int arg1) {
        return null;
    }
    default java.lang.String readNandswapProc(java.lang.String arg0) {
        return null;
    }
    default java.lang.String readNormalizeRealTime() {
        return null;
    }
    default java.lang.String readNormalizeRunningTime() {
        return null;
    }
    default java.lang.String readOplusReserve3(int arg0, int arg1) {
        return null;
    }
    default vendor.oplus.hardware.performance.OsvelteVersionRet readOsvelteVersion() {
        return null;
    }
    default java.lang.String readPidsSet() {
        return null;
    }
    default java.lang.String readRealTime() {
        return null;
    }
    default java.lang.String readRunningTime() {
        return null;
    }
    default java.lang.String readSchedInfoThreshold() {
        return null;
    }
    default java.lang.String readSgeFreqInfo() {
        return null;
    }
    default java.lang.String readSgeInfo() {
        return null;
    }
    default java.lang.String readStorageFeature(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        return null;
    }
    default java.lang.String readTargetProcess(java.lang.String arg0) {
        return null;
    }
    default java.lang.String readTaskCpustatsEnable() {
        return null;
    }
    default java.lang.String readTaskSchedInfo() {
        return null;
    }
    default java.lang.String readTidsSet() {
        return null;
    }
    default java.lang.String readTmemoryDirtypages() {
        return null;
    }
    default java.lang.String readTmemoryErrorStat() {
        return null;
    }
    default java.lang.String readTmemoryIoLatency() {
        return null;
    }
    default java.lang.String readTmemorySysdirtypages() {
        return null;
    }
    default java.lang.String readUxTaskTrack(int arg0, int arg1) {
        return null;
    }
    default java.lang.String readVaFeature() {
        return null;
    }
    default java.lang.String readVersion() {
        return null;
    }
    default void removeTaskTrackPid(int arg0, int arg1) {
    }
    default int searchAcmNomediaDirName(java.lang.String arg0) {
        return 0;
    }
    default int setAcmOpstat(int arg0) {
        return 0;
    }
    default void setClmMuxSwitch(java.lang.String arg0) {
    }
    default void setClmThreshold(java.lang.String arg0, int arg1) {
    }
    default int setDamonReclaimColdTime(int arg0) {
        return 0;
    }
    default int setDamonReclaimMonitoring(int arg0, int arg1) {
        return 0;
    }
    default int setDamonReclaimQuota(int arg0, int arg1, int arg2) {
        return 0;
    }
    default int setDamonReclaimWmarks(int arg0, int arg1, int arg2, int arg3) {
        return 0;
    }
    default void setExtSchedProp(java.lang.String arg0, java.lang.String arg1) {
    }
    default void setFgUids(java.lang.String arg0) {
    }
    default void setFrameRate(java.lang.String arg0) {
    }
    default int setFreqGoverner(java.lang.String arg0, int[] arg1) {
        return 0;
    }
    default void setImFlag(java.lang.String arg0, java.lang.String arg1) {
    }
    default int setProcessReclaim(java.lang.String arg0) {
        return 0;
    }
    default void setSchedAssistImptTask(java.lang.String arg0) {
    }
    default void setSchedAssistScene(java.lang.String arg0) {
    }
    default void setSlideboost(java.lang.String arg0) {
    }
    default int setTpdID(java.lang.String arg0) {
        return 0;
    }
    default int setTpdSerialParams(java.lang.String arg0) {
        return 0;
    }
    default int setWakeSeedThread(java.lang.String arg0, boolean arg1, boolean arg2) {
        return 0;
    }
    default void writeClmEnable(java.lang.String arg0) {
    }
    default void writeClmHighLoadAll(java.lang.String arg0) {
    }
    default void writeClmHighLoadGrp(java.lang.String arg0) {
    }
    default void writeClmLowLoadGrp(java.lang.String arg0) {
    }
    default void writeDBacktrace(java.lang.String arg0) {
    }
    default void writeFgFreqsThreshold(java.lang.String arg0) {
    }
    default int writeHoraeQmi(java.lang.String arg0) {
        return 0;
    }
    default void writeIOBacktrace(java.lang.String arg0) {
    }
    default void writeJankTaskTrackEnable(boolean arg0) {
    }
    default int writeKmallocDebugCreate(int arg0) {
        return 0;
    }
    default int writeKmallocDebugCreateWithType(java.lang.String arg0) {
        return 0;
    }
    default int writeMMParameters(int arg0, java.lang.String arg1) {
        return 0;
    }
    default int writeMemMonitor(java.lang.String arg0) {
        return 0;
    }
    default int writeMemleakDetectThread(int arg0) {
        return 0;
    }
    default int writeMonitorStatus(java.lang.String arg0) {
        return 0;
    }
    default int writeNandswapProc(java.lang.String arg0, java.lang.String arg1) {
        return 0;
    }
    default int writeOplusReserve3(int arg0, int arg1, java.lang.String arg2) {
        return 0;
    }
    default void writePidsSet(java.lang.String arg0) {
    }
    default void writeSchedInfoThreshold(java.lang.String arg0) {
    }
    default int writeStorageFeature(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        return 0;
    }
    default void writeTaskSchedInfo(java.lang.String arg0) {
    }
    default void writeTidsSet(java.lang.String arg0) {
    }
    default int writeTmemoryCapacity(int arg0) {
        return 0;
    }
    default int writeTmemoryFlushBusy(int arg0) {
        return 0;
    }
    default int writeTmemoryFlushIdle(int arg0) {
        return 0;
    }
    default int writeTmemoryHighWaterRatio(int arg0) {
        return 0;
    }
    default int writeTmemoryMemory(java.lang.String arg0) {
        return 0;
    }
    default int writeTmemorySwitch(int arg0) {
        return 0;
    }
    default int writeUxState(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        return 0;
    }
    default int writeVaFeature(int arg0) {
        return 0;
    }
    public static abstract class Stub extends android.os.Binder implements vendor.oplus.hardware.performance.IPerformance {
        static final int TRANSACTION_addAcmDirName = 1;
        static final int TRANSACTION_addAcmNomediaDirName = 2;
        static final int TRANSACTION_addAcmPkgName = 3;
        static final int TRANSACTION_addTaskTrackPid = 4;
        static final int TRANSACTION_clearTaskTrackGroup = 5;
        static final int TRANSACTION_delAcmDirName = 6;
        static final int TRANSACTION_delAcmNomediaDirName = 7;
        static final int TRANSACTION_delAcmPkgName = 8;
        static final int TRANSACTION_disableDamonReclaim = 9;
        static final int TRANSACTION_disableKmallocDebug = 10;
        static final int TRANSACTION_disableMultiThreadOptimize = 11;
        static final int TRANSACTION_disableProcessReclaim = 12;
        static final int TRANSACTION_disableTaskCpustats = 13;
        static final int TRANSACTION_disableTaskPlacementDecision = 14;
        static final int TRANSACTION_disableVmallocDebug = 15;
        static final int TRANSACTION_enableAudioPerf = 155;
        static final int TRANSACTION_enableDamonReclaim = 16;
        static final int TRANSACTION_enableKmallocDebug = 17;
        static final int TRANSACTION_enableMultiThreadOptimize = 18;
        static final int TRANSACTION_enableProcessReclaim = 19;
        static final int TRANSACTION_enableTaskCpustats = 20;
        static final int TRANSACTION_enableTaskPlacementDecision = 21;
        static final int TRANSACTION_enableVmallocDebug = 22;
        static final int TRANSACTION_existMemMonitor = 23;
        static final int TRANSACTION_getAcmDirFlag = 24;
        static final int TRANSACTION_getAcmOpstat = 25;
        static final int TRANSACTION_getAcmPkgFlag = 26;
        static final int TRANSACTION_getClmMuxSwitch = 167;
        static final int TRANSACTION_getClmThreshold = 166;
        static final int TRANSACTION_getDdrResidency = 27;
        static final int TRANSACTION_getDevinfoDDRInfo = 29;
        static final int TRANSACTION_getDevinfoUfsInfo = 28;
        static final int TRANSACTION_getDevinfoUfsVersionInfo = 30;
        static final int TRANSACTION_getExt4FragScore = 31;
        static final int TRANSACTION_getExt4FreefragInfo = 32;
        static final int TRANSACTION_getF2fsMovedBlks = 33;
        static final int TRANSACTION_getHIAllocWait = 34;
        static final int TRANSACTION_getHICpuInfo = 35;
        static final int TRANSACTION_getHICpuLoading = 36;
        static final int TRANSACTION_getHIDState = 37;
        static final int TRANSACTION_getHIEmcdrvIowait = 38;
        static final int TRANSACTION_getHIFsyncWait = 39;
        static final int TRANSACTION_getHIIonWait = 40;
        static final int TRANSACTION_getHIIowait = 41;
        static final int TRANSACTION_getHIIowaitHung = 42;
        static final int TRANSACTION_getHIKswapdLoading = 43;
        static final int TRANSACTION_getHISchedLatency = 44;
        static final int TRANSACTION_getHIScmCall = 45;
        static final int TRANSACTION_getHIUfsFeature = 46;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_getKernelVersion = 47;
        static final int TRANSACTION_getKmallocDebug = 48;
        static final int TRANSACTION_getKmallocOrigin = 49;
        static final int TRANSACTION_getKmallocUsed = 50;
        static final int TRANSACTION_getMemMonitor = 51;
        static final int TRANSACTION_getOswapVersion = 52;
        static final int TRANSACTION_getUfsSignalRecordUpload = 53;
        static final int TRANSACTION_getUfsplusHpbStatus = 54;
        static final int TRANSACTION_getUfsplusTwStatus = 55;
        static final int TRANSACTION_getVmallocDebug = 56;
        static final int TRANSACTION_getVmallocHashCal = 57;
        static final int TRANSACTION_getVmallocUsed = 58;
        static final int TRANSACTION_getWakeThreadsAffinityOrdered = 171;
        static final int TRANSACTION_getallocwait = 59;
        static final int TRANSACTION_getdstate = 60;
        static final int TRANSACTION_getfsyncwait = 61;
        static final int TRANSACTION_getionwait = 62;
        static final int TRANSACTION_getiowait = 63;
        static final int TRANSACTION_getschedlatency = 64;
        static final int TRANSACTION_hybridswap_memcg_para_read = 65;
        static final int TRANSACTION_hybridswap_memcg_para_write = 66;
        static final int TRANSACTION_hybridswap_zram_para_read = 67;
        static final int TRANSACTION_hybridswap_zram_para_write = 68;
        static final int TRANSACTION_isJankTaskTrackEnable = 69;
        static final int TRANSACTION_perProcessMemReadahead = 70;
        static final int TRANSACTION_perProcessMemReclaim = 71;
        static final int TRANSACTION_readCallStack = 72;
        static final int TRANSACTION_readClmEnable = 73;
        static final int TRANSACTION_readClmHighLoadAll = 74;
        static final int TRANSACTION_readClmHighLoadGrp = 75;
        static final int TRANSACTION_readClmLowLoadGrp = 76;
        static final int TRANSACTION_readCpuTaskstats = 77;
        static final int TRANSACTION_readDBacktrace = 78;
        static final int TRANSACTION_readDConvert = 79;
        static final int TRANSACTION_readFgFreqsThreshold = 80;
        static final int TRANSACTION_readIOBacktrace = 81;
        static final int TRANSACTION_readIomonitorInfo = 82;
        static final int TRANSACTION_readJankCpuIndicator = 83;
        static final int TRANSACTION_readJankCpuInfo = 84;
        static final int TRANSACTION_readJankCpuInfoSig = 85;
        static final int TRANSACTION_readJankCpuLoad = 86;
        static final int TRANSACTION_readJankCpuLoad32 = 87;
        static final int TRANSACTION_readJankCpuLoad32Scale = 88;
        static final int TRANSACTION_readJankTaskTrack = 89;
        static final int TRANSACTION_readJankTaskTrackByPid = 90;
        static final int TRANSACTION_readJankVersion = 91;
        static final int TRANSACTION_readKmallocDebugCreate = 92;
        static final int TRANSACTION_readLimitTable = 93;
        static final int TRANSACTION_readMMParameters = 173;
        static final int TRANSACTION_readMemleakDetectThread = 94;
        static final int TRANSACTION_readMemoryByPids = 95;
        static final int TRANSACTION_readMemoryByUids = 96;
        static final int TRANSACTION_readNandswapProc = 97;
        static final int TRANSACTION_readNormalizeRealTime = 98;
        static final int TRANSACTION_readNormalizeRunningTime = 99;
        static final int TRANSACTION_readOplusReserve3 = 100;
        static final int TRANSACTION_readOsvelteVersion = 101;
        static final int TRANSACTION_readPidsSet = 102;
        static final int TRANSACTION_readRealTime = 103;
        static final int TRANSACTION_readRunningTime = 104;
        static final int TRANSACTION_readSchedInfoThreshold = 105;
        static final int TRANSACTION_readSgeFreqInfo = 106;
        static final int TRANSACTION_readSgeInfo = 107;
        static final int TRANSACTION_readStorageFeature = 108;
        static final int TRANSACTION_readTargetProcess = 109;
        static final int TRANSACTION_readTaskCpustatsEnable = 110;
        static final int TRANSACTION_readTaskSchedInfo = 111;
        static final int TRANSACTION_readTidsSet = 112;
        static final int TRANSACTION_readTmemoryDirtypages = 163;
        static final int TRANSACTION_readTmemoryErrorStat = 164;
        static final int TRANSACTION_readTmemoryIoLatency = 165;
        static final int TRANSACTION_readTmemorySysdirtypages = 162;
        static final int TRANSACTION_readUxTaskTrack = 113;
        static final int TRANSACTION_readVaFeature = 114;
        static final int TRANSACTION_readVersion = 115;
        static final int TRANSACTION_removeTaskTrackPid = 116;
        static final int TRANSACTION_searchAcmNomediaDirName = 117;
        static final int TRANSACTION_setAcmOpstat = 118;
        static final int TRANSACTION_setClmMuxSwitch = 169;
        static final int TRANSACTION_setClmThreshold = 168;
        static final int TRANSACTION_setDamonReclaimColdTime = 119;
        static final int TRANSACTION_setDamonReclaimMonitoring = 120;
        static final int TRANSACTION_setDamonReclaimQuota = 121;
        static final int TRANSACTION_setDamonReclaimWmarks = 122;
        static final int TRANSACTION_setExtSchedProp = 172;
        static final int TRANSACTION_setFgUids = 123;
        static final int TRANSACTION_setFrameRate = 124;
        static final int TRANSACTION_setFreqGoverner = 154;
        static final int TRANSACTION_setImFlag = 125;
        static final int TRANSACTION_setProcessReclaim = 126;
        static final int TRANSACTION_setSchedAssistImptTask = 127;
        static final int TRANSACTION_setSchedAssistScene = 128;
        static final int TRANSACTION_setSlideboost = 129;
        static final int TRANSACTION_setTpdID = 130;
        static final int TRANSACTION_setTpdSerialParams = 131;
        static final int TRANSACTION_setWakeSeedThread = 170;
        static final int TRANSACTION_writeClmEnable = 132;
        static final int TRANSACTION_writeClmHighLoadAll = 133;
        static final int TRANSACTION_writeClmHighLoadGrp = 134;
        static final int TRANSACTION_writeClmLowLoadGrp = 135;
        static final int TRANSACTION_writeDBacktrace = 136;
        static final int TRANSACTION_writeFgFreqsThreshold = 137;
        static final int TRANSACTION_writeHoraeQmi = 175;
        static final int TRANSACTION_writeIOBacktrace = 138;
        static final int TRANSACTION_writeJankTaskTrackEnable = 139;
        static final int TRANSACTION_writeKmallocDebugCreate = 140;
        static final int TRANSACTION_writeKmallocDebugCreateWithType = 141;
        static final int TRANSACTION_writeMMParameters = 174;
        static final int TRANSACTION_writeMemMonitor = 142;
        static final int TRANSACTION_writeMemleakDetectThread = 143;
        static final int TRANSACTION_writeMonitorStatus = 144;
        static final int TRANSACTION_writeNandswapProc = 145;
        static final int TRANSACTION_writeOplusReserve3 = 146;
        static final int TRANSACTION_writePidsSet = 147;
        static final int TRANSACTION_writeSchedInfoThreshold = 148;
        static final int TRANSACTION_writeStorageFeature = 149;
        static final int TRANSACTION_writeTaskSchedInfo = 150;
        static final int TRANSACTION_writeTidsSet = 151;
        static final int TRANSACTION_writeTmemoryCapacity = 160;
        static final int TRANSACTION_writeTmemoryFlushBusy = 158;
        static final int TRANSACTION_writeTmemoryFlushIdle = 159;
        static final int TRANSACTION_writeTmemoryHighWaterRatio = 161;
        static final int TRANSACTION_writeTmemoryMemory = 156;
        static final int TRANSACTION_writeTmemorySwitch = 157;
        static final int TRANSACTION_writeUxState = 152;
        static final int TRANSACTION_writeVaFeature = 153;
        public Stub() {
        }
        public static vendor.oplus.hardware.performance.IPerformance asInterface(android.os.IBinder arg0) {
            return null;
        }
        public android.os.IBinder asBinder() {
            return this;
        }
        public boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
            return false;
        }
    }
}
