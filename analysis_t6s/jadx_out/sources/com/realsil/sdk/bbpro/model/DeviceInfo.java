package com.realsil.sdk.bbpro.model;

import F6.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.realsil.sdk.bbpro.anc.AncScenarioGroupInfo;
import com.realsil.sdk.bbpro.apt.AptVolumeInfo;
import com.realsil.sdk.bbpro.apt.AptVolumeStatus;
import com.realsil.sdk.bbpro.d.d;
import com.realsil.sdk.bbpro.hearing.a;
import com.realsil.sdk.bbpro.j.c;
import com.realsil.sdk.bbpro.llapt.LlAptBasicInfo;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessInfo;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessStatus;
import com.realsil.sdk.bbpro.llapt.LlAptScenarioGroupInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.vp.VpLanguage;
import com.realsil.sdk.bbpro.vp.VpVolumeInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new Parcelable.Creator<DeviceInfo>() { // from class: com.realsil.sdk.bbpro.model.DeviceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo createFromParcel(Parcel parcel) {
            return new DeviceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo[] newArray(int i3) {
            return new DeviceInfo[i3];
        }
    };
    public static final int INDICATOR_ADDR_LE = 4;
    public static final int INDICATOR_ANC_GROUP = 16;
    public static final int INDICATOR_ANC_SCENARIO_CHOOSE_INFO = 57;
    public static final int INDICATOR_ANC_STATE = 17;

    @Deprecated
    public static final int INDICATOR_APT_GAIN = 33;
    public static final int INDICATOR_APT_NR_STATUS = 32;
    public static final int INDICATOR_APT_POWER_ON_DELAY_TIME = 34;
    public static final int INDICATOR_APT_STATUS = 25;
    public static final int INDICATOR_APT_VOLUME_INFO = 33;

    @Deprecated
    public static final int INDICATOR_APT_VOLUME_STATUS = 33;
    public static final int INDICATOR_BATTERY_STATUS = 8;
    public static final int INDICATOR_BUD_INFO = 39;
    public static final int INDICATOR_CHARGING_CASE_INFO = 66;
    public static final int INDICATOR_CMD_SET_VERSION = 12;
    public static final int INDICATOR_COMPANY_MODEL_ID = 59;
    public static final int INDICATOR_DEVICE_ID = 60;
    public static final int INDICATOR_DSP_CAPABILITY = 13;
    public static final int INDICATOR_EAR_DETECTION_STATUS = 55;
    public static final int INDICATOR_FIND_ME = 23;
    public static final int INDICATOR_FW_VERSION = 63;
    public static final int INDICATOR_GAMING_MODE = 21;
    public static final int INDICATOR_IC_NAME = 58;
    public static final int INDICATOR_LANGUAGE = 67;
    public static final int INDICATOR_LISTENING_MODE_BASIC_INFO = 40;
    public static final int INDICATOR_LISTENING_MODE_CYCLE = 41;
    public static final int INDICATOR_LISTENING_MODE_STATUS = 48;
    public static final int INDICATOR_LLAPT_BASIC_INFO = 49;
    public static final int INDICATOR_LLAPT_BRIGHTNESS_INFO = 51;
    public static final int INDICATOR_LLAPT_BRIGHTNESS_STATUS = 52;
    public static final int INDICATOR_LLAPT_SCENARIO_CHOOSE_INFO = 53;

    @Deprecated
    public static final int INDICATOR_LLAPT_STATE = 50;
    public static final int INDICATOR_LOCK_BUTTON_STATUS = 38;
    public static final int INDICATOR_LOW_LATENCY_LEVEL = 22;
    public static final int INDICATOR_MOTOR_MODE_PARAMETERS = 19;
    public static final int INDICATOR_MOTOR_STATUS = 18;
    public static final int INDICATOR_NA = 0;
    public static final int INDICATOR_NAME_BREDR = 2;
    public static final int INDICATOR_NAME_LE = 3;
    public static final int INDICATOR_PACKAGE_ID = 11;

    @Deprecated
    public static final int INDICATOR_RWS = 39;
    public static final int INDICATOR_RWS_BUD_SIDE = 10;
    public static final int INDICATOR_RWS_CHANNEL = 6;
    public static final int INDICATOR_RWS_DEFAULT_CHANNEL = 7;
    public static final int INDICATOR_RWS_DEFAULT_ROLE = 9;
    public static final int INDICATOR_SINGLE_DEVICE_ID = 61;
    public static final int INDICATOR_SINGLE_DEVICE_ID_LCH = 61;
    public static final int INDICATOR_SINGLE_DEVICE_ID_RCH = 62;
    public static final int INDICATOR_SPATIAL_AUDIO_MODE = 64;
    public static final int INDICATOR_SPECIAL_ANC_GROUP = 65;
    public static final int INDICATOR_SPP_OTA_DEVICE_INFO = 14;

    @Deprecated
    public static final int INDICATOR_STATUS_AUDIO_PASS_THROUGH_STATUS = 25;

    @Deprecated
    public static final int INDICATOR_STATUS_BATTERY_STATUS = 8;

    @Deprecated
    public static final int INDICATOR_STATUS_GAMING_MODE = 21;

    @Deprecated
    public static final int INDICATOR_STATUS_RWS_CHANNEL = 6;
    public static final int INDICATOR_STATUS_RWS_STATE = 5;
    public static final int INDICATOR_SUPPORTED_CALL_STATE = 37;
    public static final int INDICATOR_SUPPORTED_CLICK_TYPE = 36;
    public static final int INDICATOR_SUPPORTED_MMI_LIST = 35;
    public static final int INDICATOR_VIBRATION_STATUS = 20;
    public static final int INDICATOR_VOLUME = 54;
    public static final int INDICATOR_VP_RINGTONE_STATUS = 56;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public byte f25625A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MotoInfo f25626B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public byte f25627C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public AptVolumeInfo f25628D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f25629E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f25630F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public byte f25631G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public AncGroup f25632H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public AncGroup f25633I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public AncScenarioGroupInfo f25634J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public byte f25635K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public byte f25636L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public LlAptBasicInfo f25637M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public LlAptScenarioGroupInfo f25638N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public LlAptBrightnessInfo f25639O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f25640P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f25641Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public byte f25642R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public VpVolumeInfo f25643S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public VpLanguage f25644T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f25645U;
    public ImageVersionInfo V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public byte f25646W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f25647X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25649b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25655i;
    public int j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f25656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f25657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public DeviceStatusInfo0 f25658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DeviceStatusInfo f25659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public DspCapability f25660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte[] f25661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte[] f25662r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f25663s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f25664t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f25665u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte f25666v;
    public byte w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f25667y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public GamingModeInfo f25668z;

    public DeviceInfo() {
        this.c = 0;
        this.f25650d = 0;
        this.f25651e = "";
        this.f25652f = "";
        this.f25653g = "";
        this.f25654h = "";
        this.f25655i = 0;
        this.j = 0;
        this.k = "";
        this.f25656l = "";
        this.f25657m = "";
        this.f25666v = (byte) 0;
        this.w = (byte) 0;
        this.f25625A = (byte) 0;
        this.f25635K = (byte) 0;
        this.f25640P = 0;
        this.f25641Q = 0;
        this.f25642R = (byte) 0;
        this.f25647X = "";
        this.f25668z = new GamingModeInfo();
        this.f25626B = new MotoInfo();
        this.f25637M = new LlAptBasicInfo();
    }

    public final boolean a() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isListeningModeCycleSupported();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AncGroup getAncGroup() {
        return this.f25632H;
    }

    public AncScenarioGroupInfo getAncScenarioChooseInfo() {
        return this.f25634J;
    }

    public byte getAncStatus() {
        return this.f25631G;
    }

    public int getAptFeatureType() {
        return this.f25640P;
    }

    public int getAptPowerOnDelayTime() {
        return this.f25630F;
    }

    public byte getAptStatus() {
        return this.f25635K;
    }

    public AptVolumeInfo getAptVolumeInfo() {
        return this.f25628D;
    }

    public int getAptVolumeVersion() {
        if (this.f25660p == null) {
            return 0;
        }
        if (isDspAptSupported() && this.f25640P == 0) {
            if (this.f25660p.isDisableAptVolumeOnNormalApt()) {
                return 0;
            }
            int i3 = this.c;
            if (i3 >= 262) {
                return 3;
            }
            if (i3 >= 260) {
                return 2;
            }
            return (i3 < 258 && i3 >= 1) ? 1 : 0;
        }
        if (!isLlAptSupported() || this.f25640P != 1 || this.f25660p.isDisableAptVolumeOnLlApt()) {
            return 0;
        }
        int i10 = this.c;
        if (i10 >= 262) {
            return 3;
        }
        if (i10 >= 260) {
            return 2;
        }
        return 0;
    }

    public byte getAudioPassthroughStatus() {
        return this.f25635K;
    }

    public String getBrEdrName() {
        return this.f25651e;
    }

    public String getChargingCaseAddress() {
        return this.f25647X;
    }

    public byte getChipId() {
        return this.f25648a;
    }

    public int getCmdSetVersion() {
        return this.c;
    }

    public int getCompanyId() {
        return this.f25655i;
    }

    public int getCurVolumeLevel() {
        return this.x;
    }

    @Deprecated
    public int getCurrentLatencyLevel() {
        return this.f25668z.getCurrentLatencyLevel();
    }

    public String getDeviceId() {
        return this.k;
    }

    public DeviceStatusInfo getDeviceStatusInfo() {
        if (this.f25659o == null) {
            this.f25659o = new DeviceStatusInfo();
        }
        return this.f25659o;
    }

    public DeviceStatusInfo0 getDeviceStatusInfo0() {
        if (this.f25658n == null) {
            this.f25658n = new DeviceStatusInfo0();
        }
        return this.f25658n;
    }

    public DspCapability getDspCapability() {
        return this.f25660p;
    }

    public int getEqSpecVersion() {
        return this.f25650d;
    }

    public GamingModeInfo getGamingModeInfo() {
        return this.f25668z;
    }

    public String getIcName() {
        return this.f25654h;
    }

    public List<KeyMmiSettings> getKeyMmiSettings() {
        return this.f25664t;
    }

    @Deprecated
    public int getLatencyValue() {
        return this.f25668z.getLatencyValue();
    }

    public String getLchSingleDeviceId() {
        return this.f25656l;
    }

    public String getLeAddr() {
        return this.f25653g;
    }

    public String getLeName() {
        return this.f25652f;
    }

    public int getListeningModeCycle() {
        return this.f25641Q;
    }

    public byte getListeningModeState() {
        if (isListeningModeReportSupported()) {
            return this.f25642R;
        }
        if (isDspAptSupported() && isDspAptEnabled()) {
            return (byte) 1;
        }
        if (isLlAptSupported() && isLlAptEnabled()) {
            return (byte) 3;
        }
        return (isAncSupported() && isAncEnabledOld()) ? (byte) 2 : (byte) 0;
    }

    public LlAptBrightnessInfo getLlAptBrightnessInfo() {
        return this.f25639O;
    }

    public LlAptBasicInfo getLlaptBasicInfo() {
        return this.f25637M;
    }

    public LlAptScenarioGroupInfo getLlaptScenarioChooseInfo() {
        return this.f25638N;
    }

    public byte getLockButtonStatus() {
        return this.f25627C;
    }

    @Deprecated
    public int getMaxLatencyLevel() {
        return this.f25668z.getMaxLatencyLevel();
    }

    public int getMaxVolumeLevel() {
        return this.f25667y;
    }

    public int getModelId() {
        return this.j;
    }

    public MotoInfo getMotoInfo() {
        return this.f25626B;
    }

    public byte getPackageId() {
        return this.f25649b;
    }

    public ImageVersionInfo getPrimaryUiOtaVersion() {
        return this.V;
    }

    public String getRchSingleDeviceId() {
        return this.f25657m;
    }

    public List<KeyMmiSettings> getRwsKeyMmiSettings() {
        return this.f25665u;
    }

    public byte getSpatialAudioMode() {
        return this.f25646W;
    }

    public AncGroup getSpecialAncGroup() {
        return this.f25633I;
    }

    public byte[] getSupportedCallStatus() {
        byte[] bArr = this.f25663s;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getSupportedClickType() {
        byte[] bArr = this.f25662r;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getSupportedListeningModeCycle() {
        byte[] bArr = new byte[6];
        bArr[0] = 0;
        bArr[1] = 1;
        bArr[2] = 2;
        int i3 = 3;
        if (this.c >= 263) {
            bArr[3] = 3;
            i3 = 4;
        }
        if (isDspAptSupported() && isAncAndDspAptListeningModeSupported()) {
            bArr[i3] = 4;
            i3++;
        }
        if (a()) {
            bArr[i3] = 5;
            i3++;
        }
        return Arrays.copyOfRange(bArr, 0, i3);
    }

    public byte[] getSupportedListeningModes() {
        int i3;
        byte[] bArr = new byte[5];
        if (isDspAptSupported()) {
            i3 = 1;
            bArr[0] = 1;
            if (isAncAndDspAptListeningModeSupported()) {
                bArr[1] = 4;
                i3 = 2;
            }
        } else {
            i3 = 0;
        }
        if (isLlAptSupported()) {
            bArr[i3] = 3;
            i3++;
        }
        if (isAncSupported()) {
            bArr[i3] = 2;
            i3++;
        }
        if (i3 > 0) {
            bArr[i3] = 0;
            i3++;
        }
        return Arrays.copyOfRange(bArr, 0, i3);
    }

    public byte[] getSupportedMmi() {
        byte[] bArr = this.f25661q;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getToggleableListeningModes() {
        int i3;
        byte[] bArr = new byte[5];
        if (isDspAptSupported() && this.f25640P == 0) {
            bArr[0] = 1;
            if (isAncAndDspAptListeningModeSupported()) {
                bArr[1] = 4;
                i3 = 2;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        if (isLlAptSupported() && this.f25640P == 1) {
            bArr[i3] = 3;
            i3++;
        }
        if (isAncSupported()) {
            bArr[i3] = 2;
            i3++;
        }
        if (i3 > 0) {
            bArr[i3] = 0;
            i3++;
        }
        return Arrays.copyOfRange(bArr, 0, i3);
    }

    public VpLanguage getVpLanguage() {
        if (this.f25644T == null) {
            this.f25644T = new VpLanguage();
        }
        return this.f25644T;
    }

    public VpVolumeInfo getVpVolumeInfo() {
        if (this.f25643S == null) {
            this.f25643S = VpVolumeInfo.DEFAULT;
        }
        return this.f25643S;
    }

    public boolean isAiForSmartWearSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isAiForSmartWearSupported();
        }
        return false;
    }

    public boolean isAncAndDspAptListeningModeSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncAndDspAptListeningModeSupported();
    }

    public boolean isAncApplyBurnSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncApplyBurnSupported();
    }

    public boolean isAncEnabled() {
        byte listeningModeState = getListeningModeState();
        return listeningModeState == 2 || listeningModeState == 4;
    }

    public boolean isAncEnabledOld() {
        return this.f25631G == 1;
    }

    public boolean isAncEqConfigureSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncEqConfigureSupported();
    }

    public boolean isAncEqSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncEqSupported();
    }

    public boolean isAncScenarioGroupSettingsSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncScenarioGroupSettingsSupported();
    }

    public boolean isAncScenarioSupported() {
        AncGroup ancGroup;
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null || !dspCapability.isAncSupported() || (ancGroup = this.f25632H) == null) {
            return false;
        }
        return ancGroup.isAncScenarioSupported();
    }

    public boolean isAncSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncSupported();
    }

    public boolean isAptEnabled() {
        int i3 = this.f25640P;
        if (i3 == 0) {
            return this.f25635K == 1;
        }
        return i3 == 1 && this.f25636L == 1;
    }

    public boolean isAptEqBudSettingsSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptEqBudSettingsSupported();
    }

    public boolean isAptEqSupported() {
        DspCapability dspCapability = this.f25660p;
        return dspCapability != null && dspCapability.isDspAptSupported() && this.f25660p.isAptEqSupported();
    }

    public boolean isAptNrEnabled() {
        return this.f25629E;
    }

    public boolean isAptNrSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptNrSupported();
    }

    public boolean isAptPowerOnDelayTimeSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptPowerOnDelayTimeSupported();
    }

    public boolean isAptSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDspAptSupported() || this.f25660p.isLlAptSupported();
    }

    public boolean isAptTypeToggleSupported() {
        DspCapability dspCapability = this.f25660p;
        return dspCapability != null && dspCapability.isLlAptSupported() && this.f25660p.isDspAptSupported();
    }

    public boolean isAptVoiceEqSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptVoiceEqSupported();
    }

    public boolean isAptVolumeForceSyncSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isAptVolumeForceSyncSupported();
    }

    public boolean isAptVolumeGainSaveFlashSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptVolumeGainSaveFlashSupported();
    }

    public boolean isAptVolumeIndividualAdjustSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return !dspCapability.isAptVolumeForceSyncSupported();
    }

    @Deprecated
    public boolean isAptVolumeRwsSyncSupported() {
        return isAptVolumeRwsSyncToggleSupported();
    }

    public boolean isAptVolumeRwsSyncToggleSupported() {
        AptVolumeInfo aptVolumeInfo;
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null || dspCapability.isAptVolumeForceSyncSupported() || (aptVolumeInfo = this.f25628D) == null) {
            return false;
        }
        return aptVolumeInfo.isRwsSyncSupported();
    }

    public boolean isBudInfoReqSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isBudInfoReqSupported();
    }

    public boolean isChargingCaseSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isChargingCaseSupported();
        }
        return false;
    }

    public boolean isChargingCaseWallpaperSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isChargingCaseWallpaperSupported();
        }
        return false;
    }

    public boolean isDeviceBondInfoSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDeviceBondInfoSupported();
    }

    public boolean isDeviceIdSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isDeviceIdSupported();
        }
        return false;
    }

    public boolean isDsp3BinScenarioToggleSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isDsp3BinScenarioToggleSupported();
        }
        return false;
    }

    public boolean isDspAptEnabled() {
        return this.f25635K == 1;
    }

    public boolean isDspAptSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDspAptSupported();
    }

    public boolean isDumpFtlSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDumpFtlSupported();
    }

    public boolean isDumpLogFromFlashSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDumpLogFromFlashSupported();
    }

    public boolean isDurianMasterSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDurianMasterSupported();
    }

    public boolean isDurianSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDurianSupported();
    }

    public boolean isEarDetectionOn() {
        return this.f25625A == 1;
    }

    public boolean isEarDetectionSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isEarDetectionSupported();
    }

    public boolean isEqInCompatible() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null || !dspCapability.isEqSupported() || this.f25650d <= d.a()) {
            return false;
        }
        b.i("app protocol is too old, not support eq at present");
        return true;
    }

    public boolean isEqPersistenceSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isEqPersistenceSupported();
    }

    public boolean isEqSettingsEnabled() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isEqSupported();
    }

    public boolean isEqSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isEqSupported();
    }

    public boolean isFlashDumpCoreSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isFlashDumpCoreSupported();
        }
        return false;
    }

    @Deprecated
    public boolean isGamingModeEnabled() {
        return this.f25668z.isGamingModeEnabled();
    }

    public boolean isGamingModeEqSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isGamingModeEqSupported();
        }
        return false;
    }

    public boolean isGamingModeSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isGamingModeSupported();
        }
        return false;
    }

    public boolean isHASupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isHASupported();
    }

    public boolean isIcBindingSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isIcBindingSupported();
        }
        return false;
    }

    public boolean isKeyMapSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isKeyMapSupported();
        }
        return this.c == 1;
    }

    public boolean isKeyMappingResetByBudSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isKeyMappingResetByBudSupported();
        }
        return false;
    }

    public boolean isKeyMappingResetSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isKeyMappingResetSupported();
        }
        return false;
    }

    public boolean isLanguageSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isLanguageSupported();
    }

    public boolean isLeNameSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isLeNameSupported();
    }

    public boolean isLeftBudFindMeEnabled() {
        return this.f25666v == 1;
    }

    public boolean isLegacyNameSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isBrEdrNameSupported();
    }

    public boolean isListeningModeCycleSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isListeningModeCycleSupported();
    }

    public boolean isListeningModeReportSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isListeningModeReportSupported();
    }

    public boolean isListeningModeToggleSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncSupported() || this.f25660p.isDspAptSupported() || this.f25660p.isLlAptSupported();
    }

    public boolean isLlAptEnabled() {
        return this.f25636L == 1;
    }

    public boolean isLlAptSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLlAptSupported();
    }

    public boolean isLlAptVolumeHeSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLlAptVolumeHeSupported();
    }

    @Deprecated
    public boolean isLlaptScenarioEnableSettingsSupported() {
        return isLlaptScenarioGroupSettingsSupported();
    }

    public boolean isLlaptScenarioGroupSettingsSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLlaptScenarioGroupSettingsSupported();
    }

    public boolean isLocalPlaybackSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLocalPlaybackSupported();
    }

    public boolean isLockButtonSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return this.c == 1;
        }
        return dspCapability.isLockButtonSupported();
    }

    public boolean isMcuLogSwitchSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isMcuLogSwitchSupported();
    }

    public boolean isMultiLinkSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isMultiLinkSupported();
    }

    public boolean isNormalModeEqAllowed() {
        if ((com.realsil.sdk.bbpro.j.b.a(this.f25648a, this.f25649b) || com.realsil.sdk.bbpro.j.b.a(this.f25648a)) && isAncEqSupported()) {
            return !isAncEnabled();
        }
        return true;
    }

    public boolean isOtaSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isOtaSupported();
    }

    public boolean isReportDspSampleRateSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isReportDspSampleRateSupported();
        }
        return false;
    }

    public boolean isRightBudFindMeEnabled() {
        return this.w == 1;
    }

    public boolean isRssiMonitorAndDumpSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isRssiMonitorAndDumpSupported();
        }
        return false;
    }

    public boolean isRws() {
        return wrapperRwsInfo().isRws;
    }

    public boolean isRwsChannelFeatureSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.f25660p;
        return dspCapability == null ? isRws() : dspCapability.isRwsChannelSupported();
    }

    public boolean isRwsEngaged() {
        return wrapperRwsInfo().isRwsEngaged();
    }

    public boolean isRwsKeyMappingSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isRwsKeymapConfigureSupported();
        }
        return false;
    }

    public boolean isSpatialAudioSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpatialAudioSupported();
    }

    public boolean isSpecialAncScenarioSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpecialAncScenarioSupported();
    }

    public boolean isSpecialRhaModeSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isSpecialRhaModeSupported();
        }
        return false;
    }

    public boolean isSpkEqCompensationStatePersistenceSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null && this.f25650d >= 769) {
            return dspCapability.isSpkEqCompensationSupported();
        }
        return false;
    }

    public boolean isSpkEqCompensationSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpkEqCompensationSupported();
    }

    public boolean isSpkEqSeparateBudSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpkEqSeparateBudSupported();
    }

    public boolean isSpkVoiceEqSupported() {
        DspCapability dspCapability;
        if ((!isDurianSupported() || isDurianMasterSupported()) && (dspCapability = this.f25660p) != null) {
            return dspCapability.isSpkVoiceEqSupported();
        }
        return false;
    }

    public boolean isSppCaptureV2Supported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSppCaptureV2Supported();
    }

    public boolean isSppOtaSupported() {
        return this.f25645U;
    }

    public boolean isTtsSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isTtsSupported();
    }

    public boolean isUiOtaVersionSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isUiOtaVersionSupported();
    }

    @Deprecated
    public boolean isVoiceEqSupported() {
        return isSpkVoiceEqSupported();
    }

    public boolean isVpRingtoneSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isVpRingtoneSupported();
    }

    public boolean isVpRwsSyncSupported() {
        if (wrapperRwsInfo().isRws) {
            return getVpVolumeInfo().rwsSyncSupported;
        }
        return false;
    }

    public boolean isWifiGallerySupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isWifiGallerySupported();
        }
        return false;
    }

    public boolean isWifiOtaSupported() {
        DspCapability dspCapability = this.f25660p;
        if (dspCapability != null) {
            return dspCapability.isWifiOtaSupported();
        }
        return false;
    }

    public void setAncGroup(AncGroup ancGroup) {
        this.f25632H = ancGroup;
        if (isListeningModeReportSupported() || ancGroup == null) {
            return;
        }
        this.f25631G = ancGroup.getStatus();
    }

    public void setAncScenarioChooseInfo(AncScenarioGroupInfo ancScenarioGroupInfo) {
        this.f25634J = ancScenarioGroupInfo;
    }

    public void setAncStatus(byte b10) {
        this.f25631G = b10;
    }

    public void setAptFeatureType(int i3) {
        this.f25640P = i3;
    }

    public void setAptNrEnabled(boolean z10) {
        this.f25629E = z10;
    }

    public void setAptPowerOnDelayTime(int i3) {
        this.f25630F = i3;
    }

    public void setAptStatus(byte b10) {
        this.f25635K = b10;
    }

    public void setAptVolumeInfo(AptVolumeInfo aptVolumeInfo) {
        this.f25628D = aptVolumeInfo;
    }

    public void setAptVolumeStatus(AptVolumeStatus aptVolumeStatus) {
        AptVolumeInfo aptVolumeInfo = this.f25628D;
        if (aptVolumeInfo != null) {
            aptVolumeInfo.updateAptVolumeStatus(aptVolumeStatus);
        }
    }

    public void setAptVolumeSyncEnabled(boolean z10) {
        AptVolumeInfo aptVolumeInfo = this.f25628D;
        if (aptVolumeInfo != null) {
            aptVolumeInfo.setRwsSyncEnabled(z10);
        }
    }

    public void setBatteryStatus(int i3, int i10) {
        getDeviceStatusInfo0().setPrimaryBatStatus(i3);
        getDeviceStatusInfo0().setSecondaryBatStatus(i10);
    }

    public void setBrEdrName(String str) {
        this.f25651e = str;
    }

    public void setChargingCaseAddress(String str) {
        this.f25647X = str;
    }

    public void setChipId(byte b10) {
        this.f25648a = b10;
    }

    public void setCmdSetInfo(c cVar) {
        this.c = cVar.a();
        this.f25650d = cVar.b();
        if (this.c == 0) {
            setDspCapability(null);
        }
    }

    public void setCompanyId(int i3) {
        this.f25655i = i3;
    }

    public void setDeviceId(String str) {
        this.k = str;
    }

    public void setDeviceStatusInfo(DeviceStatusInfo deviceStatusInfo) {
        this.f25659o = deviceStatusInfo;
    }

    public void setDspCapability(DspCapability dspCapability) {
        this.f25660p = dspCapability;
        if (dspCapability == null) {
            this.f25640P = 0;
            return;
        }
        b.i(dspCapability.toString());
        if (dspCapability.isDspAptSupported()) {
            this.f25640P = 0;
        } else if (dspCapability.isLlAptSupported()) {
            this.f25640P = 1;
        } else {
            this.f25640P = 255;
        }
    }

    public void setEarDetectionStatus(byte b10) {
        this.f25625A = b10;
    }

    public void setFindMeStatus(byte b10, byte b11) {
        this.f25666v = b10;
        this.w = b11;
    }

    public void setGamingModeEnabled(boolean z10) {
        this.f25668z.setGamingModeEnabled(z10);
    }

    public void setIcName(String str) {
        this.f25654h = str;
    }

    public void setKeyMmiSettings(List<KeyMmiSettings> list) {
        this.f25664t = list;
    }

    public void setLchSingleDeviceId(String str) {
        this.f25656l = str;
    }

    public void setLeAddr(String str) {
        this.f25653g = str;
    }

    public void setLeName(String str) {
        this.f25652f = str;
    }

    public void setListeningModeCycle(int i3) {
        this.f25641Q = i3;
    }

    public void setLlAptBrighenessStatus(LlAptBrightnessStatus llAptBrightnessStatus) {
        LlAptBrightnessInfo llAptBrightnessInfo = this.f25639O;
        if (llAptBrightnessInfo != null) {
            llAptBrightnessInfo.updateLlAptBrighenessStatus(llAptBrightnessStatus);
        }
    }

    public void setLlAptBrightnessInfo(LlAptBrightnessInfo llAptBrightnessInfo) {
        this.f25639O = llAptBrightnessInfo;
    }

    public void setLlAptStatus(byte b10) {
        this.f25636L = b10;
    }

    public void setLlaptBasicInfo(LlAptBasicInfo llAptBasicInfo) {
        this.f25637M = llAptBasicInfo;
        if (llAptBasicInfo != null) {
            this.f25636L = llAptBasicInfo.getStatus();
        }
    }

    public void setLlaptScenarioChooseInfo(LlAptScenarioGroupInfo llAptScenarioGroupInfo) {
        this.f25638N = llAptScenarioGroupInfo;
    }

    public void setLockButtonStatus(byte b10) {
        this.f25627C = b10;
    }

    public void setModelId(int i3) {
        this.j = i3;
    }

    public void setMotorFeature(byte b10) {
        this.f25626B.setMotorFeature(b10);
    }

    public boolean setMotorStatus(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        this.f25626B.setMotorStatus(bArr[0]);
        return true;
    }

    public void setPackageId(byte b10) {
        this.f25649b = b10;
    }

    public void setPrimaryUiOtaVersion(ImageVersionInfo imageVersionInfo) {
        this.V = imageVersionInfo;
    }

    public void setRchSingleDeviceId(String str) {
        this.f25657m = str;
    }

    public void setRwsBudSide(byte b10) {
        getDeviceStatusInfo0().setRwsBudSide(b10);
    }

    public void setRwsChannel(byte b10) {
        getDeviceStatusInfo0().setRwsPrimaryChannel((byte) ((b10 & Mmi.AU_MMI_START_ROLESWAP) >> 4));
        getDeviceStatusInfo0().setSecondaryRwsChannel((byte) (b10 & 15));
    }

    public void setRwsDefaultChannel(byte b10, byte b11) {
        getDeviceStatusInfo0().setRwsDefaultChannel(b10, b11);
    }

    public void setRwsDefaultRole(byte b10) {
        getDeviceStatusInfo0().setRwsDefaultRole(b10);
    }

    public void setRwsKeyMmiSettings(List<KeyMmiSettings> list) {
        this.f25665u = list;
    }

    public void setRwsState(byte b10) {
        getDeviceStatusInfo0().setRwsState(b10);
    }

    public void setSpatialAudioMode(byte b10) {
        this.f25646W = b10;
    }

    public void setSpecialAncGroup(AncGroup ancGroup) {
        this.f25633I = ancGroup;
    }

    public void setSppOtaSupported(boolean z10) {
        this.f25645U = z10;
    }

    public void setSupportedCallStatus(byte[] bArr) {
        this.f25663s = bArr;
    }

    public void setSupportedClickType(byte[] bArr) {
        this.f25662r = bArr;
    }

    public void setSupportedMmi(byte[] bArr) {
        this.f25661q = bArr;
    }

    public boolean setVibrationStatus(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        this.f25626B.setVibrationStatus(bArr[0]);
        return true;
    }

    public void setVolumeLevelInfo(int i3, int i10) {
        this.x = i3;
        this.f25667y = i10;
    }

    public void setVpLanguage(VpLanguage vpLanguage) {
        this.f25644T = vpLanguage;
    }

    public void setVpVolumeInfo(VpVolumeInfo vpVolumeInfo) {
        this.f25643S = vpVolumeInfo;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceInfo{");
        sb2.append(String.format("\n\tCI%04XPI%04XCSV%04XESV%04X", Byte.valueOf(this.f25648a), Byte.valueOf(this.f25649b), Integer.valueOf(this.c), Integer.valueOf(this.f25650d)));
        String str = this.f25652f;
        String str2 = this.f25653g;
        String str3 = this.f25651e;
        StringBuilder sbO = androidx.media3.common.d.o("\n\tLE=", str, "(", str2, "), BR/EDR=");
        sbO.append(str3);
        sb2.append(sbO.toString());
        Locale locale = Locale.US;
        sb2.append("\n\tlisteningMode: state=" + ((int) getListeningModeState()));
        if (isListeningModeCycleSupported()) {
            sb2.append(", cycle=" + this.f25641Q);
        }
        if (isAncSupported()) {
            boolean zIsAncEnabledOld = isAncEnabledOld();
            AncGroup ancGroup = this.f25632H;
            sb2.append("\n\tANC: enabled=" + zIsAncEnabledOld + ", group=" + (ancGroup != null ? ancGroup.toString() : ""));
        }
        if (isAptSupported()) {
            sb2.append(String.format(locale, "\n\tAPT: enabled=%b, NR=%b,type=0x%02X,toggleType=%b", Boolean.valueOf(isAptEnabled()), Boolean.valueOf(this.f25629E), Integer.valueOf(this.f25640P), Boolean.valueOf(isAptTypeToggleSupported())));
            if (this.f25640P == 1) {
                LlAptBasicInfo llAptBasicInfo = this.f25637M;
                androidx.media3.common.d.A("\n\t\tllaptBasicInfo=", llAptBasicInfo != null ? llAptBasicInfo.toString() : "", sb2);
            }
        }
        if (isSpatialAudioSupported()) {
            sb2.append(String.format("\n\tspatialAudioMode=0x%02X", Byte.valueOf(this.f25646W)));
        }
        sb2.append("\n\tfindMe: L=" + isLeftBudFindMeEnabled() + ", R=" + isRightBudFindMeEnabled());
        sb2.append("\n\tvolume=" + this.x + "/" + this.f25667y);
        sb2.append(String.format("\n\tearDetectionStatus=0x%02X", Byte.valueOf(this.f25625A)));
        sb2.append(String.format("\n\tmLockButtonStatus=0x%02X", Byte.valueOf(this.f25627C)));
        sb2.append("\n\tsppOtaSupported= " + this.f25645U);
        RwsInfo rwsInfoWrapperRwsInfo = wrapperRwsInfo();
        if (rwsInfoWrapperRwsInfo != null) {
            androidx.media3.common.d.A("\n\trwsInfo= ", rwsInfoWrapperRwsInfo.toString(), sb2);
        }
        if (isChargingCaseSupported()) {
            androidx.media3.common.d.A("\n\tchargingCaseAddress= ", this.f25647X, sb2);
        }
        if (isGamingModeEqSupported()) {
            androidx.media3.common.d.A("\n\t", this.f25668z.toString(), sb2);
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public void updateListeningModeStatus(a aVar) {
        byte b10 = aVar.f25522a;
        this.f25642R = b10;
        if (b10 == 3) {
            this.f25635K = (byte) 0;
            this.f25631G = (byte) 0;
            this.f25636L = (byte) 1;
            LlAptBasicInfo llAptBasicInfo = this.f25637M;
            if (llAptBasicInfo != null) {
                llAptBasicInfo.setActiveGroupIndex(aVar.f25523b);
            }
            setAptFeatureType(1);
            return;
        }
        if (b10 == 1) {
            this.f25635K = (byte) 1;
            this.f25631G = (byte) 0;
            this.f25636L = (byte) 0;
            setAptFeatureType(0);
            return;
        }
        if (b10 == 2) {
            this.f25635K = (byte) 0;
            this.f25631G = (byte) 1;
            AncGroup ancGroup = this.f25632H;
            if (ancGroup != null) {
                ancGroup.setActiveGroupIndex(aVar.f25523b);
            }
            this.f25636L = (byte) 0;
            return;
        }
        if (b10 != 4) {
            this.f25635K = (byte) 0;
            this.f25631G = (byte) 0;
            this.f25636L = (byte) 0;
            return;
        }
        this.f25635K = (byte) 1;
        this.f25631G = (byte) 1;
        AncGroup ancGroup2 = this.f25633I;
        if (ancGroup2 != null) {
            ancGroup2.setActiveGroupIndex(aVar.f25523b);
        }
        this.f25636L = (byte) 0;
        setAptFeatureType(0);
    }

    public void updateLowLatencyInfo(com.realsil.sdk.bbpro.e.a aVar) {
        this.f25668z.updateLowLatencyInfo(aVar);
    }

    public void updateLowLatencyLevelReport(com.realsil.sdk.bbpro.e.b bVar) {
        this.f25668z.updateLowLatencyLevelReport(bVar);
    }

    public boolean updateMotoParameters(byte[] bArr) {
        return this.f25626B.updateParameters(bArr);
    }

    public RwsInfo wrapperRwsInfo() {
        return isBudInfoReqSupported() ? getDeviceStatusInfo().toRwsInfo() : getDeviceStatusInfo0().toRwsInfo(this.f25648a, this.f25649b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25648a);
        parcel.writeByte(this.f25649b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25650d);
        parcel.writeString(this.f25651e);
        parcel.writeString(this.f25652f);
        parcel.writeString(this.f25653g);
        parcel.writeString(this.f25654h);
        parcel.writeInt(this.f25655i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.f25656l);
        parcel.writeString(this.f25657m);
        parcel.writeParcelable(this.f25658n, i3);
        parcel.writeParcelable(this.f25659o, i3);
        parcel.writeParcelable(this.f25660p, i3);
        parcel.writeByteArray(this.f25661q);
        parcel.writeByteArray(this.f25662r);
        parcel.writeByteArray(this.f25663s);
        parcel.writeTypedList(this.f25664t);
        parcel.writeTypedList(this.f25665u);
        parcel.writeByte(this.f25666v);
        parcel.writeByte(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.f25667y);
        parcel.writeParcelable(this.f25668z, i3);
        parcel.writeByte(this.f25625A);
        parcel.writeParcelable(this.f25626B, i3);
        parcel.writeByte(this.f25627C);
        parcel.writeParcelable(this.f25628D, i3);
        parcel.writeByte(this.f25629E ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f25630F);
        parcel.writeByte(this.f25631G);
        parcel.writeParcelable(this.f25632H, i3);
        parcel.writeParcelable(this.f25634J, i3);
        parcel.writeByte(this.f25635K);
        parcel.writeByte(this.f25636L);
        parcel.writeParcelable(this.f25637M, i3);
        parcel.writeParcelable(this.f25638N, i3);
        parcel.writeParcelable(this.f25639O, i3);
        parcel.writeInt(this.f25640P);
        parcel.writeInt(this.f25641Q);
        parcel.writeByte(this.f25642R);
        parcel.writeParcelable(this.f25643S, i3);
        parcel.writeParcelable(this.f25644T, i3);
        parcel.writeByte(this.f25645U ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.V, i3);
        parcel.writeByte(this.f25646W);
        parcel.writeString(this.f25647X);
    }

    public DeviceInfo(Parcel parcel) {
        this.c = 0;
        this.f25650d = 0;
        this.f25651e = "";
        this.f25652f = "";
        this.f25653g = "";
        this.f25654h = "";
        this.f25655i = 0;
        this.j = 0;
        this.k = "";
        this.f25656l = "";
        this.f25657m = "";
        this.f25666v = (byte) 0;
        this.w = (byte) 0;
        this.f25625A = (byte) 0;
        this.f25635K = (byte) 0;
        this.f25640P = 0;
        this.f25641Q = 0;
        this.f25642R = (byte) 0;
        this.f25647X = "";
        this.f25648a = parcel.readByte();
        this.f25649b = parcel.readByte();
        this.c = parcel.readInt();
        this.f25650d = parcel.readInt();
        this.f25651e = parcel.readString();
        this.f25652f = parcel.readString();
        this.f25653g = parcel.readString();
        this.f25654h = parcel.readString();
        this.f25655i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readString();
        this.f25656l = parcel.readString();
        this.f25657m = parcel.readString();
        this.f25658n = (DeviceStatusInfo0) parcel.readParcelable(DeviceStatusInfo0.class.getClassLoader());
        this.f25659o = (DeviceStatusInfo) parcel.readParcelable(DeviceStatusInfo.class.getClassLoader());
        this.f25660p = (DspCapability) parcel.readParcelable(DspCapability.class.getClassLoader());
        this.f25661q = parcel.createByteArray();
        this.f25662r = parcel.createByteArray();
        this.f25663s = parcel.createByteArray();
        Parcelable.Creator<KeyMmiSettings> creator = KeyMmiSettings.CREATOR;
        this.f25664t = parcel.createTypedArrayList(creator);
        this.f25665u = parcel.createTypedArrayList(creator);
        this.f25666v = parcel.readByte();
        this.w = parcel.readByte();
        this.x = parcel.readInt();
        this.f25667y = parcel.readInt();
        this.f25668z = (GamingModeInfo) parcel.readParcelable(GamingModeInfo.class.getClassLoader());
        this.f25625A = parcel.readByte();
        this.f25626B = (MotoInfo) parcel.readParcelable(MotoInfo.class.getClassLoader());
        this.f25627C = parcel.readByte();
        this.f25628D = (AptVolumeInfo) parcel.readParcelable(AptVolumeInfo.class.getClassLoader());
        this.f25629E = parcel.readByte() != 0;
        this.f25630F = parcel.readInt();
        this.f25631G = parcel.readByte();
        this.f25632H = (AncGroup) parcel.readParcelable(AncGroup.class.getClassLoader());
        this.f25634J = (AncScenarioGroupInfo) parcel.readParcelable(AncScenarioGroupInfo.class.getClassLoader());
        this.f25635K = parcel.readByte();
        this.f25636L = parcel.readByte();
        this.f25637M = (LlAptBasicInfo) parcel.readParcelable(LlAptBasicInfo.class.getClassLoader());
        this.f25638N = (LlAptScenarioGroupInfo) parcel.readParcelable(LlAptScenarioGroupInfo.class.getClassLoader());
        this.f25639O = (LlAptBrightnessInfo) parcel.readParcelable(LlAptBrightnessInfo.class.getClassLoader());
        this.f25640P = parcel.readInt();
        this.f25641Q = parcel.readInt();
        this.f25642R = parcel.readByte();
        this.f25643S = (VpVolumeInfo) parcel.readParcelable(VpVolumeInfo.class.getClassLoader());
        this.f25644T = (VpLanguage) parcel.readParcelable(VpLanguage.class.getClassLoader());
        this.f25645U = parcel.readByte() != 0;
        this.V = (ImageVersionInfo) parcel.readParcelable(ImageVersionInfo.class.getClassLoader());
        this.f25646W = parcel.readByte();
        this.f25647X = parcel.readString();
    }
}
