package com.android.internal.os;

@android.annotation.Hide
public interface IZygoteConnectionExt {
    default void afterForkAndSpecializeInChild(com.android.internal.os.ZygoteArguments arg0, com.android.internal.os.IZygoteArgumentsExt arg1) {
    }
}
