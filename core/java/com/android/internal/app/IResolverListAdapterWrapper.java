package com.android.internal.app;

@android.annotation.Hide
public interface IResolverListAdapterWrapper {
    default com.android.internal.app.IResolverListAdapterExt getResolverListAdapterExt() {
        return null;
    }
}
