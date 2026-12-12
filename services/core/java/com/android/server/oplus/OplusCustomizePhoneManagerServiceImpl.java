package com.android.server.oplus;

public class OplusCustomizePhoneManagerServiceImpl extends android.os.customize.IOplusCustomizePhoneManagerService.Stub {
    @Override
    public void addPreciseCallStateChangedCallback(android.os.customize.IOplusPreciseCallStateChangedInnerCallback arg0) {
    }

    @Override
    public void answerRingingCall() {
    }

    @Override
    public void endCall(android.content.ComponentName arg0) {
    }

    @Override
    public int getDefaultVoiceCard(android.content.ComponentName arg0) {
        return 0;
    }

    @Override
    public boolean getPropSetNonEmergencyCallDisabled() {
        return false;
    }

    @Override
    public int getSlot1SmsLimitation(android.content.ComponentName arg0, boolean arg1) {
        return 0;
    }

    @Override
    public java.lang.String getSlot1SmsReceiveDisabled() {
        return null;
    }

    @Override
    public java.lang.String getSlot1SmsSendDisabled() {
        return null;
    }

    @Override
    public int getSlot2SmsLimitation(android.content.ComponentName arg0, boolean arg1) {
        return 0;
    }

    @Override
    public java.lang.String getSlot2SmsReceiveDisabled() {
        return null;
    }

    @Override
    public java.lang.String getSlot2SmsSendDisabled() {
        return null;
    }

    @Override
    public boolean isCallForwardSettingDisabled() {
        return false;
    }

    @Override
    public boolean isEnablePhoneCallLimit(boolean arg0) {
        return false;
    }

    @Override
    public boolean isInComingThirdCallDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isRoamingCallDisabled(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isSlotDisabled(android.content.ComponentName arg0, int arg1) {
        return false;
    }

    @Override
    public boolean isSlotTwoDisabled() {
        return false;
    }

    @Override
    public boolean propEnablePhoneCallLimit(boolean arg0, boolean arg1) {
        return false;
    }

    @Override
    public int propGetPhoneCallLimitation(boolean arg0) {
        return 0;
    }

    @Override
    public long propGetSms1LimitationTime(boolean arg0) {
        return 0L;
    }

    @Override
    public long propGetSms2LimitationTime(boolean arg0) {
        return 0L;
    }

    @Override
    public boolean propRemoveCallLimitation(boolean arg0) {
        return false;
    }

    @Override
    public boolean propSetCallForwardSettingDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean propSetCallLimitTime(boolean arg0, int arg1) {
        return false;
    }

    @Override
    public boolean propSetNonEmergencyCallDisabled(boolean arg0) {
        return false;
    }

    @Override
    public boolean propSetPhoneCallLimitation(boolean arg0, int arg1) {
        return false;
    }

    @Override
    public void removePreciseCallStateChangedCallback(android.os.customize.IOplusPreciseCallStateChangedInnerCallback arg0) {
    }

    @Override
    public void removeSlot1SmsLimitation(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void removeSlot2SmsLimitation(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void removeSmsLimitation(android.content.ComponentName arg0) {
    }

    @Override
    public android.os.Bundle setDefaultVoiceCard(android.content.ComponentName arg0, int arg1) {
        return new android.os.Bundle();
    }

    @Override
    public boolean setIncomingThirdCallDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setRoamingCallDisabled(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public void setSlot1SmsLimitation(android.content.ComponentName arg0, int arg1) {
    }

    @Override
    public void setSlot1SmsReceiveDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setSlot1SmsSendDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setSlot2SmsLimitation(android.content.ComponentName arg0, int arg1) {
    }

    @Override
    public void setSlot2SmsReceiveDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setSlot2SmsSendDisabled(android.content.ComponentName arg0, boolean arg1) {
    }

    @Override
    public void setSlotDisabled(android.content.ComponentName arg0, int arg1, boolean arg2) {
    }

    @Override
    public boolean setSlotOneSmsLimitation(android.content.ComponentName arg0, boolean arg1, int arg2, int arg3) {
        return false;
    }

    @Override
    public void setSlotTwoDisabled(boolean arg0) {
    }

    @Override
    public boolean setSlotTwoSmsLimitation(android.content.ComponentName arg0, boolean arg1, int arg2, int arg3) {
        return false;
    }

    @Override
    public boolean setVoiceIncomingDisabledforSlot1(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setVoiceIncomingDisabledforSlot2(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setVoiceOutgoingDisabledforSlot1(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean setVoiceOutgoingDisabledforSlot2(android.content.ComponentName arg0, boolean arg1) {
        return false;
    }

    @Override
    public int showSlot1SmsTimes(boolean arg0) {
        return 0;
    }

    @Override
    public int showSlot2SmsTimes(boolean arg0) {
        return 0;
    }

    @Override
    public void storeSlot1SmsTimes(java.lang.String arg0, boolean arg1) {
    }

    @Override
    public void storeSlot2SmsTimes(java.lang.String arg0, boolean arg1) {
    }
}
