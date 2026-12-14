package android.telephony;

@android.annotation.Hide
public interface ICarrierConfigManagerExt {
    java.lang.String KEY_CALL_PRESENTATION_MAPPING_STRING_ARRAY = "call_presentation_mapping_string_array";
    java.lang.String KEY_CARRIER_CUSTOMIZED_ESM_CONFIG = "carrier_oplus_esm_reject";
    java.lang.String KEY_CARRIER_CUSTOMIZED_NRICON_CONFIG = "carrier_customized_nricon_config";
    java.lang.String KEY_CARRIER_SA_BACKOFF = "carrier_sa_backoff";
    java.lang.String KEY_CARRIER_SHOW_IMS_CONFERENCE_LIST_WITHOUT_CEP_CONFIG = "carrier_show_ims_conference_list_without_cep_config";
    java.lang.String KEY_CARRIER_SUPPORT_BWP = "carrier_support_bwp";
    java.lang.String KEY_CARRIER_SUPPORT_NRCA = "carrier_support_nrca";
    java.lang.String KEY_CARRIER_VONR_BACKOFF = "carrier_vonr_backoff";
    java.lang.String KEY_CS_SMS_IN_CIWLAN_ONLY_MODE = "cs_sms_in_ciwlan_only_mode";
    java.lang.String KEY_DISABLE_SA_TIMER = "carrier_diasble_sa_timer";
    java.lang.String KEY_DISABLE_VONR_TIMER = "carrier_diasble_vonr_timer";
    java.lang.String KEY_DOMESTIC_ROAMING_ENABLED_ONLY_BY_MOBILE_DATA_SETTING = "mtk_domestic_roaming_enabled_only_by_mobile_data_setting";
    java.lang.String KEY_DOMESTIC_ROAMING_ENABLED_ONLY_BY_MOBILE_DATA_SETTING_CHECK_NW_PLMN = "mtk_domestic_roaming_enabled_only_by_mobile_data_setting_check_nw_plmn";
    java.lang.String KEY_DPM_FD_DELAY_IDLE_TIME = "dpmFdDelayIdleTime";
    java.lang.String KEY_DPM_FD_SCREEN_OFF_IDLE_TIME = "dpmFdmScreenOffIdleTime";
    java.lang.String KEY_DPM_FD_SCREEN_ON_IDLE_TIME = "dpmFdScreenOnIdleTime";
    java.lang.String KEY_DPM_FD_TETHERING_IDLE_TIME = "dpmFdTetheringIdleTime";
    java.lang.String KEY_ERLVT_MT_OFF = "config_oplus_erlvt_mt_off_bool";
    java.lang.String KEY_FORCE_BUILD_MMS_OVER_WIFI_APNS = "force_build_mms_over_wifi_apns";
    java.lang.String KEY_FR1_SIG_INT_ARRAY = "carrier_volte_fr1_int_array";
    java.lang.String KEY_FR1_SWITCH_BOOL = "carrier_volte_fr1_bool";
    java.lang.String KEY_HANDLE_EUISINFO_AFTER_ACTIVE = "carrier_config_handle_euisinfo_after_active_bool";
    java.lang.String KEY_INTL_ROAMING_ENABLED_ONLY_BY_ROAMING_DATA_SETTING = "mtk_intl_roaming_enabled_only_by_roaming_data_setting";
    java.lang.String KEY_SA_CALL_FAIL_THRESHOLD = "carrier_sa_call_fail_threshold";
    java.lang.String KEY_SUPPORT_1X_INCALL_MMI = "support_1x_incall_mmi";
    java.lang.String KEY_UNIQUE_SETTINGS_FOR_DOMESTIC_AND_INTL_ROAMING = "mtk_unique_settings_for_domestic_and_intl_roaming";
    java.lang.String KEY_VONR_CALL_FAIL_THRESHOLD = "carrier_vonr_call_fail_threshold";
    java.lang.String KEY_WFC_DISABLE_NRSA_CONFIG = "wfc_disable_nrsa_config";
    java.lang.String MTK_KEY_CARRIER_VOLTE_IOT_FIREWALL_BOOL = "mtk_volte_iot_firewall_enable_bool";
    java.lang.String MTK_KEY_DATA_FDN_SUPPORTED_BOOL = "mtk_data_fdn_supported_bool";
    java.lang.String MTK_KEY_HANDLE_DIALING_DATA_DURING_CALL_BOOL = "mtk_handle_dialing_data_during_call_bool";
    java.lang.String MTK_KEY_SKIP_DATA_STALL_APN_LIST_STRINGS = "mtk_skip_data_stall_apn_list_strings";
    java.lang.String MTK_KEY_SKIP_ROAMING_DATA_ON_IWLAN_APN_TYPES_INT_ARRAY = "mtk_skip_roaming_data_on_iwlan_apn_types_int_array";
    java.lang.String MTK_KEY_TEST_SIM_MTU_VALUE_INT = "mtk_test_sim_mtu_value_int";
    java.lang.String OPLUS_DUAL_LTE_AVAILABLE = "config_oplus_dual_lte_available_bool";
    java.lang.String OPLUS_KEY_CFU_ENABLED_BOOL = "oplus_cfu_enabled_bool";
    default void putDefault(android.os.PersistableBundle arg0) {
    }
}
