package com.android.internal.telephony.gsm;

@android.annotation.Hide
public interface IGsmSmsMessageExt {
    default java.lang.String getUserDataOem8bit(byte[] arg0, byte[] arg1, int arg2, int arg3) {
        return null;
    }
    default java.lang.Boolean isAmlDataMessage(byte[] arg0) {
        return null;
    }
    default boolean isEnable8BitMtSms() {
        return false;
    }
    default com.android.internal.telephony.gsm.SmsMessage.SubmitPdu oemGetSubmitPdu(java.io.ByteArrayOutputStream arg0, com.android.internal.telephony.gsm.SmsMessage.SubmitPdu arg1, byte[] arg2) {
        return null;
    }
}
