package com.realsil.sdk.bbpro.equalizer;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.DspConfig;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClient;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.model.DspParams;
import com.th3rdwave.safeareacontext.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends ModelClient {
    public static final int FS_441K = 44100;
    public static final int FS_48K = 48000;
    public static final int FS_96K = 96000;
    public static final UUID UUID_EQ_QUERY_BASIC_INFO = p254u6.b.b(769);
    public static final UUID UUID_EQ_QUERY_MIC_BASIC_INFO = p254u6.b.b(770);
    public static final UUID UUID_SET_EQ_INDEX_PARAMETER = p254u6.b.b(771);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DspConfig f25503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EqInfo f25504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f25505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f25506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25507i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25508l;

    public e(Context context, String str) {
        super(context, str);
        this.f25505g = (byte) 0;
        this.f25507i = 0;
        this.j = 1;
        this.k = 2;
        this.f25508l = 0;
        getDspConfig();
    }

    public final int a(double d10) {
        int i3 = (int) d10;
        if (i3 < -12) {
            i3 = -12;
        }
        if (i3 > 12) {
            return 12;
        }
        return i3;
    }

    public final boolean b(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        if (toAckId != 523) {
            if (toAckId == 524) {
                if (status != 0) {
                    updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, status);
                    a(status, new EqEntryIndex(1, 0, 0, 3));
                }
                return true;
            }
            if (toAckId == 528) {
                if (status != 0) {
                    if (ModelClient.VDBG) {
                        F6.b.i(String.format("queryEqBasicInfo failed: 0x%02X", Byte.valueOf(status)));
                    }
                    updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                }
                return true;
            }
            if (toAckId == 532) {
                a(status);
                return true;
            }
            if (toAckId != 3587) {
                switch (toAckId) {
                    case 512:
                        if (status != 0) {
                            int i3 = this.f25508l;
                            int i10 = this.j;
                            if ((i3 & i10) == i10) {
                                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                                a(status, this.f25505g);
                            }
                            int i11 = this.f25508l;
                            int i12 = this.k;
                            if ((i11 & i12) == i12) {
                                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                                updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, status);
                                a(status, 0, 0);
                            }
                        }
                        this.f25508l = this.f25507i;
                        return true;
                    case 513:
                        if (ModelClient.VDBG) {
                            F6.b.i(String.format("onEnableAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                        }
                        if (status == 0) {
                            if (ModelClient.VDBG) {
                                F6.b.i("automate to query eq state after enable eq");
                            }
                            queryEqState();
                        } else {
                            a(status, this.f25505g);
                        }
                        return true;
                    case 514:
                        if (ModelClient.VDBG) {
                            F6.b.i(String.format("onDisableAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                        }
                        if (status == 0) {
                            if (ModelClient.VDBG) {
                                F6.b.i("automate to query eq state after disable eq");
                            }
                            queryEqState();
                        } else {
                            a(status, this.f25505g);
                        }
                        return true;
                    case 515:
                        updateUserTasks(UUID_SET_EQ_INDEX_PARAMETER, status);
                        return true;
                    case 516:
                        if (status != 0) {
                            a(status, (EqIndex) null);
                        }
                        return true;
                    case 517:
                        a(status, 0);
                        return true;
                    case 518:
                        if (status != 0) {
                            if (ModelClient.VDBG) {
                                F6.b.i(String.format("onGetAudioEqIndexResponse: 0x%02X", Byte.valueOf(status)));
                            }
                            updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                            a(status, new EqEntryIndex(0, 0, 0, 3));
                        }
                        return true;
                    default:
                        return false;
                }
            }
            if (getEqSpecVersion() <= 3) {
                if (status != 0) {
                    updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                    a(status, new EqEntryIndex(0, 1, 0, 3));
                }
                return true;
            }
        }
        a(status, 1);
        return true;
    }

    public byte[] calculateEq(AudioEq audioEq) {
        return calculateEq(EqUtils.wrapperFs(audioEq.getSampleRate()), audioEq.getGlobalGain(), audioEq.getStageNum(), audioEq.getGains(), audioEq.getFreq(), audioEq.getQ(), audioEq.getBiquadType());
    }

    public List calculateEqWrapper(AudioEq audioEq) {
        return calculateEqWrapper(audioEq.getGlobalGain(), audioEq.getStageNum(), audioEq.getGains(), audioEq.getFreq(), audioEq.getQ(), audioEq.getBiquadType());
    }

    public AudioEq decodeAudioEq(byte[] bArr) {
        return decodeAudioEq((byte) 3, bArr, bArr.length);
    }

    public DspConfig getDspConfig() {
        if (this.f25503e == null) {
            this.f25503e = new DspConfig();
        }
        return this.f25503e;
    }

    public EqInfo getEqInfo() {
        if (this.f25504f == null) {
            this.f25504f = new EqInfo();
        }
        return this.f25504f;
    }

    public int getEqMechanism() {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion >= 4) {
            return 2;
        }
        return eqSpecVersion >= 1 ? 1 : 0;
    }

    public int getEqSpecVersion() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return 0;
        }
        return vendorDeviceInfo.getEqSpecVersion();
    }

    public boolean isAncEnabled() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isAncEnabled();
    }

    public boolean isAncEqSupported() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isAncEqConfigureSupported();
    }

    public boolean isEqEnabled() {
        return this.f25505g == 1;
    }

    public boolean isEqIndexFeatureSupported() {
        return true;
    }

    public boolean isEqOnOffSupported() {
        return getEqSpecVersion() < 4;
    }

    public boolean isGamingModeEnabled() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.getGamingModeInfo().isGamingModeEnabled();
    }

    public boolean isGamingModeEqFeatureSupported() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isGamingModeEqSupported();
    }

    public boolean isGamingModeSupported() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isGamingModeSupported();
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processAckPacket(AckPacket ackPacket) {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion == 0) {
            return a(ackPacket);
        }
        return eqSpecVersion >= 1 ? b(ackPacket) : a(ackPacket);
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public void processDeviceInfoChanged(DeviceInfo deviceInfo, int i3) {
        super.processDeviceInfoChanged(deviceInfo, i3);
        if (i3 == 21) {
            boolean z10 = getEqInfo().gamingModeEnabled != deviceInfo.getGamingModeInfo().isGamingModeEnabled();
            getEqInfo().setGamingModeEnabled(deviceInfo.getGamingModeInfo().isGamingModeEnabled());
            updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
            if (z10) {
                a(deviceInfo.isGamingModeEnabled());
            }
        }
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion == 0) {
            return a(transportLayerPacket);
        }
        return eqSpecVersion >= 1 ? b(transportLayerPacket) : a(transportLayerPacket);
    }

    public BeeError queryEqState() {
        this.f25508l |= this.j;
        return sendAppReq(new GetEqInfoReq.Builder((byte) 0).build());
    }

    public EqWrapper wrapperAudioEq(AudioEq audioEq) {
        List<EqWrapper> listCalculateEqWrapper = calculateEqWrapper(audioEq.getGlobalGain(), audioEq.getStageNum(), audioEq.getGains(), audioEq.getFreq(), audioEq.getQ(), audioEq.getBiquadType());
        if (listCalculateEqWrapper != null && listCalculateEqWrapper.size() > 0) {
            for (EqWrapper eqWrapper : listCalculateEqWrapper) {
                if (eqWrapper.sampleRate == audioEq.getSampleRate()) {
                    return eqWrapper;
                }
            }
        }
        return null;
    }

    public final boolean a(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        switch (toAckId) {
            case 516:
                updateUserTasks(UUID_SET_EQ_INDEX_PARAMETER, status);
                return true;
            case 517:
                if (status != 0) {
                    if (ModelClient.VDBG) {
                        F6.b.i(String.format("onGetAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                    }
                    a(status, (byte) 0, (byte[]) null);
                }
                return true;
            case 518:
                if (ModelClient.VDBG) {
                    F6.b.i(String.format("onClearAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                }
                List<MCB> list = this.mCallbacks;
                if (list != 0 && list.size() > 0) {
                    Iterator it = this.mCallbacks.iterator();
                    while (it.hasNext()) {
                        ((EqModelCallback) it.next()).onClearAudioEqResponse(status);
                    }
                } else if (ModelClient.VDBG) {
                    F6.b.i("no callback registered");
                }
                return true;
            case 519:
                if (status != 0) {
                    List<MCB> list2 = this.mCallbacks;
                    if (list2 == 0 || list2.size() <= 0) {
                        F6.b.j("no callback registered", ModelClient.TDBG);
                    } else {
                        if (ModelClient.VDBG) {
                            F6.b.i("not support eq index for old framework, just use realtime eq as default");
                        }
                        Iterator it2 = this.mCallbacks.iterator();
                        while (it2.hasNext()) {
                            ((EqModelCallback) it2.next()).onAudioEqIndexReport((byte) 0, 512, 512);
                        }
                    }
                }
                return true;
            case 520:
                a(status, 0);
                return true;
            default:
                return false;
        }
    }

    public List calculateEqWrapper(double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return calculateEqWrapper(new byte[]{3, 4, 6}, d10, i3, dArr, dArr2, dArr3, iArr, false);
    }

    public AudioEq decodeAudioEq(byte b10, byte[] bArr) {
        return decodeAudioEq(b10, bArr, bArr.length);
    }

    public byte[] calculateEq(double d10, double d11, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return getDspConfig().calculateEqNative(d10, d11, i3, dArr, dArr2, dArr3, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public AudioEq decodeAudioEq(byte b10, byte[] bArr, int i3) {
        int i10;
        if (bArr != null && bArr.length >= i3) {
            if (b10 == 3) {
                i10 = FS_441K;
            } else if (b10 == 4) {
                i10 = FS_48K;
            } else if (b10 == 6) {
                i10 = FS_96K;
            } else {
                i10 = FS_441K;
            }
            byte[] bArr2 = new byte[i3 + 8];
            bArr2[0] = 0;
            bArr2[1] = 0;
            int i11 = i3 + 4;
            bArr2[2] = (byte) (i11 & 255);
            bArr2[3] = (byte) ((i11 >> 8) & 255);
            bArr2[4] = 0;
            bArr2[5] = 0;
            bArr2[6] = 0;
            bArr2[7] = 0;
            if (i3 > 0) {
                System.arraycopy(bArr, 0, bArr2, 8, i3);
            }
            try {
                DspConfig.SigProcEQ_T eq = getDspConfig().parseEq(bArr2, i10);
                for (int i12 = 0; i12 < eq.StageNum; i12++) {
                    double[] dArr = eq.f25214Q;
                    if (dArr[i12] <= 0.0d) {
                        dArr[i12] = 1.0d;
                    }
                }
                return new AudioEq(eq.StageNum, a(eq.GlobalGain), b10, eq.Accuracy, eq.Freq, eq.f25214Q, eq.Gain, eq.BiquadType, bArr);
            } catch (Exception e10) {
                F6.b.k(e10.toString());
                return null;
            }
        }
        F6.b.l(String.format(Locale.US, "invalid eqSampleRate=0x%02x, eqData=%s", Byte.valueOf(b10), g.d(bArr)), ModelClient.DBG);
        return null;
    }

    public List calculateEqWrapper(byte[] bArr, double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return calculateEqWrapper(bArr, d10, i3, dArr, dArr2, dArr3, iArr, false);
    }

    public List calculateEqWrapper(byte[] bArr, double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr, boolean z10) {
        byte[] bArrCalculateEq;
        ArrayList arrayList = new ArrayList();
        for (byte b10 : bArr) {
            double dWrapperFs = EqUtils.wrapperFs(b10);
            if (z10) {
                double[] dArrCorrectGains = getDspConfig().correctGains(dWrapperFs, i3, dArr, dArr2, dArr3);
                F6.b.j("correctGains=" + Arrays.toString(dArrCorrectGains), ModelClient.DBG);
                bArrCalculateEq = calculateEq(dWrapperFs, d10, i3, dArrCorrectGains, dArr2, dArr3, iArr);
            } else {
                bArrCalculateEq = calculateEq(dWrapperFs, d10, i3, dArr, dArr2, dArr3, iArr);
            }
            if (bArrCalculateEq != null && bArrCalculateEq.length > 0) {
                int length = bArrCalculateEq.length - 12;
                if (length <= 0) {
                    F6.b.i("invalid eqDataLength: " + length);
                    return arrayList;
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArrCalculateEq, 12, bArr2, 0, length);
                arrayList.add(new EqWrapper(b10, bArr2));
            }
        }
        return arrayList;
    }

    public final boolean a(TransportLayerPacket transportLayerPacket) {
        int opcode = transportLayerPacket.getOpcode();
        byte[] parameters = transportLayerPacket.getParameters();
        byte[] payload = transportLayerPacket.getPayload();
        switch (opcode) {
            case 513:
                if (parameters != null && parameters.length > 0) {
                    List<MCB> list = this.mCallbacks;
                    if (list != 0 && !list.isEmpty()) {
                        Iterator it = this.mCallbacks.iterator();
                        while (it.hasNext()) {
                            ((EqModelCallback) it.next()).onDspStatusChanged(parameters[0]);
                        }
                    } else if (ModelClient.TDBG) {
                        F6.b.i("no callback registered");
                    }
                }
                return true;
            case 514:
            default:
                return false;
            case 515:
                if (parameters != null && parameters.length > 18) {
                    DspParams dspParams = new DspParams(parameters);
                    List<MCB> list2 = this.mCallbacks;
                    if (list2 != 0 && !list2.isEmpty()) {
                        Iterator it2 = this.mCallbacks.iterator();
                        while (it2.hasNext()) {
                            ((EqModelCallback) it2.next()).onDspParamsChanged(dspParams);
                        }
                    } else if (ModelClient.TDBG) {
                        F6.b.i("no callback registered");
                    }
                }
                return true;
            case 516:
                a(parameters);
                return true;
            case 517:
                com.realsil.sdk.bbpro.d.b bVarA = com.realsil.sdk.bbpro.d.b.a(payload);
                if (bVarA != null) {
                    F6.b.j(bVarA.toString(), ModelClient.DBG);
                    List<MCB> list3 = this.mCallbacks;
                    if (list3 != 0 && !list3.isEmpty()) {
                        Iterator it3 = this.mCallbacks.iterator();
                        while (it3.hasNext()) {
                            ((EqModelCallback) it3.next()).onAudioEqIndexReport((byte) 0, bVarA.f25416b, bVarA.c);
                        }
                    } else if (ModelClient.TDBG) {
                        F6.b.i("no callback registered");
                    }
                }
                return true;
        }
    }

    public final boolean b(TransportLayerPacket transportLayerPacket) {
        EqWrapper eqWrapperWrapperAudioEq;
        transportLayerPacket.getPayload();
        int opcode = transportLayerPacket.getOpcode();
        byte[] parameters = transportLayerPacket.getParameters();
        if (opcode != 518) {
            if (opcode != 520) {
                if (opcode != 3585) {
                    switch (opcode) {
                        case 512:
                            if (parameters != null && parameters.length >= 1) {
                                byte b10 = parameters[0];
                                if (b10 == 0) {
                                    if (parameters.length >= 2) {
                                        this.f25505g = parameters[1];
                                        getEqInfo().setEqEnabled(parameters[1] == 1);
                                        F6.b.i(getEqInfo().toString());
                                        updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                                    }
                                    a((byte) 0, this.f25505g);
                                } else if (b10 == 1) {
                                    getEqInfo().updateEqConfigure1(parameters);
                                    updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                                    updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, (byte) 0);
                                    a((byte) 0, getEqInfo().normalModeEntryNumber, getEqInfo().gamingModeEntryNumber);
                                } else {
                                    F6.b.j(String.format(Locale.US, "Unknown query type: 0x%02X", Byte.valueOf(b10)), ModelClient.VDBG);
                                }
                            }
                            return true;
                        case 513:
                            int eqSpecVersion = getEqSpecVersion();
                            EqIndex eqIndex = EqIndex.parse(eqSpecVersion, parameters);
                            if (eqIndex != null) {
                                if (eqSpecVersion == 2 || eqSpecVersion == 3 || eqSpecVersion == 4 || eqSpecVersion == 5) {
                                    eqIndex.uiAudioEq = decodeAudioEq(eqIndex.sampleRate, eqIndex.eqData);
                                } else if ((eqSpecVersion == 256 || eqSpecVersion == 257 || eqSpecVersion >= 258) && (eqWrapperWrapperAudioEq = wrapperAudioEq(eqIndex.uiAudioEq)) != null) {
                                    eqIndex.eqData = eqWrapperWrapperAudioEq.eqData;
                                }
                            }
                            a((byte) 0, eqIndex);
                            return true;
                        case 514:
                            d dVarB = d.b(parameters);
                            if (dVarB != null) {
                                getEqInfo().setEqActiveIndex(dVarB.f25500a, dVarB.f25501b, dVarB.c);
                                F6.b.i(getEqInfo().toString());
                                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                                a((byte) 0, dVarB.a());
                            }
                            return true;
                        default:
                            return false;
                    }
                }
                if (getEqSpecVersion() <= 3) {
                    F6.b.j("process EVENT_GAMING_MODE_EQ_INDEX", ModelClient.VDBG);
                    if (parameters != null && parameters.length >= 1) {
                        getEqInfo().setEqActiveIndex(0, 1, parameters[0]);
                        updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                        a((byte) 0, new EqEntryIndex(0, 1, parameters[0], 2));
                    }
                    return true;
                }
            }
            c cVarA = c.a(getEqSpecVersion(), parameters);
            if (cVarA != null) {
                getEqInfo().setEqBasicInfo(getEqSpecVersion(), cVarA);
                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, (byte) 0);
            }
            return true;
        }
        d dVarA = d.a(parameters);
        if (dVarA != null) {
            getEqInfo().setEqActiveIndex(dVarA.f25500a, dVarA.f25501b, dVarA.c);
            updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, (byte) 0);
            a((byte) 0, dVarA.a());
        }
        return true;
    }

    public final void a(byte[] bArr) {
        com.realsil.sdk.bbpro.d.a aVarA = com.realsil.sdk.bbpro.d.a.a(bArr);
        if (aVarA == null) {
            this.f25506h = null;
            return;
        }
        byte b10 = aVarA.b();
        if (b10 == -1) {
            this.f25506h = null;
            a((byte) 0, aVarA.a(), aVarA.c());
        } else {
            if (b10 == 1) {
                this.f25506h = aVarA.c();
                return;
            }
            if (b10 == 2) {
                this.f25506h = aVarA.c(this.f25506h);
            } else {
                if (b10 != 3) {
                    return;
                }
                a((byte) 0, aVarA.a(), aVarA.c(this.f25506h));
                this.f25506h = null;
            }
        }
    }

    public final void a(byte b10, byte b11) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            F6.b.j(String.format("dispatchAudioEqStateChanged: 0x%02X, state=0x%02X", Byte.valueOf(b10), Byte.valueOf(b11)), ModelClient.DBG);
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqStateReport(b10, b11);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public final void a(boolean z10) {
        AbstractC1141j.B("dispatchGamingModeStateChanged:", z10, ModelClient.VDBG);
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onGamingModeStatusChanged(z10);
            }
        } else if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public final void a(byte b10, int i3, int i10) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqEntryNumberReport((byte) 0, i3, i10);
            }
        } else if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void a(byte b10, int i3, EqInfo eqInfo) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format(Locale.US, "dispatchAudioEqBasicInfoReport: 0x%02X, mode=%d, eqInfo=%s", Byte.valueOf(b10), Integer.valueOf(i3), eqInfo.toString()));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqBasicInfoReport(b10, i3, eqInfo);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void b(byte b10, int i3, EqInfo eqInfo) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format(Locale.US, "dispatchMicAudioEqBasicInfoReport: 0x%02X, mode=%d, eqInfo=%s", Byte.valueOf(b10), Integer.valueOf(i3), eqInfo.toString()));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onMicAudioEqBasicInfoReport(b10, i3, eqInfo);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void a(byte b10, int i3) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format(Locale.US, "dispatchSetAudioEqIndexResponse: 0x%02X, eqType=%02X", Byte.valueOf(b10), Integer.valueOf(i3)));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onSetAudioEqIndexResponse(b10, i3);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void a(byte b10) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format(Locale.US, "dispatchResetAudioEqIndexResponse: 0x%02X", Byte.valueOf(b10)));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onResetAudioEqIndexResponse(b10);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void a(byte b10, EqEntryIndex eqEntryIndex) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format(Locale.US, "dispatchAudioEqEntryIndexChanged: 0x%02X, %s", Byte.valueOf(b10), eqEntryIndex.toString()));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqEntryIndexReport(b10, eqEntryIndex);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void a(byte b10, EqIndex eqIndex) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format("dispatchAudioEqIndexParamsReport: 0x%02X, %s", Byte.valueOf(b10), eqIndex != null ? eqIndex.toString() : ""));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqIndexParamsReport(b10, eqIndex);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public void a(byte b10, int i3, int i10, int i11) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                F6.b.i(String.format(Locale.US, "dispatchSetAudioEqIndexParamsResponse: 0x%02X, eqType=%d,eqMode=%d,eqIndex=%d", Byte.valueOf(b10), Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onSetAudioEqIndexParamsResponse(b10, i3, i10, i11);
            }
            return;
        }
        if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }

    public final void a(byte b10, byte b11, byte[] bArr) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onDspAudioEqReport(b10, b11, bArr);
            }
        } else if (ModelClient.TDBG) {
            F6.b.i("no callback registered");
        }
    }
}
