package k7;

import Y6.n;
import Z6.g;
import Z6.i;
import Z6.k;
import android.content.Context;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothSppPeripheral;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import java.io.IOException;
import java.util.Locale;
import p114i7.c;
import p114i7.d;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final /* synthetic */ int f33771n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Context context, g gVar, Y y6, int i3) {
        super(context, gVar, y6);
        this.f33771n0 = i3;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0321 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0322  */
    /* JADX WARN: Code duplicated, block: B:126:0x0331  */
    /* JADX WARN: Code duplicated, block: B:128:0x0348  */
    /* JADX WARN: Code duplicated, block: B:130:0x0357  */
    /* JADX WARN: Code duplicated, block: B:132:0x0368  */
    /* JADX WARN: Code duplicated, block: B:133:0x036b  */
    /* JADX WARN: Code duplicated, block: B:135:0x037e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0386  */
    /* JADX WARN: Code duplicated, block: B:139:0x038a  */
    /* JADX WARN: Code duplicated, block: B:141:0x039a  */
    /* JADX WARN: Code duplicated, block: B:142:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:144:0x03cf  */
    @Override // V6.a
    public final int A() throws OtaException, LoadFileException {
        boolean z10;
        boolean z11;
        int iC;
        P6.a aVar;
        int iC2;
        switch (this.f33771n0) {
            case 0:
                z10 = false;
                if (m0()) {
                    z0(u().f6729i);
                    if (!t().j) {
                        r0();
                    }
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    F6.b.j("isBufferCheckEnabled=" + v().k, this.f5329b);
                    z11 = true;
                    if (v().k && s0()) {
                        this.f5318O = 1;
                    } else {
                        this.f5318O = 0;
                    }
                    F6.b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5329b);
                    u().o();
                    t0();
                    if (this.f5319P == 0) {
                        u0();
                    }
                    if (this.f5319P < u().f6722a) {
                        j0(u().f6729i);
                        if (this.f5318O == 1) {
                            y0();
                        } else {
                            P6.a aVar2 = this.x;
                            F6.b.e("uploadFirmwareImage", this.f5328a);
                            o();
                            this.f5307D = 0;
                            this.f5345u = false;
                            int i3 = this.f5314K;
                            byte[] bArr = new byte[i3];
                            while (!this.f5345u) {
                                if (this.f5334h) {
                                    throw new OtaException("user aborted", 4128);
                                }
                                L();
                                F6.b.i(u().toString());
                                try {
                                    if (u().f6723b == 0) {
                                        int i10 = this.f5314K;
                                        byte[] bArr2 = new byte[i10];
                                        aVar2.C(bArr2, i10 - 12);
                                        System.arraycopy(aVar2.f4088h, 0, bArr, 0, 12);
                                        System.arraycopy(bArr2, 0, bArr, 12, this.f5314K - 12);
                                        iC = this.f5314K;
                                        u().m(0);
                                    } else {
                                        iC = aVar2.C(bArr, i3);
                                    }
                                    if (u().f() < this.f5314K) {
                                        F6.b.j("reach the end of the file, only read some", this.f5328a);
                                        iC = u().f();
                                    }
                                    if (iC > 0) {
                                        if (v().f6780l) {
                                            k(bArr, iC);
                                        }
                                        if (d0(d.a(t().a().c, iC, bArr), false)) {
                                            u().a(iC);
                                            G();
                                        }
                                        h();
                                        l();
                                    } else {
                                        if (!u().j()) {
                                            F6.b.f("Error while reading file with size: " + iC);
                                            throw new OtaException("Error while reading file", 257);
                                        }
                                        F6.b.h("image file has already been send over");
                                    }
                                } catch (IOException unused) {
                                    throw new OtaException("Error while reading file", 257);
                                }
                            }
                        }
                    } else if (this.f5329b) {
                        F6.b.d("Last send reach the bottom");
                    }
                    u().l();
                    z10 = z11;
                }
                if (!z10) {
                    return 0;
                }
                B();
                if (u().k()) {
                    F6.b.d("no pending image file to upload.");
                    x0(u().f6729i, (byte) 1);
                    u().f6730l = this.f5304A;
                    return 3;
                }
                F6.b.d("has pending image file to upload");
                if (v().f6755N == 1) {
                    x0(u().f6729i, (byte) 1);
                    this.f5309F = this.f5310G;
                    if (this.f5312I == 0) {
                        this.j = false;
                    } else {
                        this.j = true;
                    }
                    m();
                    w0((byte) 0);
                    u().getClass();
                    b(30000L);
                    return 2;
                }
                if (v().f6755N == 3) {
                    x0(u().f6729i, (byte) 0);
                    return 2;
                }
                aVar = this.f5347y;
                if (aVar != null) {
                    x0(u().f6729i, (byte) 1);
                    return 2;
                }
                if (c0(aVar, this.f5304A, v().f6745D * 4096)) {
                    x0(u().f6729i, (byte) 0);
                    return 2;
                }
                x0(u().f6729i, (byte) 1);
                F6.b.d("make device to enter the ota advertiser mode, and let the app continue update image");
                this.j = true;
                m();
                w0((byte) 1);
                u().getClass();
                b(30000L);
                return 2;
            default:
                z10 = false;
                if (m0()) {
                    z0(u().f6729i);
                    if (!t().j) {
                        r0();
                    }
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    F6.b.j("isBufferCheckEnabled=" + v().k, this.f5329b);
                    z11 = true;
                    if (v().k && s0()) {
                        this.f5318O = 1;
                    } else {
                        this.f5318O = 0;
                    }
                    F6.b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5329b);
                    u().o();
                    t0();
                    if (this.f5319P == 0) {
                        u0();
                    }
                    if (this.f5319P < u().f6722a) {
                        j0(u().f6729i);
                        if (this.f5318O == 1) {
                            y0();
                        } else {
                            P6.a aVar3 = this.x;
                            F6.b.e("uploadFirmwareImage", this.f5328a);
                            o();
                            this.f5307D = 0;
                            this.f5345u = false;
                            int i11 = this.f5314K;
                            byte[] bArr3 = new byte[i11];
                            while (!this.f5345u) {
                                if (this.f5334h) {
                                    throw new OtaException("user aborted", 4128);
                                }
                                L();
                                F6.b.i(u().toString());
                                try {
                                    if (u().f6723b == 0) {
                                        int i12 = this.f5314K;
                                        byte[] bArr4 = new byte[i12];
                                        aVar3.C(bArr4, i12 - 12);
                                        System.arraycopy(aVar3.f4088h, 0, bArr3, 0, 12);
                                        System.arraycopy(bArr4, 0, bArr3, 12, this.f5314K - 12);
                                        iC2 = this.f5314K;
                                        u().m(0);
                                    } else {
                                        iC2 = aVar3.C(bArr3, i11);
                                    }
                                    if (u().f() < this.f5314K) {
                                        F6.b.j("reach the end of the file, only read some", this.f5328a);
                                        iC2 = u().f();
                                    }
                                    if (iC2 > 0) {
                                        if (v().f6780l) {
                                            k(bArr3, iC2);
                                        }
                                        if (d0(d.a(t().a().c, iC2, bArr3), false)) {
                                            u().a(iC2);
                                            G();
                                        }
                                        h();
                                        l();
                                    } else {
                                        if (!u().j()) {
                                            F6.b.f("Error while reading file with size: " + iC2);
                                            throw new OtaException("Error while reading file", 257);
                                        }
                                        F6.b.h("image file has already been send over");
                                    }
                                } catch (IOException unused2) {
                                    throw new OtaException("Error while reading file", 257);
                                }
                            }
                        }
                    } else if (this.f5329b) {
                        F6.b.d("Last send reach the bottom");
                    }
                    u().l();
                    z10 = z11;
                }
                if (!z10) {
                    return 0;
                }
                B();
                if (u().k()) {
                    F6.b.d("no pending image file to upload.");
                    x0(u().f6729i, (byte) 1);
                    u().f6730l = this.f5304A;
                    return 3;
                }
                F6.b.d("has pending image file to upload");
                if (v().f6755N == 1) {
                    x0(u().f6729i, (byte) 1);
                    this.f5309F = this.f5310G;
                    if (this.f5312I == 0) {
                        this.j = false;
                    } else {
                        this.j = true;
                    }
                    m();
                    w0((byte) 0);
                    u().getClass();
                    b(30000L);
                    return 2;
                }
                if (v().f6755N == 3) {
                    x0(u().f6729i, (byte) 0);
                    return 2;
                }
                aVar = this.f5347y;
                if (aVar != null) {
                    x0(u().f6729i, (byte) 1);
                    return 2;
                }
                if (c0(aVar, this.f5304A, v().f6745D * 4096)) {
                    x0(u().f6729i, (byte) 0);
                    return 2;
                }
                x0(u().f6729i, (byte) 1);
                F6.b.d("make device to enter the ota advertiser mode, and let the app continue update image");
                this.j = true;
                m();
                w0((byte) 1);
                u().getClass();
                b(30000L);
                return 2;
        }
    }

    @Override // p114i7.c, X6.b
    public final void T() {
        switch (this.f33771n0) {
            case 0:
                int i3 = u().f6724d;
                int iC = u().c();
                P6.a aVar = (P6.a) this.w.get(iC);
                this.x = aVar;
                if (aVar != null) {
                    F6.b.j("loadCurrentImageFile, mCurBinInputStream.getTotalImageSize()=" + (this.x.f4091m + 12), this.f5329b);
                    u().i(this.x, t().f6708i);
                }
                int i10 = iC + 1;
                if (i10 >= i3) {
                    this.f5347y = null;
                    this.f5348z = -1;
                } else {
                    this.f5347y = (P6.a) this.w.get(i10);
                    this.f5348z = i10;
                }
                break;
            default:
                int i11 = u().f6724d;
                int iC2 = u().c();
                P6.a aVar2 = (P6.a) this.w.get(iC2);
                this.x = aVar2;
                if (aVar2 != null) {
                    F6.b.j("loadCurrentImageFile, mCurBinInputStream.getTotalImageSize()=" + (this.x.f4091m + 12), this.f5329b);
                    u().i(this.x, t().f6708i);
                }
                int i12 = iC2 + 1;
                if (i12 >= i11) {
                    this.f5347y = null;
                    this.f5348z = -1;
                } else {
                    this.f5347y = (P6.a) this.w.get(i12);
                    this.f5348z = i12;
                }
                break;
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // p114i7.c
    public final void Y(com.realsil.sdk.bbpro.core.transportlayer.AckPacket r5) {
        /*
            r4 = this;
            int r0 = r5.getToAckId()
            byte r1 = r5.getStatus()
            java.util.HashMap r2 = r4.k0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L1d
            java.util.HashMap r2 = r4.k0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r2.put(r3, r5)
        L1d:
            r2 = 1536(0x600, float:2.152E-42)
            if (r0 == r2) goto L30
            switch(r0) {
                case 1538: goto L28;
                case 1539: goto L28;
                case 1540: goto L28;
                case 1541: goto L28;
                case 1542: goto L28;
                case 1543: goto L28;
                case 1544: goto L28;
                case 1545: goto L28;
                default: goto L24;
            }
        L24:
            switch(r0) {
                case 1551: goto L28;
                case 1552: goto L28;
                case 1553: goto L28;
                case 1554: goto L28;
                case 1555: goto L28;
                case 1556: goto L28;
                case 1557: goto L28;
                case 1558: goto L28;
                default: goto L27;
            }
        L27:
            goto L37
        L28:
            byte r5 = r5.getStatus()
            r4.i0(r5)
            return
        L30:
            r5 = 2
            if (r1 == r5) goto L38
            r5 = 1
            if (r1 != r5) goto L37
            goto L38
        L37:
            return
        L38:
            boolean r5 = r4.f5328a
            java.lang.String r0 = "CMD_OTA_GET_DEVICE_INFO not support"
            F6.b.l(r0, r5)
            r5 = 281(0x119, float:3.94E-43)
            r4.f5307D = r5
            r5 = 0
            r4.f5340p = r5
            java.util.HashSet r5 = r4.f31123j0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r5.remove(r0)
            r4.H()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.b.Y(com.realsil.sdk.bbpro.core.transportlayer.AckPacket):void");
    }

    @Override // p114i7.c
    public final void Z(TransportLayerPacket transportLayerPacket) {
        int opcode = transportLayerPacket.getOpcode();
        transportLayerPacket.getPayload();
        byte[] parameters = transportLayerPacket.getParameters();
        switch (opcode) {
            case 1536:
            case 1537:
            case 1544:
            case 1545:
            case 1549:
                if (!this.f31123j0.contains(Integer.valueOf(opcode))) {
                    F6.b.e(String.format("not expect event: 0x%04X", Integer.valueOf(opcode)), this.f5328a);
                    return;
                } else {
                    this.f31123j0.remove(Integer.valueOf(opcode));
                    this.f5340p = parameters;
                    H();
                    return;
                }
            case 1538:
            case 1540:
            case 1541:
            case 1542:
            case 1543:
            case 1547:
            case 1550:
            case 1551:
            case 1552:
            case 1553:
            case 1554:
                synchronized (this.f5315L) {
                    this.f31121h0 = parameters;
                    this.f31122i0 = true;
                    this.f5315L.notifyAll();
                    break;
                }
                return;
            case 1539:
            case 1546:
            case 1548:
            default:
                return;
        }
    }

    @Override // p114i7.c
    public final void b0(boolean z10) throws OtaException {
        w0((byte) 0);
    }

    @Override // V6.a
    public final void i(int i3, boolean z10) {
        if (i3 != 0) {
            try {
                int iMax = Math.max(i3 - 12, 0);
                byte[] bArr = new byte[u().f6722a];
                if (z10) {
                    this.x.C(bArr, iMax);
                } else {
                    this.x.read(bArr, 0, iMax);
                }
            } catch (IOException e10) {
                F6.b.k(e10.toString());
                return;
            }
        }
        u().m(i3);
    }

    @Override // p114i7.c
    public final boolean o0() {
        try {
            if (this.f5328a) {
                F6.b.i(String.format("<< CMD_OTA_RESET (0x%04X)", 1541));
            }
            return d0(new Command.Builder().writeType(2).packet(1541, null).build(), true);
        } catch (DfuException e10) {
            F6.b.k(String.format("Send CMD_OTA_RESET failed, ignore it, error code= 0x%04X", Integer.valueOf(e10.getErrCode())));
            this.f5307D = 0;
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[Catch: DfuException -> 0x00e1, TryCatch #0 {DfuException -> 0x00e1, blocks: (B:38:0x00bd, B:40:0x00c5, B:42:0x00ce), top: B:60:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: DfuException -> 0x00e1, TRY_LEAVE, TryCatch #0 {DfuException -> 0x00e1, blocks: (B:38:0x00bd, B:40:0x00c5, B:42:0x00ce), top: B:60:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[SYNTHETIC] */
    public boolean p0() throws OtaException {
        int i3;
        byte b10;
        switch (this.f33771n0) {
            case 1:
                boolean zQ0 = q0();
                if (!zQ0) {
                    return false;
                }
                if (!this.j) {
                    F6.b.j(String.format("<< CMD_ENTER_NORMAL_OTA_MODE (0x%04X)", 1557), this.f5329b);
                    if (!g0(1557, new byte[0])) {
                        throw new OtaException("enterOtaModeProcedure failed", 512);
                    }
                    try {
                        byte[] bArrN0 = n0();
                        if (bArrN0.length > 0) {
                            byte b11 = bArrN0[0];
                            if (b11 != 1) {
                                F6.b.k(String.format("enterOtaModeProcedure failed, status=0x%02X", Byte.valueOf(b11)));
                                E(DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                                return false;
                            }
                            F6.b.j("enterOtaModeProcedure success", this.f5329b);
                            F6.b.e("wait device to reboot ...", this.f5328a);
                            try {
                                Thread.sleep(((long) t().f6692L) * 1000);
                                break;
                            } catch (InterruptedException unused) {
                            }
                            for (i3 = 0; i3 < 3; i3++) {
                                try {
                                    Thread.sleep(2000L);
                                    break;
                                } catch (InterruptedException unused2) {
                                }
                                if (W(this.f5309F, 1) == 0) {
                                    F6.b.j(String.format("<< CMD_CHECK_NORMAL_OTA_MODE (0x%04X)", 1558), this.f5329b);
                                    if (g0(1558, new byte[0])) {
                                        throw new OtaException("checkNormalOtaMode failed", 512);
                                    }
                                    try {
                                        b10 = n0()[0];
                                        if (b10 == 1) {
                                            F6.b.j("checkNormalOtaMode success", this.f5329b);
                                            zQ0 = true;
                                        } else {
                                            F6.b.k(String.format("checkNormalOtaMode failed, status=0x%02X", Byte.valueOf(b10)));
                                            zQ0 = false;
                                        }
                                    } catch (DfuException unused3) {
                                        F6.b.k("checkNormalOtaMode failed, ignore it.");
                                        this.f5307D = 0;
                                    }
                                    if (zQ0) {
                                        if (!zQ0) {
                                            throw new OtaException("enter normal ota mode failed", DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
                                        }
                                    }
                                }
                            }
                            if (!zQ0) {
                                throw new OtaException("enter normal ota mode failed", DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
                            }
                        } else {
                            BluetoothSppPeripheral bluetoothSppPeripheral = this.f31124l0;
                            if (!(bluetoothSppPeripheral == null ? true : bluetoothSppPeripheral.isDisConnected())) {
                                F6.b.k("enterOtaModeProcedure failed without response");
                                E(DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                                return false;
                            }
                            F6.b.e("wait device to reboot ...", this.f5328a);
                            Thread.sleep(((long) t().f6692L) * 1000);
                            while (i3 < 3) {
                                Thread.sleep(2000L);
                                if (W(this.f5309F, 1) == 0) {
                                    F6.b.j(String.format("<< CMD_CHECK_NORMAL_OTA_MODE (0x%04X)", 1558), this.f5329b);
                                    if (g0(1558, new byte[0])) {
                                        throw new OtaException("checkNormalOtaMode failed", 512);
                                    }
                                    b10 = n0()[0];
                                    if (b10 == 1) {
                                        F6.b.j("checkNormalOtaMode success", this.f5329b);
                                        zQ0 = true;
                                    } else {
                                        F6.b.k(String.format("checkNormalOtaMode failed, status=0x%02X", Byte.valueOf(b10)));
                                        zQ0 = false;
                                    }
                                    if (zQ0) {
                                        if (!zQ0) {
                                            throw new OtaException("enter normal ota mode failed", DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
                                        }
                                    }
                                }
                            }
                            if (!zQ0) {
                                throw new OtaException("enter normal ota mode failed", DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
                            }
                        }
                    } catch (DfuException unused4) {
                        F6.b.k("enterOtaModeProcedure failed, ignore it.");
                        this.f5307D = 0;
                    }
                }
                this.j = true;
                return true;
            default:
                return q0();
        }
    }

    @Override // V6.a
    public final void q() {
        switch (this.f33771n0) {
            case 0:
                try {
                    int iZ = z();
                    if (iZ == 0) {
                        I(514);
                        this.f5309F = this.f5310G;
                        this.j = true;
                        m();
                        this.f5327Y = false;
                        if (v0()) {
                            l0();
                        }
                        n(this.x);
                        F6.b.j("DfuTask complete", this.f5329b);
                        if (this.f5346v == 525) {
                            I(259);
                        }
                    } else {
                        E(iZ);
                    }
                } catch (DfuException e10) {
                    F6.b.k(e10.toString());
                    E(e10.getErrCode());
                } catch (Exception e11) {
                    F6.b.k(e11.toString());
                    E(0);
                }
                break;
            default:
                try {
                    int iZ2 = z();
                    if (iZ2 == 0) {
                        I(514);
                        this.f5309F = this.f5310G;
                        this.j = false;
                        m();
                        this.f5327Y = false;
                        if (v0()) {
                            l0();
                        }
                        n(this.x);
                        F6.b.j("DfuTask complete", this.f5329b);
                        if (this.f5346v == 525) {
                            I(259);
                        }
                    } else {
                        E(iZ2);
                    }
                } catch (DfuException e12) {
                    F6.b.k(e12.toString());
                    E(e12.getErrCode());
                } catch (Exception e13) {
                    F6.b.k(e13.toString());
                    E(0);
                }
                break;
        }
    }

    public final boolean q0() throws OtaException {
        String str = this.f5309F;
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(516);
        int iW = W(str, t().x);
        if (iW != 0) {
            if (iW == 4128) {
                throw new OtaException("aborted, connectRemoteDevice failed", iW);
            }
            F6.b.d(String.format("connect failed:0x%04X", Integer.valueOf(iW)));
            f fVar = new f(32);
            fVar.j = 31000L;
            O(fVar);
            int iW2 = W(str, t().x);
            if (iW2 != 0) {
                if (iW2 == 4128) {
                    throw new OtaException("aborted, connectRemoteDevice failed", iW2);
                }
                throw new OtaException("connectRemoteDevice failed", iW2);
            }
        }
        if (this.f5335i) {
            T();
        } else {
            this.f5335i = false;
            if (this.f5334h) {
                E(4128);
            } else {
                I(517);
                try {
                    Thread.sleep(1500L);
                } catch (InterruptedException unused) {
                }
                i iVar = this.f5325W;
                if (iVar != null) {
                    try {
                        g0(1554, new byte[]{(byte) (iVar.f6737a & 255)});
                    } catch (Exception unused2) {
                        F6.b.j("CMD_OTA_TEST error, ignore", this.f5328a);
                    }
                }
                this.f5316M = new k(this.f5330d);
                F6.b.j(String.format("<< CMD_GET_TARGET_INFO (0x%04X)", 1536), this.f5329b);
                byte[] bArrE0 = e0(1536, 1536, null);
                if (bArrE0 == null) {
                    F6.b.l("Get dev info failed", this.f5328a);
                    throw new OtaException("get remote dev info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
                }
                if (this.f5330d == 22) {
                    v().u(bArrE0);
                } else {
                    v().q(bArrE0);
                }
                F6.b.j(String.format("<< CMD_OTA_GET_IMAGE_INFO (0x%04X), bank=0x00", 1537), this.f5328a);
                v().x(e0(1537, 1537, new byte[]{0}));
                if (v().f6756O && v().f6777g >= 5) {
                    F6.b.j(String.format("<< CMD_OTA_GET_IMAGE_INFO (0x%04X), bank=0x01", 1537), this.f5328a);
                    v().x(e0(1537, 1537, new byte[]{1}));
                }
                if (v().f6755N == 3) {
                    F6.b.j(String.format("<< CMD_OTA_IMAGE_SECTION_SIZE_INFO (0x%04X)", 1546), this.f5329b);
                    v().w(e0(1546, 1544, null));
                }
                if (this.f5328a) {
                    F6.b.d(v().toString());
                }
                U();
                this.f5335i = true;
                F6.b.e("Ota Environment prepared.", this.f5328a);
            }
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    public final void r0() {
        if (this.f5319P != 0) {
            if ((v().f6776f == 4 || v().f6776f == 6 || v().f6776f == 8 || v().f6776f == 13) && v().f6777g <= 4) {
                F6.b.e("clear soc data", this.f5328a);
                o0();
            }
            this.f5319P = 0;
        }
    }

    public final boolean s0() throws OtaException {
        F6.b.j(String.format("<< CMD_OTA_BUFFER_CHECK_ENABLE (0x%04X)", 1543), this.f5328a);
        if (!g0(1543, null)) {
            F6.b.d("enableBufferCheck failed");
            return false;
        }
        try {
            F6.b.j("... Reading OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE response", this.f5329b);
            p160m7.d dVarA = p160m7.d.a(n0());
            F6.b.j(dVarA.toString(), this.f5329b);
            if (dVarA.f35891a != 1) {
                F6.b.e("enableBufferCheck failed", this.f5328a);
                return false;
            }
            int i3 = v().f6765Y;
            a(dVarA.f35892b);
            this.f5322S = p000a.b.d(2, i3, 256);
            return true;
        } catch (DfuException unused) {
            F6.b.k("wait EnableBufferCheckRsp timeout");
            this.f5307D = DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE;
            throw new OtaException("enableBufferCheck timeout", DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
        }
    }

    public final void t0() {
        int i3 = v().f6777g;
        int i10 = u().f6729i;
        int i11 = u().f6725e + 1;
        int i12 = u().f6724d;
        p114i7.a aVar = new p114i7.a(8);
        aVar.f31114d = i10;
        aVar.f31115e = i11;
        aVar.f31116f = i12;
        X(aVar);
    }

    public final void u0() throws OtaException {
        int i3 = this.x.r() + 1 > 16 ? 32 : 16;
        byte[] bArr = new byte[i3];
        P6.a aVar = this.x;
        System.arraycopy(aVar.f4098t, 0, bArr, 0, aVar.r());
        int iR = this.x.r();
        if (this.x.f4079I) {
            bArr[iR] = 3;
        }
        if (v().f6780l) {
            d(bArr, i3);
        }
        g0(1538, bArr);
        F6.b.j("... Reading CMD_OTA_START notification", this.f5329b);
        byte b10 = n0()[0];
        if (b10 == 1) {
            return;
        }
        F6.b.k(String.format("start dfu failed (0x%02X)", Byte.valueOf(b10)));
        throw new OtaException("start dfu failed", b10 | 512);
    }

    public final boolean v0() {
        switch (this.f33771n0) {
            case 0:
                boolean z10 = false;
                while (!this.f5334h) {
                    try {
                        if (!p0()) {
                            return false;
                        }
                        this.f5327Y = true;
                        int iA = A();
                        if (iA == 0) {
                            return false;
                        }
                        if (iA == 3) {
                            z10 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (z10) {
                        }
                    } catch (DfuException e10) {
                        F6.b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                        a0(e10);
                    }
                    return z10;
                }
                E(4128);
                return false;
            default:
                boolean z11 = false;
                while (!this.f5334h) {
                    try {
                        if (!p0()) {
                            return false;
                        }
                        this.f5327Y = true;
                        int iA2 = A();
                        if (iA2 == 0) {
                            return false;
                        }
                        if (iA2 == 3) {
                            z11 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused2) {
                        }
                        if (z11) {
                        }
                    } catch (DfuException e11) {
                        F6.b.k(R5.a.N(this.f5346v) + ", " + e11.toString());
                        a0(e11);
                    }
                    return z11;
                }
                E(4128);
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public final void w0(byte b10) throws OtaException {
        int errCode;
        boolean zG0;
        BluetoothSppPeripheral bluetoothSppPeripheral;
        boolean zIsDisConnected;
        boolean z10 = true;
        byte[] bArr = {b10};
        I(524);
        try {
            F6.b.e(String.format("<< CMD_OTA_ACTIVE_RESET(0x%04X)", 1542), this.f5328a);
            zG0 = g0(1542, bArr);
        } catch (DfuException e10) {
            errCode = 4128;
            if (e10.getErrCode() != 4128) {
                if (t().k) {
                    F6.b.k("active cmd has no response, notify error");
                    errCode = e10.getErrCode();
                } else {
                    F6.b.e("active cmd has no response, ignore", this.f5328a);
                    zG0 = true;
                }
            }
            zG0 = false;
            if (zG0) {
                try {
                    F6.b.j("... Reading CMD_OTA_ACTIVE_RESET notification", this.f5328a);
                    h0(1600L);
                    z10 = zG0;
                } catch (DfuException e11) {
                    F6.b.k("Read CMD_OTA_ACTIVE_RESET notification failed");
                    errCode = e11.getErrCode();
                    z10 = false;
                }
            } else {
                bluetoothSppPeripheral = this.f31124l0;
                if (bluetoothSppPeripheral == null) {
                    zIsDisConnected = true;
                } else {
                    zIsDisConnected = bluetoothSppPeripheral.isDisConnected();
                }
                if (zIsDisConnected) {
                    F6.b.i("connection maybe lost");
                } else {
                    z10 = zG0;
                }
            }
            if (z10) {
                throw new OtaException(errCode);
            }
            F6.b.d("image active success");
            if (z10) {
                if (p()) {
                    N();
                } else {
                    F6.b.e("device already disconnected", this.f5328a);
                }
                n(this.x);
            }
        }
        errCode = 0;
        if (zG0) {
            F6.b.j("... Reading CMD_OTA_ACTIVE_RESET notification", this.f5328a);
            h0(1600L);
            z10 = zG0;
        } else {
            bluetoothSppPeripheral = this.f31124l0;
            if (bluetoothSppPeripheral == null) {
                zIsDisConnected = true;
            } else {
                zIsDisConnected = bluetoothSppPeripheral.isDisConnected();
            }
            if (zIsDisConnected) {
                F6.b.i("connection maybe lost");
            } else {
                z10 = zG0;
            }
        }
        if (z10) {
            throw new OtaException(errCode);
        }
        F6.b.d("image active success");
        if (z10) {
            if (p()) {
                N();
            } else {
                F6.b.e("device already disconnected", this.f5328a);
            }
            n(this.x);
        }
    }

    public final void x0(int i3, byte b10) throws OtaException {
        byte[] bArr = {(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), b10};
        F6.b.j(String.format("<< CMD_OTA_VALID (0x%04X)", 1540), this.f5329b);
        if (!g0(1540, bArr)) {
            throw new OtaException("Validate FW failed", 512);
        }
        byte b11 = h0(p000a.b.l(u().f6722a))[0];
        if (b11 == 1) {
            F6.b.j("validate success", this.f5329b);
        } else {
            F6.b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b11)));
            throw new OtaException("Validate FW failed", b11 | 512);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[Catch: IOException -> 0x01b8, TryCatch #0 {IOException -> 0x01b8, blocks: (B:10:0x0023, B:13:0x002c, B:15:0x0032, B:17:0x004c, B:18:0x0051, B:23:0x0079, B:25:0x0084, B:20:0x005c, B:22:0x0066, B:12:0x0029), top: B:67:0x0023 }] */
    public final void y0() throws OtaException, LoadFileException {
        int iC;
        boolean z10;
        F6.b.j("updateImageWithBufferCheck", this.f5328a);
        this.f5307D = 0;
        this.f5345u = false;
        int i3 = 0;
        while (!this.f5345u) {
            if (this.f5334h) {
                throw new OtaException("user aborted", 4128);
            }
            byte[] bArr = new byte[this.f5321R];
            int i10 = this.f5322S;
            byte[] bArr2 = new byte[i10];
            do {
                if (i3 <= 0) {
                    try {
                        if (!k0()) {
                            V();
                        }
                    } catch (IOException unused) {
                        throw new OtaException("Error while reading file", 257);
                    }
                } else {
                    V();
                }
                int i11 = this.f5319P;
                int i12 = 12;
                if (i11 == 0) {
                    int i13 = this.f5321R - this.f5320Q;
                    byte[] bArr3 = new byte[i13];
                    System.arraycopy(this.x.f4088h, 0, bArr3, 0, 12);
                    int i14 = i13 - 12;
                    byte[] bArr4 = new byte[i14];
                    int iC2 = this.x.C(bArr4, i14);
                    if (iC2 > 0) {
                        System.arraycopy(bArr4, 0, bArr3, 12, iC2);
                        i12 = iC2 + 12;
                    }
                    u().m(0);
                    bArr = bArr3;
                } else {
                    if (i11 == 12) {
                        iC = this.x.C(bArr, bArr.length - 12);
                    } else {
                        iC = this.x.C(bArr, Math.min(this.f5321R, this.x.F()));
                    }
                    i12 = iC;
                }
                int iB = u().b(i12);
                if (iB != bArr.length) {
                    F6.b.e("Reach the bottom of the image: " + iB, this.f5328a);
                }
                F6.b.i(u().toString());
                if (iB <= 0) {
                    if (u().j()) {
                        F6.b.h("image file has already been send over");
                        break;
                    }
                    F6.b.k("Error while reading file with size: " + iB);
                    throw new OtaException("Error while reading file", 257);
                }
                if (v().f6780l) {
                    d(bArr, iB);
                }
                int i15 = 0;
                while (i15 < iB) {
                    int iMin = Math.min(i10, iB - i15);
                    System.arraycopy(bArr, i15, bArr2, 0, iMin);
                    i15 += iMin;
                    if (d0(d.a(t().a().c, iMin, bArr2), false)) {
                        u().a(iMin);
                        G();
                    }
                    h();
                }
                short sE = p000a.b.e(bArr, iB);
                p160m7.b bVar = new p160m7.b(8);
                bVar.f35887d = iB;
                bVar.f35888e = sE;
                X(bVar);
                F6.b.j(String.format("... waiting EVENT_OTA_BUFFER_CHECK(0x%04X)response", 1542), this.f5328a);
                p160m7.a aVarA = p160m7.a.a(n0());
                byte b10 = aVarA.f35885a;
                z10 = true;
                if (b10 == 1) {
                    int i16 = aVarA.f35886b;
                    this.f5319P = i16;
                    F6.b.j(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(i16), Integer.valueOf(this.f5319P)), this.f5329b);
                } else {
                    if (b10 != 5 && b10 != 6) {
                        throw new OtaException("buffer check failed", aVarA.f35885a | 512);
                    }
                    F6.b.k(String.format("buffer check failed, status=0x%02X ", Byte.valueOf(b10)));
                    z10 = false;
                }
                if (z10) {
                    i3 = 0;
                } else {
                    u().a(0 - iB);
                    i3++;
                }
                if (i3 >= 3) {
                    F6.b.k("Error while buffer check, reach max try times: " + i3 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                    throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                }
            } while (!z10);
        }
    }

    public final void z0(int i3) throws OtaException {
        p148l7.a aVar = new p148l7.a(1);
        aVar.f35643e = i3;
        X(aVar);
        F6.b.j("... Reading CMD_OTA_IMAGE_INFO notification", this.f5329b);
        n nVarA = n.a(n0());
        if (nVarA == null || nVarA.f6360b != 1) {
            F6.b.k(String.format("0x%02X, Get target image info failed", Integer.valueOf(DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED)));
            throw new OtaException("Get target image info failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
        }
        if (this.f5329b) {
            F6.b.i(nVarA.toString());
        }
        this.f5319P = nVarA.f6361d;
        this.f5320Q = nVarA.f6362e;
    }
}
