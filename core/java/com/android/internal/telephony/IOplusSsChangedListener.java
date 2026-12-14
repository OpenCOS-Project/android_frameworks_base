package com.android.internal.telephony;

@android.annotation.Hide
public interface IOplusSsChangedListener {
    default void onServiceStateChanged(int arg0, android.telephony.ServiceState arg1, android.telephony.ServiceState arg2) {
    }
}
