package com.android.internal.telephony.uicc;

import com.android.internal.telephony.common.IOplusCommonFeature;

@android.annotation.Hide
public interface IOplusSIMRecords extends IOplusCommonFeature {
    IOplusSIMRecords DEFAULT = new IOplusSIMRecords() {};

    default void getPreferedOperatorList(android.os.Message arg0) {
    }

    default void setPOLEntry(String arg0, int arg1, int arg2, android.os.Message arg3) {
    }
}
