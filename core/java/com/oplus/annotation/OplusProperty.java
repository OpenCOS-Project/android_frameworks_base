package com.oplus.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** @hide */
@Retention(RetentionPolicy.RUNTIME)
public @interface OplusProperty {
    OplusPropertyType value();

    enum OplusPropertyType {
        PERSIST_PROPERTY,
        RO_PROPERTY,
        SYS_PROPERTY
    }
}
