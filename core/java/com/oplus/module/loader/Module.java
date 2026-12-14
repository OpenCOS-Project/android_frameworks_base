package com.oplus.module.loader;

@android.annotation.Hide
public enum Module {
    AUTOLAYOUT("AUTOLAYOUT", 0, "", "", new java.lang.String[0]), MODULE_CRYPTO("MODULE_CRYPTO", 1, "", "", new java.lang.String[0]), MODULE_SERVICES("MODULE_SERVICES", 2, "", "", new java.lang.String[0]), NETWORK_SERVICES("NETWORK_SERVICES", 3, "", "", new java.lang.String[0]), TEST_BASE("TEST_BASE", 4, "", "", new java.lang.String[0]);
    public java.lang.String mJarName;
    public java.lang.String mModuleName;
    public java.util.List mRegistrys;
    private Module(java.lang.String arg0, int arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String[] arg4) {
    }
}
