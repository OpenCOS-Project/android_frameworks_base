package com.oplus.nec;

@android.annotation.Hide
public interface IOplusNecManager extends android.common.IOplusCommonFeature {
    com.oplus.nec.IOplusNecManager DEFAULT = null;
    java.lang.String NAME = "IOplusNecManager";
    default void broadcastCallError(int arg0, int arg1, int arg2, int arg3, java.lang.String arg4, boolean arg5, boolean arg6) {
    }
    default void broadcastCdmaResetActiveTimer(int arg0, int arg1) {
    }
    default void broadcastDataCallInternetProtocolType(int arg0, int arg1) {
    }
    default void broadcastDataConnect(int arg0, java.lang.String arg1) {
    }
    default void broadcastDataConnectResult(int arg0, java.lang.String arg1, boolean arg2) {
    }
    default void broadcastDataDisconnect(int arg0, java.lang.String arg1) {
    }
    default void broadcastDataDisconnectComplete(int arg0, java.lang.String arg1) {
    }
    default void broadcastDataEnabledChanged(int arg0, boolean arg1) {
    }
    default void broadcastDispatchedMoSmsId(int arg0, int arg1, java.lang.String arg2, int arg3, int arg4, int arg5, java.lang.String arg6) {
    }
    default void broadcastDispatchedSmsId(int arg0, int arg1, long arg2, boolean arg3, boolean arg4, java.lang.String arg5) {
    }
    default void broadcastGameLargeDelayError(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastHangUpDelayTimer(int arg0, long arg1, int arg2) {
    }
    default void broadcastImsNetworkStateChanged(int arg0, int arg1, java.lang.String arg2, int arg3, int arg4) {
    }
    default void broadcastImsRegisterState(int arg0, boolean arg1) {
    }
    default void broadcastLimitState(int arg0, boolean arg1) {
    }
    default void broadcastLostConnectionReason(int arg0, int arg1, int arg2) {
    }
    default void broadcastNecEvent(int arg0, int arg1, android.os.Bundle arg2) {
    }
    default void broadcastNoDataFlowError(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastNoDataFlowRecoveryError(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastNoDataIconError(int arg0, int arg1, int arg2, java.lang.String arg3) {
    }
    default void broadcastOnlineMeeting(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastPreciseCallStateChanged(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
    }
    default void broadcastPreferredNetworkMode(int arg0, int arg1) {
    }
    default void broadcastRegInfoChanged(int arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void broadcastServiceStateChanged(boolean arg0, int arg1) {
    }
    default void broadcastSlowDataFlowError(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastSlowDataFlowRecovery(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastSrvccStateChanged(int arg0, int arg1) {
    }
    default void broadcastVolteCallKeylog(int arg0, int arg1, java.lang.String arg2) {
    }
    default void broadcastVolteVopsOrSettingChanged(int arg0, int arg1, boolean arg2) {
    }
    default android.common.IOplusCommonFeature getDefault() {
        return null;
    }
    default android.common.OplusFeatureList.OplusIndex index() {
        return null;
    }
    default void notifyNwDiagnoseInitComplete() {
    }
}
