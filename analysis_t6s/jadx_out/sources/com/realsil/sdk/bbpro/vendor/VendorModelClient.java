package com.realsil.sdk.bbpro.vendor;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.DspConfig;
import com.realsil.sdk.bbpro.apt.AptVolumeInfo;
import com.realsil.sdk.bbpro.apt.SetAptVolumeReq;
import com.realsil.sdk.bbpro.authentication.AuthenticationConfigure;
import com.realsil.sdk.bbpro.b.c;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClient;
import com.realsil.sdk.bbpro.internal.UserTask;
import com.realsil.sdk.bbpro.j.d;
import com.realsil.sdk.bbpro.llapt.LlAptBasicInfo;
import com.realsil.sdk.bbpro.model.AncGroup;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.profile.MmiReq;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class VendorModelClient extends com.realsil.sdk.bbpro.vendor.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile VendorModelClient f25796n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends UserTask {
        public a(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            DeviceInfo vendorDeviceInfo = VendorModelClient.this.getVendorDeviceInfo();
            if (vendorDeviceInfo.isListeningModeReportSupported()) {
                F6.b.j("load listening mode status", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.queryListeningModeStatus().code != 0) {
                    stopSubTask();
                    F6.b.k("queryListeningModeStatus failed");
                    return;
                }
                waitTaskComplete();
            }
            if (vendorDeviceInfo.isListeningModeCycleSupported()) {
                F6.b.j("getListeningModeCycle", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.getListeningModeCycle().code != 0) {
                    stopSubTask();
                    F6.b.k("getListeningModeCycle failed");
                    return;
                }
                waitTaskComplete();
            }
            if (vendorDeviceInfo.isAptTypeToggleSupported()) {
                F6.b.j("load apt type", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.queryAptType().code != 0) {
                    stopSubTask();
                    F6.b.k("queryAptType failed");
                    return;
                } else {
                    waitTaskComplete();
                    vendorDeviceInfo = VendorModelClient.this.getVendorDeviceInfo();
                }
            }
            if (vendorDeviceInfo.getAptFeatureType() == 0) {
                F6.b.j("load dsp-apt status", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.getStatus((byte) 3).code != 0) {
                    stopSubTask();
                    F6.b.k("get STATUS_INDEX_APT_STATUS failed");
                    return;
                }
                waitTaskComplete();
            } else if (vendorDeviceInfo.getAptFeatureType() == 1) {
                F6.b.j("load ll-apt status", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.queryLlApt((byte) 1).code != 0) {
                    stopSubTask();
                    F6.b.k("get LLAPT_BASIC_INFO failed");
                    return;
                }
                waitTaskComplete();
            } else {
                F6.b.d("un-supported AptFeatureType=" + vendorDeviceInfo.getAptFeatureType());
            }
            if (vendorDeviceInfo.isAncSupported()) {
                F6.b.j("load anc status and anc group", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.queryAnc((byte) 0).code != 0) {
                    stopSubTask();
                    F6.b.k("get ANC_QUERY_TYPE_BASIC_INFO failed");
                    return;
                }
                waitTaskComplete();
            }
            if (vendorDeviceInfo.isAncAndDspAptListeningModeSupported() && vendorDeviceInfo.isSpecialAncScenarioSupported()) {
                F6.b.j("load anc+dsp apt status and anc+dsp apt group", ModelClient.DBG);
                startSubTask(false);
                if (VendorModelClient.this.querySpecialAnc((byte) 0).code != 0) {
                    stopSubTask();
                    F6.b.k("querySpecialAnc failed");
                    return;
                }
                waitTaskComplete();
            }
            VendorModelClient.this.a(40);
            VendorModelClient.this.removeTask(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends UserTask {
        public b(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            F6.b.j("load RWS default role", ModelClient.VDBG);
            startSubTask(false);
            if (VendorModelClient.this.f25546a.getStatus((byte) 5).code != 0) {
                stopSubTask();
                F6.b.k("get STATUS_INDEX_RWS_DEFAULT_ROLE failed");
                return;
            }
            waitTaskComplete();
            DeviceInfo deviceInfo = VendorModelClient.this.getDeviceInfo();
            if (com.realsil.sdk.bbpro.j.b.a(deviceInfo.getChipId(), deviceInfo.getPackageId()) || com.realsil.sdk.bbpro.j.b.a(deviceInfo.getChipId())) {
                F6.b.j("load RWS bud side", ModelClient.VDBG);
                if (VendorModelClient.this.f25546a.getStatus((byte) 13).code != 0) {
                    stopSubTask();
                    F6.b.k("get STATUS_INDEX_RWS_BUD_SIDE failed");
                    return;
                }
                waitTaskComplete();
            } else {
                F6.b.j("load RWS default channel", ModelClient.VDBG);
                if (VendorModelClient.this.f25546a.getStatus((byte) 12).code != 0) {
                    stopSubTask();
                    F6.b.k("get RWS_DEFAULT_CHANNEL failed");
                    return;
                }
                waitTaskComplete();
            }
            F6.b.j("load RWS state", ModelClient.VDBG);
            if (VendorModelClient.this.f25546a.getStatus((byte) 0).code != 0) {
                stopSubTask();
                F6.b.k("get RWS_STATE failed");
                return;
            }
            waitTaskComplete();
            F6.b.j("load battery", ModelClient.VDBG);
            if (VendorModelClient.this.f25546a.getStatus((byte) 2).code != 0) {
                stopSubTask();
                F6.b.k("get BATTERY_STATUS failed");
            } else {
                waitTaskComplete();
                VendorModelClient.this.a(39);
                VendorModelClient.this.removeTask(this);
            }
        }
    }

    public VendorModelClient(Context context, String str) {
        super(context, str);
        this.deviceAddress = str;
    }

    @Deprecated
    public static VendorModelClient getInstance() {
        if (f25796n != null) {
            return f25796n;
        }
        F6.b.k("please call setup(Context, BeeProManager) first");
        return null;
    }

    @Deprecated
    public static void initialize(Context context) {
        if (f25796n == null) {
            synchronized (VendorModelClient.class) {
                try {
                    if (f25796n == null) {
                        f25796n = new VendorModelClient(context.getApplicationContext(), "");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public BeeError aptVolumeDown() {
        int aptVolumeVersion = getDeviceInfo().getAptVolumeVersion();
        if (aptVolumeVersion == 1) {
            return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN);
        }
        if (aptVolumeVersion != 2) {
            return new BeeError(49);
        }
        AptVolumeInfo aptVolumeInfo = getDeviceInfo().getAptVolumeInfo();
        if (aptVolumeInfo != null) {
            int mainVolumeLevel = aptVolumeInfo.getMainVolumeLevel() - 1;
            return mainVolumeLevel < 0 ? new BeeError(17) : sendAppReq(new SetAptVolumeReq.Builder(aptVolumeVersion, (byte) 0).volumeLevel(mainVolumeLevel & 15).build());
        }
        F6.b.d("please call GetAptVolumeReq first");
        return new BeeError(17);
    }

    public BeeError aptVolumeUp() {
        int aptVolumeVersion = getDeviceInfo().getAptVolumeVersion();
        if (aptVolumeVersion == 1) {
            return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_UP);
        }
        if (aptVolumeVersion != 2) {
            return new BeeError(49);
        }
        AptVolumeInfo aptVolumeInfo = getDeviceInfo().getAptVolumeInfo();
        if (aptVolumeInfo != null) {
            int mainVolumeLevel = aptVolumeInfo.getMainVolumeLevel() + 1;
            return mainVolumeLevel > aptVolumeInfo.getMainMaxVolumeLevel() ? new BeeError(17) : sendAppReq(new SetAptVolumeReq.Builder(aptVolumeVersion, (byte) 0).volumeLevel(mainVolumeLevel & 15).build());
        }
        F6.b.d("please call GetAptVolumeReq first");
        return new BeeError(17);
    }

    public BeeError assignAptType(int i3) {
        return sendAppReq(new c.b(i3).a());
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError authentication() {
        return super.authentication();
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void autoAuth() {
        super.autoAuth();
    }

    public BeeError checkVibration() {
        return sendVendorCommand(CommandFactory.fromCommandId(1814));
    }

    public BeeError createConnection(byte b10, byte b11, byte[] bArr) {
        byte[] bArr2 = new byte[8];
        bArr2[0] = (byte) (b10 & 255);
        bArr2[1] = (byte) (b11 & 255);
        if (bArr != null && bArr.length == 6) {
            System.arraycopy(bArr, 0, bArr2, 2, 6);
        }
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(2, bArr2));
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public void destroy() {
        super.destroy();
        f25796n = null;
    }

    public BeeError disableAnc() {
        BeeError anc = setAnc((byte) 0, 0);
        if (anc.code == 0) {
            this.f25797e = false;
        }
        return anc;
    }

    public BeeError disconnect(byte[] bArr, byte b10) {
        byte[] bArr2 = new byte[7];
        if (bArr != null && bArr.length == 6) {
            System.arraycopy(bArr, 0, bArr2, 0, 6);
        }
        bArr2[6] = (byte) (b10 & 255);
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(3, bArr2));
    }

    @Deprecated
    public BeeError enableAnc(int i3) {
        return enableAncScenario(i3);
    }

    public BeeError enableAncScenario(int i3) {
        DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo == null) {
            return new BeeError(16);
        }
        if (!deviceInfo.isListeningModeReportSupported()) {
            return setAnc((byte) 1, i3);
        }
        byte[] bArr = new byte[2];
        if (deviceInfo.getListeningModeState() == 4) {
            bArr[0] = 4;
        } else {
            bArr[0] = 2;
        }
        bArr[1] = (byte) (i3 & 255);
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3131, bArr).eventId(3131).build());
    }

    public BeeError enableAptScenario(int i3) {
        DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo == null) {
            return new BeeError(16);
        }
        return deviceInfo.isListeningModeReportSupported() ? sendVendorCommand(new Command.Builder().writeType(2).packet(3131, new byte[]{3, (byte) (i3 & 255)}).eventId(3131).build()) : setLlApt((byte) 1, i3);
    }

    public BeeError getAptNrStatus() {
        return getStatus((byte) 6);
    }

    public BeeError getBudInfo() {
        DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo == null) {
            return new BeeError(16);
        }
        return deviceInfo.isBudInfoReqSupported() ? sendVendorCommand(CommandFactory.fromCommandId(33)) : execute(new b(0, ModelClient.UUID_QUERY_BUD_INFO));
    }

    public BeeError getChargingCaseBtAddress() {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(33030, new byte[0]).eventId(33030).build());
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ DeviceInfo getDeviceInfo() {
        return super.getDeviceInfo();
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ DspConfig getDspConfig() {
        return super.getDspConfig();
    }

    public BeeError getEarDetectionStatus() {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(3586, null));
    }

    public BeeError getFindMeStatus() {
        return getStatus((byte) 9);
    }

    public BeeError getGamingModeState() {
        return getGamingModeStatus();
    }

    public BeeError getGamingModeStatus() {
        return sendAppReq(new d.b().a());
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError getKeyMmiMap() {
        return super.getKeyMmiMap();
    }

    @Deprecated
    public BeeError getLanguage() {
        return getVpLanguage();
    }

    public BeeError getListeningModeCycle() {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3116, null).eventId(3116).build());
    }

    public BeeError getLockButtonState() {
        return getStatus((byte) 8);
    }

    public BeeError getMotorModeParameters() {
        return sendVendorCommand(CommandFactory.fromCommandId(1815));
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError getRwsKeyMmiMap() {
        return super.getRwsKeyMmiMap();
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError getStatus(byte b10) {
        return super.getStatus(b10);
    }

    public BeeError getSupportedCallStatus() {
        return sendVendorCommand(CommandFactory.fromCommandId(1794));
    }

    public BeeError getSupportedClickType() {
        return sendVendorCommand(CommandFactory.fromCommandId(1793));
    }

    public BeeError getSupportedMmiList() {
        return sendVendorCommand(CommandFactory.fromCommandId(1792));
    }

    public BeeError getVibratorStatus() {
        return sendVendorCommand(CommandFactory.fromCommandId(1811));
    }

    public BeeError getVolume() {
        return getStatus((byte) -95);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError getVpLanguage() {
        return super.getVpLanguage();
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ boolean isDeviceAuthenticationVerified() {
        return super.isDeviceAuthenticationVerified();
    }

    public BeeError playRingtoneDuringSoundPressCalibration() {
        return sendVendorCommand(CommandFactory.fromCommandId(2832));
    }

    @Override // com.realsil.sdk.bbpro.vendor.a, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processAckPacket(AckPacket ackPacket) {
        return super.processAckPacket(ackPacket);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        return super.processEventPacket(transportLayerPacket);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processStatusReport(byte b10, byte[] bArr) {
        return super.processStatusReport(b10, bArr);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError queryAnc(byte b10) {
        return super.queryAnc(b10);
    }

    public BeeError queryAptBasicInfo2() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return new BeeError(16);
        }
        if (vendorDeviceInfo.getAptFeatureType() == 0) {
            return getStatus((byte) 3);
        }
        if (vendorDeviceInfo.getAptFeatureType() == 1) {
            return queryLlApt((byte) 1);
        }
        return new BeeError(48, "not support AptFeatureType=" + vendorDeviceInfo.getAptFeatureType());
    }

    public BeeError queryAptType() {
        return sendVendorCommand(AbstractC1141j.h(2).packet(3133, new byte[]{0}).eventId(3133).build());
    }

    public BeeError queryListeningModeInfo() {
        return getVendorDeviceInfo() == null ? new BeeError(16) : execute(new a(0, ModelClient.UUID_QUERY_LISTENING_MODE_INFO));
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError queryListeningModeStatus() {
        return super.queryListeningModeStatus();
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError queryLlApt(byte b10) {
        return super.queryLlApt(b10);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError querySpecialAnc(byte b10) {
        return super.querySpecialAnc(b10);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError sendMmiReq(byte b10) {
        return super.sendMmiReq(b10);
    }

    public BeeError setAnc(byte b10, int i3) {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3105, new byte[]{b10, (byte) (i3 & 255)}).eventId(3105).build());
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void setChargingCaseCallback(ChargingCaseCallback chargingCaseCallback) {
        super.setChargingCaseCallback(chargingCaseCallback);
    }

    public BeeError setFindMeState(byte b10, byte b11) {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(1798, new byte[]{b10, b11}));
    }

    public BeeError setKeyMmiMap(byte[] bArr) {
        return setKeyMmiMap(false, bArr);
    }

    @Deprecated
    public BeeError setLanguage(byte b10) {
        return setVpLanguage(b10);
    }

    public BeeError setListeningMode(byte b10) {
        DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo == null) {
            return new BeeError(16);
        }
        if (!deviceInfo.isListeningModeReportSupported()) {
            if (b10 != 0) {
                if (b10 == 2) {
                    return a(deviceInfo);
                }
                return (b10 == 1 || b10 == 3) ? b(deviceInfo) : new BeeError(48);
            }
            if (deviceInfo.isAptEnabled()) {
                F6.b.j("disable APT", ModelClient.VDBG);
                return c();
            }
            if (deviceInfo.isAncEnabledOld()) {
                F6.b.j("disable ANC", ModelClient.VDBG);
                return disableAnc();
            }
            F6.b.e("ANC & APT are all OFF", ModelClient.VDBG);
            return new BeeError(48);
        }
        byte[] bArr = new byte[2];
        if (b10 == 0) {
            bArr[0] = 0;
        } else if (b10 == 2) {
            F6.b.j("enable ANC", ModelClient.VDBG);
            AncGroup ancGroup = deviceInfo.getAncGroup();
            int activeGroupIndex = ancGroup != null ? ancGroup.getActiveGroupIndex() : 0;
            bArr[0] = 2;
            bArr[1] = (byte) (activeGroupIndex & 255);
        } else if (b10 == 1) {
            F6.b.j("enable DSP APT", ModelClient.VDBG);
            bArr[0] = 1;
        } else if (b10 == 3) {
            F6.b.j("enable LL-APT", ModelClient.VDBG);
            if (deviceInfo.getAptFeatureType() == 1) {
                LlAptBasicInfo llaptBasicInfo = deviceInfo.getLlaptBasicInfo();
                int activeGroupIndex2 = llaptBasicInfo != null ? llaptBasicInfo.getActiveGroupIndex() : 0;
                bArr[0] = 3;
                bArr[1] = (byte) (activeGroupIndex2 & 255);
            } else {
                bArr[0] = 1;
            }
        } else {
            if (b10 != 4) {
                return new BeeError(48);
            }
            F6.b.j("enable ANC + DSP APT", ModelClient.VDBG);
            AncGroup specialAncGroup = deviceInfo.getSpecialAncGroup();
            int activeGroupIndex3 = specialAncGroup != null ? specialAncGroup.getActiveGroupIndex() : 0;
            bArr[0] = 4;
            bArr[1] = (byte) (activeGroupIndex3 & 255);
        }
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3131, bArr).eventId(3131).build());
    }

    public BeeError setListeningModeCycle(byte b10) {
        return sendVendorCommand(AbstractC1141j.h(2).packet(3115, new byte[]{b10}).eventId(3115).build());
    }

    public BeeError setLlApt(byte b10, int i3) {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(3107, new byte[]{b10, (byte) (i3 & 255)}));
    }

    public BeeError setLowLatencyLevel(int i3) {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3588, new byte[]{(byte) (i3 & 255)}).eventId(3586).build());
    }

    public BeeError setVibratorDisable() {
        return sendVendorCommand(CommandFactory.fromCommandId(1809));
    }

    public BeeError setVibratorEnable() {
        return sendVendorCommand(CommandFactory.fromCommandId(1808));
    }

    public BeeError setVibratorModeParameters(int i3, int i10, int i11) {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(1812, new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) (i11 & 255)}));
    }

    public BeeError setVolume(int i3) {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(522, new byte[]{(byte) (i3 & 255)}));
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError setVpLanguage(byte b10) {
        return super.setVpLanguage(b10);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void setupAuthenticationConfigure(AuthenticationConfigure authenticationConfigure) {
        super.setupAuthenticationConfigure(authenticationConfigure);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void startAuthLock(boolean z10) {
        super.startAuthLock(z10);
    }

    public BeeError stopVibration() {
        return sendVendorCommand(CommandFactory.fromCommandId(1813));
    }

    public BeeError test() {
        return !isDeviceAuthenticationVerified() ? new BeeError(34) : new BeeError(0);
    }

    public BeeError toggleAptNr() {
        return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH);
    }

    public BeeError toggleChargingCaseAdvertising(boolean z10, byte b10) {
        byte[] bArr = new byte[2];
        if (z10) {
            bArr[0] = 1;
        }
        bArr[1] = b10;
        return sendVendorCommand(new Command.Builder().writeType(2).packet(33026, bArr).build());
    }

    public BeeError toggleEarDetectionStatus() {
        return sendAppReq(new MmiReq.Builder(Mmi.AU_MMI_LIGHT_SENSOR_ON_OFF).build());
    }

    public BeeError toggleGamingMode() {
        return sendMmiReq((byte) -128);
    }

    public BeeError toggleLockButton() {
        return sendMmiReq((byte) -94);
    }

    public BeeError toggleVibratorAndVp() {
        return sendVendorCommand(CommandFactory.fromCommandId(1810));
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void updateAuthLock(byte b10) {
        super.updateAuthLock(b10);
    }

    public BeeError volumeDown() {
        return sendMmiReq((byte) 49);
    }

    public BeeError volumeUp() {
        return sendMmiReq((byte) 48);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void waitAuthLockComplete() {
        super.waitAuthLockComplete();
    }

    public final BeeError a(DeviceInfo deviceInfo) {
        F6.b.j("enable ANC", ModelClient.VDBG);
        AncGroup ancGroup = deviceInfo.getAncGroup();
        return setAnc((byte) 1, ancGroup != null ? ancGroup.getActiveGroupIndex() : 0);
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ BeeError authentication(AuthenticationConfigure authenticationConfigure) {
        return super.authentication(authenticationConfigure);
    }

    public final BeeError b(DeviceInfo deviceInfo) {
        if (deviceInfo.isAptEnabled()) {
            return new BeeError(48, "APT has already enabled");
        }
        F6.b.j("enable APT", ModelClient.VDBG);
        if (deviceInfo.getAptFeatureType() != 1) {
            return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH);
        }
        LlAptBasicInfo llaptBasicInfo = deviceInfo.getLlaptBasicInfo();
        return setLlApt((byte) 1, llaptBasicInfo != null ? llaptBasicInfo.getActiveGroupIndex() : 0);
    }

    public final BeeError c() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return new BeeError(16);
        }
        if (!vendorDeviceInfo.isAptEnabled()) {
            return new BeeError(48, "APT has already disabled");
        }
        if (vendorDeviceInfo.getAptFeatureType() != 1) {
            return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH);
        }
        BeeError llApt = setLlApt((byte) 0, 0);
        if (llApt.code == 0) {
            this.f25798f = false;
        }
        return llApt;
    }

    public BeeError setKeyMmiMap(boolean z10, byte[] bArr) {
        return sendVendorCommand(z10 ? CommandFactory.fromCommandIdWithParameters(1801, bArr) : CommandFactory.fromCommandIdWithParameters(1796, bArr));
    }

    @Override // com.realsil.sdk.bbpro.vendor.a
    public /* bridge */ /* synthetic */ void waitAuthLockComplete(long j) {
        super.waitAuthLockComplete(j);
    }
}
