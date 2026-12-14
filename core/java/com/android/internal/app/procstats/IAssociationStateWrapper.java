package com.android.internal.app.procstats;

@android.annotation.Hide
public interface IAssociationStateWrapper {
    default com.android.internal.app.procstats.IAssociationStateExt getExtImpl() {
        return null;
    }
}
