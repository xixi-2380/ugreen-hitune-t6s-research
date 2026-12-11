package com.realsil.sdk.bbpro.equalizer;

import android.content.Context;
import com.realsil.sdk.bbpro.DspConfig;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClient;
import com.realsil.sdk.bbpro.internal.UserTask;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.profile.MmiReq;
import com.realsil.sdk.bbpro.vendor.VendorModelClient;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EqModelClient extends com.realsil.sdk.bbpro.equalizer.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile EqModelClient f25437m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends UserTask {
        public a(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            F6.b.j("queryEqEntryNumber ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.queryEqEntryNumber().code != 0) {
                stopSubTask();
                F6.b.k("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            boolean z10 = ModelClient.DBG;
            Locale locale = Locale.US;
            F6.b.j("getMicEqEntryIndex(eqMode=0) ...", z10);
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(1, 0).build()).code != 0) {
                stopSubTask();
                F6.b.k("getMicEqEntryIndex failed");
            } else {
                waitTaskComplete();
                EqModelClient eqModelClient = EqModelClient.this;
                eqModelClient.b((byte) 0, 0, eqModelClient.getEqInfo());
                EqModelClient.this.removeTask(this);
            }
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
            F6.b.j("queryEqBasicInfo ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.sendAppReq(new com.realsil.sdk.bbpro.equalizer.f.b().a()).code != 0) {
                stopSubTask();
                F6.b.k("queryEqBasicInfo failed");
            } else {
                waitTaskComplete();
                EqModelClient eqModelClient = EqModelClient.this;
                eqModelClient.b((byte) 0, 0, eqModelClient.getEqInfo());
                EqModelClient.this.removeTask(this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c extends UserTask {
        public c(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                F6.b.j("queryGamingModeState ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    F6.b.k("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            } else {
                F6.b.j("gaming mode not supported", ModelClient.DBG);
            }
            F6.b.j("queryEqEntryNumber and  ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.getAudioEqSettingIndex().code != 0) {
                stopSubTask();
                F6.b.k("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            int i3 = (EqModelClient.this.isGamingModeEqFeatureSupported() && EqModelClient.this.isGamingModeEnabled()) ? 1 : 0;
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, i3, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class d extends UserTask {
        public d(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                F6.b.j("queryGamingModeState ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    F6.b.k("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            } else {
                F6.b.j("gaming mode not supported", ModelClient.DBG);
            }
            F6.b.j("queryEqState ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.queryEqState().code != 0) {
                stopSubTask();
                F6.b.k("queryEqState failed");
                return;
            }
            waitTaskComplete();
            F6.b.j("queryEqEntryNumber ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.queryEqEntryNumber().code != 0) {
                stopSubTask();
                F6.b.k("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            boolean z10 = ModelClient.DBG;
            Locale locale = Locale.US;
            F6.b.j("getEqEntryIndex(eqMode=0) ...", z10);
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 0).build()).code != 0) {
                stopSubTask();
                F6.b.k("getEqEntryIndex failed");
                return;
            }
            waitTaskComplete();
            F6.b.j("getEqEntryIndex(eqMode=1) ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 1).build()).code != 0) {
                stopSubTask();
                F6.b.k("getEqEntryIndex failed");
                return;
            }
            waitTaskComplete();
            int i3 = (EqModelClient.this.isGamingModeEqFeatureSupported() && EqModelClient.this.isGamingModeEnabled()) ? 1 : 0;
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, i3, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class e extends UserTask {
        public e(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                F6.b.j("queryGamingModeState ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    F6.b.k("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            }
            F6.b.j("queryEqEntryNumber ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.queryEqEntryNumber().code != 0) {
                stopSubTask();
                F6.b.k("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            boolean z10 = ModelClient.DBG;
            Locale locale = Locale.US;
            F6.b.j("getSpkEqEntryIndex(eqMode=0) ...", z10);
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 0).build()).code != 0) {
                stopSubTask();
                F6.b.k("getEqEntryIndex failed");
                return;
            }
            waitTaskComplete();
            if (EqModelClient.this.isGamingModeEqFeatureSupported()) {
                F6.b.j("getSpkEqEntryIndex(eqMode=1) ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 1).build()).code != 0) {
                    stopSubTask();
                    F6.b.k("getEqEntryIndex failed");
                    return;
                }
                waitTaskComplete();
            }
            if (EqModelClient.this.isAncEqSupported()) {
                F6.b.j("getSpkEqEntryIndex(eqMode=2) ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 2).build()).code != 0) {
                    stopSubTask();
                    F6.b.k("getEqEntryIndex failed");
                    return;
                }
                waitTaskComplete();
            }
            int iA = EqModelClient.this.a();
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, iA, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class f extends UserTask {
        public f(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                F6.b.j("queryGamingModeState ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    F6.b.k("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            }
            F6.b.j("queryEqBasicInfo ...", ModelClient.DBG);
            startSubTask(false);
            if (EqModelClient.this.sendAppReq(new com.realsil.sdk.bbpro.equalizer.f.b().a()).code != 0) {
                stopSubTask();
                F6.b.k("queryEqBasicInfo failed");
                return;
            }
            waitTaskComplete();
            int iA = EqModelClient.this.a();
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, iA, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class g extends UserTask {
        public g(int i3, UUID uuid) {
            super(i3, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                F6.b.j("queryGamingModeState ...", ModelClient.DBG);
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    F6.b.k("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            }
            if (EqModelClient.this.isGamingModeEqFeatureSupported()) {
                boolean z10 = ModelClient.DBG;
                Locale locale = Locale.US;
                F6.b.j("querySpkEqBasicInfo(eqMode=1, state, number, active index) ...", z10);
                startSubTask(false);
                if (EqModelClient.this.sendVendorCommand(new com.realsil.sdk.bbpro.equalizer.f.b().a(1).a().encode()).code != 0) {
                    stopSubTask();
                    F6.b.k("queryEqBasicInfo failed");
                    return;
                }
                waitTaskComplete();
            }
            if (EqModelClient.this.isAncEqSupported()) {
                boolean z11 = ModelClient.DBG;
                Locale locale2 = Locale.US;
                F6.b.j("querySpkEqBasicInfo(eqMode=2, state, number, active index) ...", z11);
                startSubTask(false);
                if (EqModelClient.this.sendVendorCommand(new com.realsil.sdk.bbpro.equalizer.f.b().a(2).a().encode()).code != 0) {
                    stopSubTask();
                    F6.b.k("queryEqBasicInfo failed");
                    return;
                }
                waitTaskComplete();
            }
            boolean z12 = ModelClient.DBG;
            Locale locale3 = Locale.US;
            F6.b.j("querySpkEqBasicInfo(eqMode=0, state, number, active index) ...", z12);
            startSubTask(false);
            if (EqModelClient.this.sendVendorCommand(new com.realsil.sdk.bbpro.equalizer.f.b().a(0).a().encode()).code != 0) {
                stopSubTask();
                F6.b.k("queryEqBasicInfo failed");
                return;
            }
            waitTaskComplete();
            int iA = EqModelClient.this.a();
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, iA, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class h extends UserTask {
        public final /* synthetic */ SetEqIndexParameterReq k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i3, UUID uuid, SetEqIndexParameterReq setEqIndexParameterReq) {
            super(i3, uuid);
            this.k = setEqIndexParameterReq;
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            startSubTask(true);
            if (ModelClient.VDBG) {
                F6.b.i(this.k.toString());
            }
            int eqSpecVersion = EqModelClient.this.getEqSpecVersion();
            List<byte[]> listEncode = this.k.encode(EqModelClient.this.getChannelType(), eqSpecVersion);
            if (listEncode != null && !listEncode.isEmpty()) {
                BeeError beeError = new BeeError(0);
                Iterator<byte[]> it = listEncode.iterator();
                while (it.hasNext()) {
                    beeError = EqModelClient.this.sendVendorData(it.next());
                    if (beeError.code != 0) {
                        F6.b.k("setEqIndexParameter failed");
                        break;
                    }
                }
                if (beeError.code != 0) {
                    stopSubTask();
                    EqModelClient.this.a((byte) 5, this.k.getEqType(), this.k.getEqMode(), this.k.getEqIndex());
                } else {
                    waitTaskComplete();
                    EqModelClient.this.a(getTaskStatus(), this.k.getEqType(), this.k.getEqMode(), this.k.getEqIndex());
                }
            }
            EqModelClient.this.removeTask(this);
        }
    }

    public EqModelClient(Context context, String str) {
        super(context, str);
    }

    @Deprecated
    public static EqModelClient getInstance() {
        if (f25437m == null) {
            F6.b.k("please call setup(Context, BeeProManager) first");
        }
        return f25437m;
    }

    @Deprecated
    public static void initialize(Context context) {
        if (f25437m == null) {
            synchronized (EqModelClient.class) {
                try {
                    if (f25437m == null) {
                        f25437m = new EqModelClient(context.getApplicationContext(), "");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final BeeError b() {
        return execute(new c(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    public final BeeError c() {
        return execute(new d(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ byte[] calculateEq(double d10, double d11, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return super.calculateEq(d10, d11, i3, dArr, dArr2, dArr3, iArr);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return super.calculateEqWrapper(d10, i3, dArr, dArr2, dArr3, iArr);
    }

    public BeeError clearDspAudioEQ() {
        return sendVendorCommand(CommandFactory.fromCommandId(518));
    }

    public final BeeError d() {
        return execute(new e(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ AudioEq decodeAudioEq(byte b10, byte[] bArr) {
        return super.decodeAudioEq(b10, bArr);
    }

    public BeeError disableEq() {
        return sendAppReq(new com.realsil.sdk.bbpro.equalizer.a.b().a());
    }

    public final BeeError e() {
        return execute(new f(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    public BeeError enableEq() {
        return sendAppReq(new com.realsil.sdk.bbpro.equalizer.b.C0141b().a());
    }

    public final BeeError f() {
        return execute(new g(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    public BeeError getAudioEqSettingIndex() {
        return sendVendorCommand(CommandFactory.fromCommandId(519));
    }

    public BeeError getDspAudioEQ() {
        return sendVendorCommand(CommandFactory.fromCommandId(517));
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ DspConfig getDspConfig() {
        return super.getDspConfig();
    }

    public BeeError getDspParams() {
        return sendVendorCommand(CommandFactory.fromCommandId(515));
    }

    public BeeError getEqEntryIndex(GetEqEntryIndexReq getEqEntryIndexReq) {
        return sendVendorCommand(getEqEntryIndexReq.encode(getEqSpecVersion()));
    }

    @Deprecated
    public BeeError getEqIndexParameter(byte b10) {
        return getEqIndexParameter(new GetEqIndexParameterReq.Builder(0, 0, b10).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ EqInfo getEqInfo() {
        return super.getEqInfo();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ int getEqMechanism() {
        return super.getEqMechanism();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ int getEqSpecVersion() {
        return super.getEqSpecVersion();
    }

    public BeeError getGamingModeState() {
        return sendAppReq(new com.realsil.sdk.bbpro.j.d.b().a());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isAncEnabled() {
        return super.isAncEnabled();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isAncEqSupported() {
        return super.isAncEqSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isEqEnabled() {
        return super.isEqEnabled();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isEqIndexFeatureSupported() {
        return super.isEqIndexFeatureSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    @Deprecated
    public /* bridge */ /* synthetic */ boolean isEqOnOffSupported() {
        return super.isEqOnOffSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isGamingModeEnabled() {
        return super.isGamingModeEnabled();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isGamingModeEqFeatureSupported() {
        return super.isGamingModeEqFeatureSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isGamingModeSupported() {
        return super.isGamingModeSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processAckPacket(AckPacket ackPacket) {
        return super.processAckPacket(ackPacket);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ void processDeviceInfoChanged(DeviceInfo deviceInfo, int i3) {
        super.processDeviceInfoChanged(deviceInfo, i3);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        return super.processEventPacket(transportLayerPacket);
    }

    @Deprecated
    public BeeError queryBasicInfo() {
        return queryBasicInfo(0);
    }

    public BeeError queryEqEntryNumber() {
        this.f25508l |= this.k;
        return sendAppReq(new GetEqInfoReq.Builder((byte) 1).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ BeeError queryEqState() {
        return super.queryEqState();
    }

    public BeeError queryMicBasicInfo() {
        if (getVendorDeviceInfo() == null) {
            return new BeeError(16);
        }
        return getEqSpecVersion() >= 512 ? queryMicBasicInfoV20() : queryMicBasicInfoV0();
    }

    public BeeError queryMicBasicInfoV0() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return new BeeError(16);
        }
        return !vendorDeviceInfo.isAptEqSupported() ? new BeeError(49) : execute(new a(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_MIC_BASIC_INFO));
    }

    public BeeError queryMicBasicInfoV20() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return new BeeError(16);
        }
        return !vendorDeviceInfo.isAptEqSupported() ? new BeeError(49) : execute(new b(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_MIC_BASIC_INFO));
    }

    public BeeError querySpkBasicInfo() {
        if (getVendorDeviceInfo() == null) {
            return new BeeError(16);
        }
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion == 1 || eqSpecVersion == 2 || eqSpecVersion == 3) {
            return c();
        }
        if (eqSpecVersion == 4 || eqSpecVersion == 256 || eqSpecVersion == 257 || eqSpecVersion == 258) {
            return d();
        }
        if (eqSpecVersion == 5) {
            return f();
        }
        return eqSpecVersion >= 512 ? e() : b();
    }

    public BeeError resetEqIndex(int i3, int i10, int i11) {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion >= 512) {
            return sendAppReq(new ResetEqDataReq.Builder(i3, i10, i11).build());
        }
        if (i3 == 1) {
            return setEqEntryIndex(new SetEqEntryIndexReq.Builder(i3, i10, i11).build());
        }
        return eqSpecVersion >= 4 ? setEqEntryIndex(new SetEqEntryIndexReq.Builder(i3, i10, i11).build()) : new BeeError(49);
    }

    public BeeError setEqEntryIndex(SetEqEntryIndexReq setEqEntryIndexReq) {
        return sendVendorData(setEqEntryIndexReq.encode(getEqSpecVersion()));
    }

    public BeeError setEqIndexParameter(SetEqIndexParameterReq setEqIndexParameterReq) {
        return execute(new h(0, com.realsil.sdk.bbpro.equalizer.e.UUID_SET_EQ_INDEX_PARAMETER, setEqIndexParameterReq));
    }

    public BeeError setLowLatencyLevel(int i3) {
        VendorModelClient vendorClient = getConnectionManager().getVendorClient();
        return vendorClient == null ? new BeeError(16) : vendorClient.setLowLatencyLevel(i3);
    }

    public BeeError toggleGamingMode() {
        return sendAppReq(new MmiReq.Builder((byte) -128).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ EqWrapper wrapperAudioEq(AudioEq audioEq) {
        return super.wrapperAudioEq(audioEq);
    }

    public final int a() {
        if (isGamingModeEqFeatureSupported() && isGamingModeEnabled()) {
            return 1;
        }
        return (isAncEqSupported() && isAncEnabled()) ? 2 : 0;
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ byte[] calculateEq(AudioEq audioEq) {
        return super.calculateEq(audioEq);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(AudioEq audioEq) {
        return super.calculateEqWrapper(audioEq);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ AudioEq decodeAudioEq(byte b10, byte[] bArr, int i3) {
        return super.decodeAudioEq(b10, bArr, i3);
    }

    public BeeError queryBasicInfo(int i3) {
        if (i3 == 0) {
            return querySpkBasicInfo();
        }
        return i3 == 1 ? queryMicBasicInfo() : new BeeError(48);
    }

    @Deprecated
    public BeeError setEqIndexParameter(int i3, int i10, byte b10, byte[] bArr) {
        return setEqIndexParameter(new SetEqIndexParameterReq.Builder(0, i10, b10).mode(i3).eqData(bArr).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(byte[] bArr, double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return super.calculateEqWrapper(bArr, d10, i3, dArr, dArr2, dArr3, iArr);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    @Deprecated
    public /* bridge */ /* synthetic */ AudioEq decodeAudioEq(byte[] bArr) {
        return super.decodeAudioEq(bArr);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(byte[] bArr, double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr, boolean z10) {
        return super.calculateEqWrapper(bArr, d10, i3, dArr, dArr2, dArr3, iArr, z10);
    }

    @Deprecated
    public BeeError getEqIndexParameter(int i3, byte b10) {
        return getEqIndexParameter(new GetEqIndexParameterReq.Builder(0, i3, b10).build());
    }

    public BeeError getEqIndexParameter(GetEqIndexParameterReq getEqIndexParameterReq) {
        return sendVendorCommand(getEqIndexParameterReq.encode(getEqSpecVersion()));
    }
}
