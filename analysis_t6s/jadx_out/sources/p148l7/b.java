package p148l7;

import P6.a;
import Y6.n;
import Z6.k;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.th3rdwave.safeareacontext.g;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import p114i7.c;
import p114i7.d;
import p167n.B;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {
    @Override // p114i7.c
    public final void Y(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        if (this.k0.containsKey(Integer.valueOf(toAckId))) {
            this.k0.put(Integer.valueOf(toAckId), ackPacket);
        }
        switch (toAckId) {
            case 1536:
                if (status == 2 || status == 1) {
                    F6.b.k("CMD_OTA_GET_DEVICE_INFO not support");
                    this.f5307D = DfuException.ERROR_DFU_SPP_OTA_NOT_SUPPORTED;
                    this.f5340p = null;
                    this.f31123j0.remove(1536);
                    H();
                    return;
                }
                return;
            case 1537:
            default:
                return;
            case 1538:
            case 1540:
            case 1541:
            case 1542:
            case 1543:
            case 1544:
            case 1545:
                i0(ackPacket.getStatus());
                break;
            case 1539:
                break;
        }
        if (ackPacket.getStatus() != 0) {
            this.f5344t = true;
            x();
        }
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
                if (!this.f31123j0.contains(Integer.valueOf(opcode))) {
                    F6.b.k(String.format("not expect event: 0x%04X", Integer.valueOf(opcode)));
                    return;
                }
                this.f31123j0.remove(Integer.valueOf(opcode));
                this.f5340p = parameters;
                H();
                return;
            case 1538:
            case 1540:
            case 1541:
            case 1542:
            case 1543:
                synchronized (this.f5315L) {
                    this.f31121h0 = parameters;
                    this.f31122i0 = true;
                    this.f5315L.notifyAll();
                    break;
                }
                return;
            case 1539:
                if (((parameters == null || parameters.length <= 0) ? (byte) 1 : parameters[0]) == 1) {
                    this.f5344t = false;
                } else {
                    this.f5344t = true;
                }
                x();
                return;
            default:
                return;
        }
    }

    @Override // p114i7.c
    public final void b0(boolean z10) {
        u0();
    }

    @Override // p114i7.c
    public final boolean o0() {
        try {
            F6.b.e(String.format("<< CMD_OTA_RESET (0x%04X)", 1541), this.f5328a);
            return g0(1541, null);
        } catch (DfuException e10) {
            F6.b.k(String.format("Send CMD_OTA_RESET failed, ignore it, errorcode= 0x%04X", Integer.valueOf(e10.getErrCode())));
            this.f5307D = 0;
            return false;
        }
    }

    public final boolean p0() throws OtaException {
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
                this.f5316M = new k(this.f5330d);
                F6.b.j(String.format("<< CMD_OTA_GET_DEVICE_INFO (0x%04X)", 1536), this.f5329b);
                byte[] bArrE0 = e0(1536, 1536, null);
                if (bArrE0 == null) {
                    F6.b.f("Get dev info failed");
                    throw new OtaException("get remote dev info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
                }
                F6.b.i(g.d(bArrE0));
                v().o(0, bArrE0);
                a(v().f6744C);
                if (this.f5328a) {
                    F6.b.d(v().toString());
                }
                if (v().f6785q) {
                    F6.b.e(String.format("<< CMD_OTA_GET_OTHER_INFO (0x%04X)", 1547), this.f5328a);
                    byte[] bArrE1 = e0(1547, 1545, null);
                    if (bArrE1 == null || bArrE1.length <= 0) {
                        v().f6790v = 0;
                    } else {
                        v().f6790v = bArrE1[0] & 1;
                    }
                    if (v().f6790v != 0) {
                        throw new OtaException("rws state not ready", 282);
                    }
                }
                F6.b.e(String.format("<< CMD_OTA_GET_IMAGE_INFO (0x%04X)", 1537), this.f5328a);
                v().v(e0(1537, 1536, null));
                if (this.f5328a) {
                    F6.b.d(v().toString());
                }
                U();
                this.f5335i = true;
                F6.b.d("Ota Environment prepared.");
            }
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    @Override // V6.a
    public final void q() {
        try {
            int iZ = z();
            if (iZ != 0) {
                E(iZ);
                return;
            }
            I(514);
            this.f5309F = this.f5310G;
            this.j = true;
            m();
            if (q0()) {
                if (v().f6785q) {
                    u0();
                    I(522);
                    this.j = true;
                    this.f5335i = false;
                    m();
                    F6.b.j("wait master to handover ...", this.f5328a);
                    try {
                        Thread.sleep(((long) t().f6692L) * 1000);
                    } catch (InterruptedException unused) {
                    }
                    if (q0()) {
                        l0();
                    }
                } else {
                    l0();
                }
            }
            n(this.x);
            if (this.f5328a) {
                F6.b.d("DfuThread stopped");
            }
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            E(0);
        }
    }

    public final boolean q0() {
        a aVar;
        boolean z10 = false;
        while (!this.f5334h) {
            try {
                if (p0() && r0()) {
                    B();
                    if (u().k()) {
                        F6.b.d("no pending image file to upload.");
                        u().f6730l = this.f5304A;
                        z10 = true;
                    } else {
                        F6.b.e("has pending image file to upload", this.f5328a);
                        if (v().f6755N == 1) {
                            this.f5309F = this.f5310G;
                            this.j = true;
                            m();
                            u0();
                            C();
                        } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && c0(aVar, this.f5304A, v().f6745D * 4096)) {
                            F6.b.d("make device to enter the ota advertiser mode, and let the app continue update imae");
                            this.j = true;
                            m();
                            s0();
                            C();
                        }
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                    if (z10) {
                        return z10;
                    }
                }
                return false;
            } catch (DfuException e10) {
                F6.b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                a0(e10);
            }
        }
        E(4128);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01ee A[Catch: IOException -> 0x03b9, TryCatch #0 {IOException -> 0x03b9, blocks: (B:61:0x01e0, B:63:0x01e5, B:66:0x01f1, B:68:0x01f5, B:72:0x022f, B:74:0x0239, B:76:0x023d, B:70:0x0214, B:71:0x021d, B:65:0x01ee), top: B:178:0x01e0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v100 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r21v0, types: [V6.a, X6.b, i7.c, l7.b] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v46 */
    public final boolean r0() throws OtaException, LoadFileException {
        int i3;
        int iC;
        int iC2;
        boolean z10;
        ?? r3;
        boolean z11 = false;
        if (!m0()) {
            return false;
        }
        if (this.f5328a) {
            F6.b.i("isBufferCheckEnabled=" + v().k);
        }
        char c = 2;
        char c10 = 3;
        byte b10 = 1;
        if (v().k) {
            F6.b.e(String.format("<< CMD_OTA_BUFFER_CHECK_ENABLE (0x%04X)", 1543), this.f5328a);
            g0(1543, null);
            try {
                F6.b.e("... Reading OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE notification", this.f5329b);
                byte[] bArrN0 = n0();
                if (bArrN0[0] == 1) {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrN0);
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                    int i10 = (((short) (byteBufferWrap.get(2) & 255)) << 8) | ((short) (byteBufferWrap.get(1) & 255));
                    int i11 = ((short) (byteBufferWrap.get(3) & 255)) | (((short) (byteBufferWrap.get(4) & 255)) << 8);
                    F6.b.j("maxBufferSize=" + i10 + ", bufferCheckMtuSize=" + i11, this.f5328a);
                    a(i10);
                    this.f5322S = p000a.b.d(2, i11, 256);
                    i3 = 1;
                } else {
                    i3 = 0;
                }
            } catch (DfuException unused) {
                F6.b.k("Read DFU_REPORT_OTA_FUNCTION_VERSION failed, just think remote is normal function.");
                this.f5307D = 0;
            }
            this.f5318O = i3;
        } else {
            this.f5318O = 0;
        }
        if (this.f5328a) {
            B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
        }
        u().o();
        int i12 = u().f6729i;
        a aVar = new a(0);
        aVar.f35643e = i12;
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
        if (!t().j) {
            this.f5319P = 0;
        }
        int i13 = 12;
        if (this.f5319P == 0) {
            F6.b.j(String.format("<< CMD_OTA_START(0x%04X)", 1538), this.f5328a);
            byte[] bArr = new byte[16];
            System.arraycopy(this.x.f4088h, 0, bArr, 0, 12);
            if (v().f6780l) {
                g0(1538, f(bArr, 0, 16));
            } else {
                g0(1538, bArr);
            }
            F6.b.j("... Reading CMD_OTA_START notification", this.f5329b);
            byte b11 = n0()[0];
            if (b11 != 1) {
                F6.b.k(String.format("start dfu failed(0x%02X)", Byte.valueOf(b11)));
                throw new OtaException("start dfu failed", b11 | 512);
            }
        }
        if (this.f5319P - 12 < u().f6722a) {
            j0(u().f6729i);
            if (this.f5318O == 1) {
                if (this.f5328a) {
                    F6.b.i("updateImageWithCheckBufferForBeeUpdate");
                }
                this.f5307D = 0;
                this.f5345u = false;
                ?? r5 = 0;
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    int i14 = this.f5321R;
                    c = c;
                    byte[] bArr2 = new byte[i14];
                    int i15 = this.f5322S;
                    char c11 = c10;
                    byte[] bArr3 = new byte[i15];
                    r5 = r5;
                    while (true) {
                        byte b12 = b10;
                        F6.b.i(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                        if (r5 <= 0) {
                            try {
                                int i16 = this.f5319P;
                                if (i16 != -1 && i16 != u().f6723b + i13) {
                                    V();
                                }
                            } catch (IOException unused2) {
                                throw new OtaException("Error while reading file", 257);
                            }
                        } else {
                            V();
                        }
                        int i17 = this.f5319P;
                        if (i17 == 0) {
                            System.arraycopy(this.x.f4088h, z11 ? 1 : 0, bArr2, z11 ? 1 : 0, i13);
                            int i18 = i14 - 12;
                            byte[] bArr4 = new byte[i18];
                            System.arraycopy(bArr4, z11 ? 1 : 0, bArr2, i13, this.x.C(bArr4, i18));
                            u().m(z11 ? 1 : 0);
                            iC2 = i14;
                        } else {
                            iC2 = i17 == i13 ? this.x.C(bArr2, i14 - 12) : this.x.C(bArr2, Math.min(this.f5321R, this.x.F()));
                        }
                        int iB = u().b(iC2);
                        if (iB != i14 && this.f5328a) {
                            F6.b.d("Reach the bottom of the image: " + iB);
                        }
                        F6.b.i(u().toString());
                        if (iB <= 0) {
                            if (u().j()) {
                                F6.b.h("image file has already been send over");
                                c10 = c11;
                                b10 = b12;
                                break;
                            }
                            F6.b.f("Error while reading file with size: " + iB);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            d(bArr2, iB);
                        }
                        int i19 = z11 ? 1 : 0;
                        while (i19 < iB) {
                            int iMin = Math.min(i15, iB - i19);
                            System.arraycopy(bArr2, i19, bArr3, z11 ? 1 : 0, iMin);
                            i19 += iMin;
                            if (d0(d.b(iMin, bArr3), z11)) {
                                u().a(iMin);
                                G();
                            }
                            h();
                        }
                        short sE = p000a.b.e(bArr2, iB);
                        if (this.f5328a) {
                            F6.b.i(String.format("<< CMD_OTA_BUFFER_CHECK(0x%04X)", 1544));
                        }
                        byte b13 = (byte) (sE & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                        boolean z12 = r5 == true ? 1 : 0;
                        byte[] bArr5 = new byte[4];
                        bArr5[z11] = (byte) (iB & 255);
                        bArr5[b12] = (byte) (iB >> 8);
                        bArr5[c] = b13;
                        bArr5[c11] = (byte) ((sE >> 8) & 255);
                        g0(1544, bArr5);
                        if (this.f5328a) {
                            F6.b.i(String.format("... waiting EVENT_OTA_BUFFER_CHECK(0x%04X)response", 1542));
                        }
                        byte[] bArrN1 = n0();
                        byte b14 = bArrN1[z11];
                        if (b14 == b12) {
                            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrN1);
                            byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                            int i20 = byteBufferWrap2.getInt(1);
                            this.f5319P = i20;
                            if (this.f5328a) {
                                F6.b.d(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(i20), Integer.valueOf(this.f5319P)));
                            }
                            z10 = true;
                        } else {
                            if (b14 != 5 && b14 != 6) {
                                throw new OtaException("buffer check failed", b14 | 512);
                            }
                            z10 = z11 ? 1 : 0;
                        }
                        if (z10) {
                            r3 = z11;
                        } else {
                            int i21 = (z12 ? 1 : 0) + 1;
                            F6.b.d("check failed, retransTimes: " + i21);
                            r3 = i21;
                        }
                        if (r3 >= c11) {
                            F6.b.k("Error while buffer check, reach max try times: " + r3 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                            throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                        }
                        if (z10) {
                            r5 = r3;
                            z11 = z11;
                            c10 = 3;
                            b10 = 1;
                            i13 = 12;
                            break;
                        }
                        r5 = r3;
                        z11 = z11;
                        b10 = 1;
                        i13 = 12;
                        c11 = 3;
                    }
                }
            } else {
                a aVar2 = this.x;
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i22 = this.f5314K;
                byte[] bArr6 = new byte[i22];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    L();
                    F6.b.i(u().toString());
                    try {
                        u().getClass();
                        if (this.f5319P == 0) {
                            int i23 = this.f5314K;
                            byte[] bArr7 = new byte[i23];
                            aVar2.C(bArr7, i23 - 12);
                            System.arraycopy(aVar2.f4088h, 0, bArr6, 0, 12);
                            System.arraycopy(bArr7, 0, bArr6, 12, this.f5314K - 12);
                            iC = this.f5314K;
                        } else {
                            iC = aVar2.C(bArr6, i22);
                        }
                        if (u().f() < this.f5314K) {
                            if (this.f5328a) {
                                F6.b.i("reach the end of the file, only read some");
                            }
                            iC = u().f();
                        }
                        if (iC <= 0) {
                            if (u().j()) {
                                F6.b.h("image file has already been send over");
                                break;
                            }
                            F6.b.f("Error while reading file with size: " + iC);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            for (int i24 = iC; i24 > 0; i24 -= 16) {
                                if (i24 >= 16) {
                                    int i25 = iC - i24;
                                    System.arraycopy(f(bArr6, i25, 16), 0, bArr6, i25, 16);
                                    if (v().f6781m == 0) {
                                        break;
                                    }
                                }
                            }
                        }
                        if (d0(d.b(iC, bArr6), false)) {
                            u().a(iC);
                            G();
                        }
                        h();
                        l();
                    } catch (IOException unused3) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
            }
        } else if (this.f5328a) {
            F6.b.d("Last send reach the bottom");
        }
        u().l();
        int i26 = u().f6729i;
        byte[] bArr8 = {(byte) (i26 & 255), (byte) ((i26 >> 8) & 255), 0};
        F6.b.j(String.format("<< CMD_OTA_VALID (0x%04X)", 1540), this.f5329b);
        if (!g0(1540, bArr8)) {
            throw new OtaException("Validate FW failed", 512);
        }
        F6.b.j("... waiting CMD_OTA_VALID response", this.f5329b);
        byte b15 = h0(p000a.b.l(u().f6722a))[0];
        if (b15 == 1) {
            return true;
        }
        F6.b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b15)));
        throw new OtaException("Validate FW failed", b15 | 512);
    }

    public final void s0() {
        if (t0(new byte[]{1})) {
            if (v().f6785q) {
                F6.b.j("RWS, no need to disconnect manually", this.f5328a);
            } else {
                if (p()) {
                    N();
                } else {
                    F6.b.e("device already disconnected", this.f5328a);
                }
                f0(false);
            }
            n(this.x);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    public final boolean t0(byte[] bArr) throws OtaException {
        int errCode;
        boolean zG0;
        I(524);
        boolean z10 = false;
        try {
            if (this.f5328a) {
                F6.b.d(String.format("<< CMD_OTA_ACTIVE_RESET(0x%04X)", 1542));
            }
            zG0 = g0(1542, bArr);
        } catch (DfuException e10) {
            if (e10.getErrCode() == 4128) {
                errCode = 4128;
            } else if (t().k) {
                F6.b.k("active cmd has no response, notify error");
                errCode = e10.getErrCode();
            } else {
                F6.b.e("active cmd has no response, ignore", this.f5328a);
                zG0 = true;
            }
            if (z10) {
                throw new OtaException(errCode);
            }
            F6.b.d("image active success");
            return z10;
        }
        z10 = zG0;
        errCode = 0;
        if (z10) {
            throw new OtaException(errCode);
        }
        F6.b.d("image active success");
        return z10;
    }

    public final void u0() {
        if (t0(null)) {
            if (v().f6785q) {
                F6.b.j("RWS, no need to disconnect manually", this.f5328a);
            } else {
                if (p()) {
                    N();
                } else {
                    F6.b.e("device already disconnected", this.f5328a);
                }
                f0(false);
            }
            n(this.x);
        }
    }
}
