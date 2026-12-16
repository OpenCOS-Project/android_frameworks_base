package com.android.server.oplus;

import android.content.pm.FeatureInfo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class OplusPackageManagerImpl extends android.content.pm.IOplusPackageManager.Stub {
    private static final Set<String> FEATURES = new HashSet<>(List.of(
            "android.hardware.biometrics.face",
            "android.hardware.fingerprint",
            "android.hardware.sensor.light",
            "cn.google.services",
            "com.google.android.feature.services_updater",
            "com.oplus.blur",
            "com.oplus.blur.support_upgrade_anim_material_blur",
            "com.oplus.faceunlock",
            "com.oplus.launcher.support_dynamic_blur",
            "com.oplus.notificationmanager.fluidseedingsettings",
            "com.oplus.seedling.support_entrance_control",
            "com.oplus.settings.feature.face",
            "com.oplus.software.face.multi_face_support",
            "com.oplus.software.support.mini_capsule",
            "com.oplus.systemui.fluid_seeding_settings_for_ex",
            "com.oplus.systemui.fluid_seeding_settings_for_india",
            "com.oplus.systemui.media.seedling.livealert",
            "com.oplus.systemui.seedling.livealert",
            "oplus.animation.round.support",
            "oplus.feature.custom.material.color",
            "oplus.gpu.controlpanel.support",
            "oplus.hardware.audio.voice_isolation_support_v2",
            "oplus.hardware.display.1nit",
            "oplus.hardware.display.allbrightness_colorappearance",
            "oplus.hardware.display.full_brightness_DC",
            "oplus.hardware.display.highfrequency_pwm",
            "oplus.hardware.face.alternate_face_support",
            "oplus.hardware.fingerprint.unlock_without_icon.support",
            "oplus.hardware.type.rear_IR",
            "oplus.hardware.vibrator_oplus_v1",
            "oplus.hardware.vibrator_style_switch",
            "oplus.hardware.vibrator_xlinear_type",
            "oplus.livealert.capsule",
            "oplus.obrain.support",
            "oplus.power.onwirelesscharger.support",
            "oplus.secrecy.support",
            "oplus.software.activity_preload",
            "oplus.software.adaptive_smooth_animation",
            "oplus.software.app_resolution_switch",
            "oplus.software.audio.assistant_volume_support",
            "oplus.software.audio.audioeffect_support",
            "oplus.software.audio.audiox_support",
            "oplus.software.audio.dualspk_support",
            "oplus.software.audio.effect.combined",
            "oplus.software.audio.haptic_channel_support",
            "oplus.software.audio.hearing_health_support",
            "oplus.software.audio.heycast_internal_record_support",
            "oplus.software.audio.internal_record_support",
            "oplus.software.audio.karaoke_v2.pitchchange",
            "oplus.software.audio.karaoke_v2.support",
            "oplus.software.audio.magicvoice_loopback_support",
            "oplus.software.audio.magicvoice_support",
            "oplus.software.audio.magicvoice_v2_basic_support",
            "oplus.software.audio.media_control",
            "oplus.software.audio.mss_music_only",
            "oplus.software.audio.record_channel_support",
            "oplus.software.audio.route_strategy",
            "oplus.software.audio.spl_limit_support",
            "oplus.software.audio.volume_default_adjust",
            "oplus.software.bluetooth_volume_sync",
            "oplus.software.bt.binaural_record",
            "oplus.software.bt.ble_scan_strategymode",
            "oplus.software.camera.heic_support",
            "oplus.software.color_split_feature",
            "oplus.software.coolex.support",
            "oplus.software.disable_cn_gms",
            "oplus.software.display.adfr",
            "oplus.software.display.ai_eyeprotect_v1_support",
            "oplus.software.display.aod_prevent_burn_support",
            "oplus.software.display.aod_support",
            "oplus.software.lockscreen.enable.standard_refresh_rate",
            "oplus.software.systemui.navbar_pick_color",
            "oplus.software.fake_insets",
            "oplus.software.display.aod_ramless_support",
            "oplus.software.aon_enable",
            "oplus.software.aon_aod_enable",
            "oplus.hardware.aon_enable",
            "oplus.software.display.autobrightctl_animation_support",
            "oplus.software.display.brightness_mode_automatic",
            "oplus.software.display.colormode_calibrate_support",
            "oplus.software.display.colormode_setupwizard_support",
            "oplus.software.display.colormode_standard_support",
            "oplus.software.display.colormode_support",
            "oplus.software.display.customize_comfortable_rhythm_support",
            "oplus.software.display.dsr_support",
            "oplus.software.display.dual_lightsensor_support",
            "oplus.software.display.dual_sensor_support",
            "oplus.software.display.dynamic_fps_switch",
            "oplus.software.display.dynamic_screen_bar_support",
            "oplus.software.display.enhance_brightness_with_uidimming",
            "oplus.software.display.eyeprotect_with_upgrade_ui",
            "oplus.software.display.game.dapr_enable",
            "oplus.software.display.game.hdr3.0_enable",
            "oplus.software.display.game.ofrc_enable",
            "oplus.software.display.game.osr_enable",
            "oplus.software.display.game.otsr_enable",
            "oplus.software.display.game.support_vulkan",
            "oplus.software.display.game_color_enhance_2.0",
            "oplus.software.display.game_dark_eyeprotect_support",
            "oplus.software.display.game_filter_2.0",
            "oplus.software.display.intelligent_color_temperature_support",
            "oplus.software.display.lock_color_temperature_in_drag_brightness_bar_support",
            "oplus.software.display.multi_device_decrease_refresh_rate",
            "oplus.software.display.multibits_dimming_support",
            "oplus.software.display.oha_support",
            "oplus.software.display.origin_roundcorner_support",
            "oplus.software.display.reduce_white_point",
            "oplus.software.display.refreshrate_default_smart",
            "oplus.software.display.resolution_switch_support",
            "oplus.software.display.rgb_ball_support",
            "oplus.software.display.screen_calibrate_100apl",
            "oplus.software.display.screen_gloablehbm_support",
            "oplus.software.display.screen_heteromorphism",
            "oplus.software.display.screen_select",
            "oplus.software.display.smart_color_temperature_2.0_support",
            "oplus.software.display.smart_color_temperature_rhythm_health_support",
            "oplus.software.display.wcg_2.0_support",
            "oplus.software.dynamic_report_rate",
            "oplus.software.face.reset_fingerprint_lockout",
            "oplus.software.face_closeeye_detect",
            "oplus.software.face_nopowerblock",
            "oplus.software.fake_image_unlock",
            "oplus.software.fingerprint_face_combine_unlock",
            "oplus.software.flexible_exchange_animation",
            "oplus.software.fluid_replace_ntf",
            "oplus.software.game.cold.start.speedup.enable",
            "oplus.software.game.hummingbird",
            "oplus.software.game.playmode_enable",
            "oplus.software.game.yuanshenvibration",
            "oplus.software.gameopt.gms.adp_support",
            "oplus.software.gesture_proximitysensor",
            "oplus.software.haptic_vibrator_v1.support",
            "oplus.software.keep_alive",
            "oplus.software.light_fade_anim_async",
            "oplus.software.light_os_smooth_anim",
            "oplus.software.lockscreen.capsule_default_state",
            "oplus.software.miragedisplay.support",
            "oplus.software.multi_app.volume.adjust.support",
            "oplus.software.multiapp.error_monitor",
            "oplus.software.newsoundrecord.os12_1_function",
            "oplus.software.nfc.felica_support",
            "oplus.software.pms_restrict_protected_app_install",
            "oplus.software.powerkey_disbale_turnoff_torch",
            "oplus.software.scroll.animation_opt",
            "oplus.software.short_press_powerkey_shutdown",
            "oplus.software.shoulderkey_support",
            "oplus.software.smart_sidebar",
            "oplus.software.spatializer_speaker",
            "oplus.software.splice.navigation_gesture",
            "oplus.software.starting_window_app_snapshot_only_blur_support",
            "oplus.software.support_blockable_animation",
            "oplus.software.support_fluid_entry",
            "oplus.software.unlock.animation_exit_fast",
            "oplus.software.vibration_alarm_clock",
            "oplus.software.vibration_keyboard_convert",
            "oplus.software.vibration_ring_mute",
            "oplus.software.vibration_ringtone",
            "oplus.software.vibrator.camera_intercept_vibration",
            "oplus.software.vibrator.sgame2_fourd_vibration",
            "oplus.software.vibrator_lmvibrator",
            "oplus.software.vibrator_luxunvibrator",
            "oplus.software.vibrator_qcom_lmvibrator",
            "oplus.software.vibrator_richctap",
            "oplus.software.video.osie_support",
            "oplus.software.video.roiencode_support",
            "oplus.software.video.sr_support",
            "oplus.software.view.rgbnormalize",
            "oplus.software.wake_up_arouse_support",
            "oplus.software.wallpaper.animation",
            "oplus.software.weather.effect_egg",
            "oplus.software.wifi.multi.sta.browser.auto.login",
            "oplus.software.windowmode.compact.lite",
            "oplus.software.wlan.5g_160M_softap",
            "oplus.software.wlan.5g_160M_station_for_phone_clone",
            "oplus.software.wlan.ap_gc_connect",
            "oplus.software.wlan.assistant",
            "oplus.software.wlan.auto_reconnect",
            "oplus.software.wlan.backoff_power_for_camera",
            "oplus.software.wlan.connection_selfcure",
            "oplus.software.wlan.connection_selfcure_v3",
            "oplus.software.wlan.dbs",
            "oplus.software.wlan.download_dbs_or_mcc",
            "oplus.software.wlan.dual_sta",
            "oplus.software.wlan.dynamic_bw",
            "oplus.software.wlan.dynamic_edcca_v2",
            "oplus.software.wlan.dynamic_pcie_gen_switch",
            "oplus.software.wlan.game_chip",
            "oplus.software.wlan.game_network_strength_scan",
            "oplus.software.wlan.gtx_controller",
            "oplus.software.wlan.low_latency",
            "oplus.software.wlan.mbb_switch",
            "oplus.software.wlan.net_share",
            "oplus.software.wlan.nss_dot",
            "oplus.software.wlan.p2p.bandwith_control_disabled",
            "oplus.software.wlan.p2p.d2d_mode",
            "oplus.software.wlan.p2p_softap_concurrent",
            "oplus.software.wlan.power.limitation",
            "oplus.software.wlan.qcom_pred_bitrate",
            "oplus.software.wlan.qoe_roaming",
            "oplus.software.wlan.roam_opt",
            "oplus.software.wlan.router_friend",
            "oplus.software.wlan.routerboost",
            "oplus.software.wlan.rssi_issue_tracker",
            "oplus.software.wlan.seamless_switch",
            "oplus.software.wlan.smart_antenna",
            "oplus.software.wlan.smart_channel_enable",
            "oplus.software.wlan.smart_gear",
            "oplus.software.wlan.smart_ht40",
            "oplus.software.wlan.sniffer_capture_with_udp",
            "oplus.software.wlan.vbat",
            "oplus.software.wlan.wifi6",
            "oplus.software.wlan_smart_mcc_enable",
            "oplus.typecotg.connection.menu.support",
            "oplus.video.hdr10_support",
            "oplus.video.hdr10plus_support",
            "oplus.wallpaper.animation",
            "oppo.breeno.three.words.support",
            "oppo.common.support.curved.display",
            "oppo.ovs.smartmic.support",
            "com.oplus.ocar.driving.enable",
            "oplus.software.bt.3rd_earbuds_extend",
            "oplus.software.clipboard_ai_protect",
            "oplus.software.flexible_freeform.support",
            "oplus.software.matrix_auto_execute_switch",
            "oplus.software.miragedisplay.resize",
            "oplus.software.op_uxicon_exp",
            "oplus.software.privacy_center",
            "oplus.software.privacy_permission_label",
            "oplus.software.screen_sharing_protection",
            "oplus.software.security_guard_mode",
            "oplus.software.system_pure_mode"
    ));
    private static final Set<String> DISABLED = new HashSet<>();
    private final List<com.oplus.content.IOplusFeatureObserver> mObservers =
            new CopyOnWriteArrayList<>();
    private final List<com.oplus.content.IOplusFeatureMapObserver> mMapObservers =
            new CopyOnWriteArrayList<>();
    private final List<com.oplus.content.IOplusFeatureActionObserver> mActionObservers =
            new CopyOnWriteArrayList<>();

    private void notifyObservers(String feature) {
        List<String> changed = List.of(feature);
        for (com.oplus.content.IOplusFeatureObserver observer : mObservers) {
            try {
                observer.onFeatureUpdate(changed);
            } catch (Exception ignored) {
            }
        }
        for (com.oplus.content.IOplusFeatureMapObserver observer : mMapObservers) {
            try {
                observer.onFeatureUpdate(changed, 0);
            } catch (Exception ignored) {
            }
        }
        for (com.oplus.content.IOplusFeatureActionObserver observer : mActionObservers) {
            try {
                observer.onFeaturesActionUpdate(feature, "", 0);
            } catch (Exception ignored) {
            }
        }
    }
    @Override
    public android.os.Bundle appDetailsForwardToMarket(int arg0, android.os.Bundle arg1) {
        return new android.os.Bundle();
    }

    @Override
    public void clearAllPackageDefaultApps() {
    }

    @Override
    public void clearPackageDefaultApps(java.lang.String arg0) {
    }

    @Override
    public boolean copyDocumentFile(java.lang.String arg0, java.lang.String arg1, com.oplus.content.IOplusFileOperationObserver arg2) {
        return false;
    }

    @Override
    public void deleteApplicationCacheFilesAsUser(java.lang.String arg0, int arg1, android.content.pm.IPackageDataObserver arg2) {
    }

    @Override
    public void deleteApplicationCacheFilesAsUserPreservingCacheEntries(java.lang.String arg0, int arg1, java.util.List arg2, android.content.pm.IPackageDataObserver arg3) {
    }

    @Override
    public void deletePackage(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, android.content.pm.IPackageDeleteObserver arg5) {
    }

    @Override
    public void deletePackageAsUser(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, android.content.pm.IPackageDeleteObserver arg5) {
    }

    @Override
    public void deletePackageDelegated(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, android.content.pm.IPackageDeleteObserver arg5) {
    }

    @Override
    public boolean disableFeature(java.lang.String arg0) {
        synchronized (DISABLED) {
            DISABLED.add(arg0);
        }
        notifyObservers(arg0);
        return true;
    }

    @Override
    public boolean disableFeatureMap(java.lang.String arg0, int arg1) {
        return disableFeature(arg0);
    }

    @Override
    public void dynamicDetectApp(com.oplus.app.OplusAppDynamicFeatureData arg0) {
    }

    @Override
    public boolean enableFeature(java.lang.String arg0) {
        synchronized (DISABLED) {
            DISABLED.remove(arg0);
            FEATURES.add(arg0);
        }
        notifyObservers(arg0);
        return true;
    }

    @Override
    public boolean enableFeatureMap(java.lang.String arg0, int arg1) {
        return enableFeature(arg0);
    }

    @Override
    public boolean fixupAppData(java.lang.String arg0, java.lang.String arg1, int arg2) {
        return false;
    }

    @Override
    public int getAbiCheckResult(java.lang.String arg0) {
        return 0;
    }

    @Override
    public java.util.Map getActivityIconsCache(android.content.pm.IPackageDeleteObserver arg0) {
        return new java.util.HashMap<>();
    }

    @Override
    public android.content.pm.ActivityInfo getActivityInfo(android.content.ComponentName arg0, long arg1, int arg2) {
        return null;
    }

    @Override
    public java.util.Map getAllCustomizeDefaultApps() {
        return new java.util.HashMap<>();
    }

    @Override
    public android.graphics.Bitmap getAppIconBitmap(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.Map getAppIconsCache(boolean arg0) {
        return new java.util.HashMap<>();
    }

    @Override
    public java.util.List getAppListFromPartition(java.lang.String arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getArchiveSource(java.lang.String arg0, android.os.UserHandle arg1) {
        return null;
    }

    @Override
    public android.graphics.Bitmap getArchivedAppIconWithoutOverlay(java.lang.String arg0, android.os.UserHandle arg1) {
        return null;
    }

    @Override
    public com.oplus.content.OplusRemovableAppInfo getBusinessAppInfo(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getBusinessAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getCptListByType(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getCustomizeDefaultApp(java.lang.String arg0) {
        return null;
    }

    @Override
    public int getDataMoveFreezeState(java.lang.String arg0) {
        return 0;
    }

    @Override
    public java.util.List getDetectAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public long getDocumentFileSize(java.lang.String arg0) {
        return 0L;
    }

    @Override
    public java.util.List getFreezedApplicationList(android.os.UserHandle arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getIconPackList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getInvalidAppChannel() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getMigMappingPkgName(boolean arg0, java.lang.String arg1) {
        return null;
    }

    @Override
    public java.util.List getNotInstalledSystemApps() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getOplusFreezePackageState(java.lang.String arg0, int arg1) {
        return 0;
    }

    @Override
    public java.util.List getOplusFreezedPackageList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getOplusPackageFreezeFlag(java.lang.String arg0, int arg1) {
        return 0;
    }

    @Override
    public android.content.pm.FeatureInfo[] getOplusSystemAvailableFeatures() {
        List<FeatureInfo> result = new ArrayList<>();
        synchronized (DISABLED) {
            for (String feature : FEATURES) {
                if (!DISABLED.contains(feature)) {
                    FeatureInfo info = new FeatureInfo();
                    info.name = feature;
                    result.add(info);
                }
            }
        }
        return result.toArray(new FeatureInfo[0]);
    }

    @Override
    public int getPackageFreezeState(java.lang.String arg0, android.os.UserHandle arg1) {
        return 0;
    }

    @Override
    public int getPackageFreezeUserSetting(java.lang.String arg0, android.os.UserHandle arg1) {
        return 0;
    }

    @Override
    public android.content.pm.PackageInfo getPackageInfo(java.lang.String arg0, int arg1) {
        return null;
    }

    @Override
    public android.content.pm.PackageInfo getPackageInfoAsUser(java.lang.String arg0, int arg1, int arg2) {
        return null;
    }

    @Override
    public com.oplus.content.OplusRemovableAppInfo getRemovableAppInfo(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getRemovableAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getRemovableAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getRemovedAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getSysLaunchOptFlags(java.lang.String arg0) {
        return 0;
    }

    @Override
    public com.oplus.ota.OplusSystemUpdateInfo getSystemUpdateInfo() {
        return new com.oplus.ota.OplusSystemUpdateInfo();
    }

    @Override
    public java.util.List getUninstallableAppConfig(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getUserSettingFreezeableApplicationList(android.os.UserHandle arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getValidAppList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean hasFeatureIPC(java.lang.String arg0, int arg1) {
        if (arg0 == null) {
            return false;
        }
        synchronized (DISABLED) {
            return FEATURES.contains(arg0) && !DISABLED.contains(arg0);
        }
    }

    @Override
    public android.os.Bundle hasLaunchIntentForPackage(java.util.List arg0) {
        return new android.os.Bundle();
    }

    @Override
    public boolean inCptWhiteList(int arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean inOplusFreezePackageList(java.lang.String arg0, int arg1) {
        return false;
    }

    @Override
    public boolean inOplusStandardWhiteList(java.lang.String arg0, int arg1, java.lang.String arg2) {
        return false;
    }

    @Override
    public boolean inPmsWhiteList(int arg0, java.lang.String arg1, java.util.List arg2) {
        return false;
    }

    @Override
    public boolean inUninstallableAppConfig(int arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void installPackageArchived(android.content.pm.ArchivedPackageParcel arg0, android.content.pm.PackageInstaller.SessionParams arg1, android.content.IntentSender arg2, java.lang.String arg3, android.os.UserHandle arg4, java.lang.String arg5) {
    }

    @Override
    public boolean isClosedSuperFirewall() {
        return false;
    }

    @Override
    public boolean isCrossVersionUpdate() {
        return false;
    }

    @Override
    public boolean isDetectApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isFreezeEnabled() {
        return false;
    }

    @Override
    public boolean isPackageDefaultApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isSecurePayApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isStringGcEnabled(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isSupportSessionWrite() {
        return false;
    }

    @Override
    public boolean isSystemDataApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isTranslatorWhitelistApp(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean markResolveIntentForMarket(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean mayDisablePluginVerifyForDexPath(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void notifyFeaturesMapUpdate(java.lang.String arg0, java.lang.String arg1, int arg2) {
    }

    @Override
    public void notifyFeaturesUpdate(java.lang.String arg0, java.lang.String arg1) {
    }

    @Override
    public int oplusFreezePackage(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
        return 0;
    }

    @Override
    public int oplusUnFreezePackage(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
        return 0;
    }

    @Override
    public boolean performDexOptMode(java.lang.String arg0, boolean arg1, java.lang.String arg2, boolean arg3, boolean arg4, java.lang.String arg5) {
        return false;
    }

    @Override
    public boolean performDexOptSecondary(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        return false;
    }

    @Override
    public boolean prohibitChildInstallation(int arg0, boolean arg1) {
        return false;
    }

    @Override
    public java.util.List queryIncompatibleApplist() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List queryIntentActivitiesAsUser(android.content.Intent arg0, int arg1, int arg2) {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean registerFeatureActionObserverInner(com.oplus.content.IOplusFeatureActionObserver arg0) {
        if (arg0 != null && !mActionObservers.contains(arg0)) {
            mActionObservers.add(arg0);
        }
        return true;
    }

    @Override
    public boolean registerFeatureMapObserverInner(java.util.List arg0, int arg1, com.oplus.content.IOplusFeatureMapObserver arg2) {
        if (arg2 != null && !mMapObservers.contains(arg2)) {
            mMapObservers.add(arg2);
        }
        return true;
    }

    @Override
    public boolean registerFeatureObserverInner(java.util.List arg0, com.oplus.content.IOplusFeatureObserver arg1) {
        if (arg1 != null && !mObservers.contains(arg1)) {
            mObservers.add(arg1);
        }
        return true;
    }

    @Override
    public void registerPackageMonitorCallbackWithFlag(android.os.IRemoteCallback arg0, int arg1, int arg2) {
    }

    @Override
    public void removeCustomizeDefaultApp(java.lang.String arg0) {
    }

    @Override
    public void requestArchive(java.lang.String arg0, java.lang.String arg1, android.content.IntentSender arg2, android.os.UserHandle arg3) {
    }

    @Override
    public boolean restoreRemovableApp(java.lang.String arg0, android.content.IntentSender arg1, android.os.Bundle arg2) {
        return false;
    }

    @Override
    public void sendMapCommonDcsUpload(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2) {
    }

    @Override
    public void setAllowArchive(java.util.List arg0, java.util.List arg1) {
    }

    @Override
    public void setApplicationEnabledSetting(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
    }

    @Override
    public void setApplicationOplusHideAsUser(java.util.List arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, com.oplus.content.IOplusHideTransferObserver arg5) {
    }

    @Override
    public boolean setCustomizeDefaultApp(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public int setDataMoveFreezePackage(java.lang.String arg0, boolean arg1, android.os.IBinder arg2) {
        return 0;
    }

    @Override
    public java.lang.String[] setDistractingPackageRestrictionsAsUser(java.lang.String[] arg0, int arg1, int arg2, java.lang.String arg3, int arg4) {
        return new java.lang.String[0];
    }

    @Override
    public void setFreezeEnable(boolean arg0) {
    }

    @Override
    public int setLicenseHookPolicy(int arg0, java.lang.String[] arg1) {
        return 0;
    }

    @Override
    public boolean setMarketRecommendPause(long arg0) {
        return false;
    }

    @Override
    public void setPackageFreezeState(java.lang.String arg0, int arg1, android.os.UserHandle arg2) {
    }

    @Override
    public void setPackageFreezeUserSetting(java.lang.String arg0, int arg1, android.os.UserHandle arg2) {
    }

    @Override
    public void setStringGcEnabled(java.lang.String arg0, boolean arg1) {
    }

    @Override
    public boolean setSupportLibCompatibilityActive(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean unregisterFeatureActionObserverInner(com.oplus.content.IOplusFeatureActionObserver arg0) {
        mActionObservers.remove(arg0);
        return true;
    }

    @Override
    public boolean unregisterFeatureMapObserverInner(int arg0, com.oplus.content.IOplusFeatureMapObserver arg1) {
        mMapObservers.remove(arg1);
        return true;
    }

    @Override
    public boolean unregisterFeatureObserverInner(com.oplus.content.IOplusFeatureObserver arg0) {
        mObservers.remove(arg0);
        return true;
    }
}
