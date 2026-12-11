package p160m7;

import F6.b;
import P6.a;
import Y6.n;
import Z6.g;
import Z6.i;
import Z6.k;
import android.content.Context;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothSppPeripheral;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p114i7.c;
import p114i7.d;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f35893n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f35894o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final /* synthetic */ int f35895p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Context context, g gVar, Y y6, int i3) {
        super(context, gVar, y6);
        this.f35895p0 = i3;
    }

    @Override // V6.a
    public final int A() throws OtaException {
        b.j("processPushProcedure=", this.f5328a);
        if (!A0()) {
            return 0;
        }
        B();
        if (u().k()) {
            b.d("no pending image file to upload.");
            if (v().f6777g >= 3) {
                H0(u().f6729i, (byte) 1);
            } else {
                H0(u().f6729i, (byte) 0);
            }
            u().f6730l = this.f5304A;
            return 3;
        }
        b.d("has pending image file to upload");
        if (v().f6755N == 1) {
            if (v().f6777g >= 3) {
                H0(u().f6729i, (byte) 1);
            } else {
                H0(u().f6729i, (byte) 0);
            }
            this.f5309F = this.f5310G;
            this.j = true;
            m();
            b0(true);
            u().getClass();
            b(30000L);
            return 2;
        }
        if (v().f6755N != 3) {
            H0(u().f6729i, (byte) 0);
            return 2;
        }
        a aVar = this.f5347y;
        if (aVar == null) {
            if (v().f6777g >= 3) {
                H0(u().f6729i, (byte) 1);
                return 2;
            }
            H0(u().f6729i, (byte) 0);
            return 2;
        }
        if (!c0(aVar, this.f5304A, v().f6745D * 4096)) {
            H0(u().f6729i, (byte) 0);
            return 2;
        }
        if (v().f6777g >= 3) {
            H0(u().f6729i, (byte) 1);
        } else {
            H0(u().f6729i, (byte) 0);
        }
        b.d("make device to enter the ota advertiser mode, and let the app continue update image");
        this.j = true;
        m();
        G0((byte) 1);
        u().getClass();
        b(30000L);
        return 2;
    }

    public final boolean A0() throws OtaException, LoadFileException {
        switch (this.f35895p0) {
            case 0:
                if (!m0()) {
                    return false;
                }
                Q0(u().f6729i);
                if (!t().j) {
                    r0();
                }
                if (this.f5334h) {
                    throw new OtaException("user aborted", 4128);
                }
                b.e("isBufferCheckEnabled=" + v().k, this.f5329b);
                if (v().k && s0()) {
                    this.f5318O = 1;
                } else {
                    this.f5318O = 0;
                }
                b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5329b);
                u().o();
                if (v().f6788t) {
                    z0();
                }
                if (this.f5319P == 0) {
                    if (this.x.f4079I) {
                        I0((byte) 3);
                    } else {
                        I0((byte) 0);
                    }
                }
                if (this.f5319P < u().f6722a) {
                    j0(u().f6729i);
                    if (this.f5318O == 1) {
                        M0();
                    } else {
                        N0(this.x);
                    }
                } else if (this.f5329b) {
                    b.d("Last send reach the bottom");
                }
                u().l();
                return true;
            case 1:
                if (this.f5334h) {
                    E(4128);
                    return false;
                }
                if (!e()) {
                    return false;
                }
                I(521);
                b.e(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)), this.f5328a);
                b.j(u().toString(), this.f5328a);
                b.j("isBufferCheckEnabled=" + v().k, this.f5328a);
                if (v().k && s0()) {
                    this.f5318O = 1;
                } else {
                    this.f5318O = 0;
                }
                b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5328a);
                u().o();
                Q0(u().f6729i);
                if (!t().j) {
                    this.f5319P = 0;
                }
                if (v().f6788t) {
                    z0();
                }
                b.j(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)), this.f5328a);
                if (this.f5319P == 0) {
                    I0((byte) 1);
                }
                if (this.f5319P >= u().f6722a) {
                    b.e("Last send reach the bottom", this.f5329b);
                } else {
                    j0(u().f6729i);
                    if (this.f5318O == 1) {
                        M0();
                    } else {
                        N0(this.x);
                    }
                }
                u().l();
                return true;
            case 2:
                if (this.f5334h) {
                    E(4128);
                    return false;
                }
                if (!e()) {
                    return false;
                }
                I(521);
                if (this.f5328a) {
                    b.d(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)));
                }
                b.i(u().toString());
                Q0(u().f6729i);
                if (!t().j) {
                    r0();
                }
                b.j("isBufferCheckEnabled=" + v().k, this.f5328a);
                if (v().k && s0()) {
                    this.f5318O = 1;
                } else {
                    this.f5318O = 0;
                }
                b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5328a);
                u().o();
                if (v().f6788t) {
                    z0();
                }
                if (this.f5319P == 0) {
                    if (this.x.f4079I) {
                        I0((byte) 3);
                    } else {
                        I0((byte) 0);
                    }
                }
                if (this.f5319P < u().f6722a) {
                    j0(u().f6729i);
                    if (this.f5318O == 1) {
                        M0();
                    } else {
                        N0(this.x);
                    }
                } else if (this.f5329b) {
                    b.d("Last send reach the bottom");
                }
                u().l();
                return true;
            default:
                if (this.f5334h) {
                    E(4128);
                    return false;
                }
                if (!e()) {
                    return false;
                }
                I(521);
                if (this.f5328a) {
                    b.d(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)));
                }
                b.i(u().toString());
                Q0(u().f6729i);
                if (!t().j) {
                    r0();
                }
                b.j("isBufferCheckEnabled=" + v().k, this.f5328a);
                if (v().k && s0()) {
                    this.f5318O = 1;
                } else {
                    this.f5318O = 0;
                }
                b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5328a);
                u().o();
                if (v().f6788t) {
                    z0();
                }
                if (this.f5319P == 0) {
                    I0((byte) 2);
                }
                if (this.f5319P < u().f6722a) {
                    j0(u().f6729i);
                    if (this.f5318O == 1) {
                        M0();
                    } else {
                        N0(this.x);
                    }
                } else if (this.f5329b) {
                    b.d("Last send reach the bottom");
                }
                u().l();
                return true;
        }
    }

    public boolean B0() {
        int iA;
        int iA2;
        switch (this.f35895p0) {
            case 1:
                boolean z10 = false;
                boolean z11 = true;
                while (!this.f5334h) {
                    try {
                        if (!q0()) {
                            return false;
                        }
                        this.f5327Y = true;
                        if (z11) {
                            R0();
                            z11 = false;
                        }
                        p0();
                        int iC0 = C0();
                        if (iC0 == 0) {
                            return false;
                        }
                        if (iC0 == 3) {
                            z10 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (z10) {
                            return z10;
                        }
                    } catch (DfuException e10) {
                        b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                        int errCode = e10.getErrCode();
                        if (errCode == 4128) {
                            F(errCode, true);
                        } else if (errCode == 4097) {
                            F(errCode, false);
                        } else {
                            o0();
                            E(errCode);
                        }
                    }
                }
                E(4128);
                return false;
            case 2:
                boolean z12 = false;
                boolean z13 = true;
                while (!this.f5334h) {
                    try {
                        if (!q0()) {
                            return false;
                        }
                        this.f5327Y = true;
                        if (z13) {
                            R0();
                            z13 = false;
                        }
                        p0();
                        int iT0 = t0();
                        if (iT0 == 2) {
                            iA = v0();
                            if (iA == 1) {
                                b.d("validate failed during copy, switch to push flow");
                                iA = A();
                            }
                        } else if (iT0 == 1) {
                            iA = F0((byte) 0);
                            if (iA == 1) {
                                b.d("validate failed during skip, switch to push flow");
                                iA = A();
                            }
                        } else if (iT0 == 3) {
                            iA = F0((byte) 0);
                            if (iA == 1) {
                                b.d("validate failed during skip, switch to copy flow");
                                iA = v0();
                                if (iA == 1) {
                                    b.d("validate failed during copy, switch to push flow");
                                    iA = A();
                                }
                            }
                        } else {
                            iA = A();
                        }
                        if (iA == 0) {
                            return false;
                        }
                        if (iA == 3) {
                            if (u0()) {
                                w0();
                            }
                            z12 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused2) {
                        }
                        if (z12) {
                            return z12;
                        }
                    } catch (DfuException e11) {
                        b.k(R5.a.N(this.f5346v) + ", " + e11.toString());
                        int errCode2 = e11.getErrCode();
                        if (errCode2 == 4128) {
                            F(errCode2, true);
                        } else if (errCode2 == 4097) {
                            F(errCode2, false);
                        } else {
                            o0();
                            E(errCode2);
                        }
                    }
                }
                E(4128);
                return false;
            default:
                boolean z14 = false;
                boolean z15 = true;
                while (!this.f5334h) {
                    try {
                        if (!q0()) {
                            return false;
                        }
                        this.f5327Y = true;
                        if (z15) {
                            R0();
                            z15 = false;
                        }
                        p0();
                        int iT1 = t0();
                        if (iT1 == 2) {
                            iA2 = v0();
                            if (iA2 == 1) {
                                b.d("validate failed during copy, switch to push flow");
                                iA2 = A();
                            }
                        } else if (iT1 == 1) {
                            iA2 = F0((byte) 2);
                            if (iA2 == 1) {
                                b.d("validate failed during skip, switch to push flow");
                                iA2 = A();
                            }
                        } else if (iT1 == 3) {
                            iA2 = F0((byte) 2);
                            if (iA2 == 1) {
                                b.d("validate failed during skip, switch to copy flow");
                                iA2 = v0();
                                if (iA2 == 1) {
                                    b.d("validate failed during copy, switch to push flow");
                                    iA2 = A();
                                }
                            }
                        } else {
                            iA2 = A();
                        }
                        if (iA2 == 0) {
                            return false;
                        }
                        if (iA2 == 3) {
                            if (u0()) {
                                w0();
                            }
                            z14 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused3) {
                        }
                        if (z14) {
                            return z14;
                        }
                    } catch (DfuException e12) {
                        b.f(R5.a.N(this.f5346v) + ", " + e12.toString());
                        int errCode3 = e12.getErrCode();
                        if (errCode3 == 4128) {
                            F(errCode3, true);
                        } else if (errCode3 == 4097) {
                            F(errCode3, false);
                        } else {
                            o0();
                            E(errCode3);
                        }
                    }
                }
                E(4128);
                return false;
        }
    }

    public int C0() throws OtaException {
        if (!A0()) {
            return 0;
        }
        B();
        if (!u().k()) {
            b.d("has pending image file to upload");
            H0(u().f6729i, (byte) 0);
            return 2;
        }
        b.d("no pending image file to upload.");
        if (v().f6777g >= 3) {
            H0(u().f6729i, (byte) 1);
        } else {
            H0(u().f6729i, (byte) 0);
        }
        u().f6730l = this.f5304A;
        return 3;
    }

    public boolean D0() {
        int iA;
        boolean z10 = false;
        boolean z11 = true;
        while (!this.f5334h) {
            try {
                if (q0()) {
                    this.f5327Y = true;
                    if (z11) {
                        R0();
                        z11 = false;
                    }
                    p0();
                    int iT0 = t0();
                    b.i("flowMode=" + iT0);
                    if (iT0 == 2) {
                        iA = v0();
                        if (iA == 1) {
                            b.d("validate failed during copy, switch to push flow");
                            iA = A();
                        }
                    } else if (iT0 == 1) {
                        iA = F0((byte) 0);
                        if (iA == 1) {
                            b.d("validate failed during skip, switch to push flow");
                            iA = A();
                        }
                    } else if (iT0 == 3) {
                        iA = F0((byte) 0);
                        if (iA == 1) {
                            b.d("validate failed during skip, switch to copy flow");
                            iA = v0();
                            if (iA == 1) {
                                b.d("validate failed during copy, switch to push flow");
                                iA = A();
                            }
                        }
                    } else {
                        iA = A();
                    }
                    if (iA != 0) {
                        if (iA == 3) {
                            if (u0()) {
                                w0();
                            }
                            z10 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (z10) {
                            return z10;
                        }
                    }
                }
                return false;
            } catch (DfuException e10) {
                b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                a0(e10);
                return z10;
            }
        }
        E(4128);
        return false;
    }

    public void E0() throws OtaException {
        x0();
        boolean zL0 = false;
        for (int i3 = 0; i3 < 3; i3++) {
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException unused) {
            }
            if (W(this.f5309F, 1) == 0) {
                y0();
                if (v().w != 2) {
                    throw new OtaException("role swap failed, rws not engaged", DfuException.ERROR_DFU_B2B_DISCONNECTED);
                }
                zL0 = L0(true);
                if (zL0) {
                    b.j("role swap success", false);
                    break;
                }
                b.j("role swap failed, times=" + i3, false);
            } else {
                b.j("role swap with connection failed, times=" + i3, false);
            }
        }
        if (!zL0) {
            throw new OtaException("role swap failed", DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
        }
    }

    public final int F0(byte b10) throws OtaException {
        if (this.f5334h) {
            E(4128);
            return 0;
        }
        I(521);
        b.d(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)));
        b.i(u().toString());
        u().o();
        Q0(u().f6729i);
        if (!t().j) {
            this.f5319P = 0;
        }
        b.j(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)), this.f5328a);
        if (this.f5319P == 0) {
            I0(b10);
        }
        if (this.f5319P >= u().f6722a) {
            b.j("Last send reach the bottom", this.f5329b);
        } else {
            j0(u().f6729i);
        }
        u().l();
        G();
        B();
        if (u().k()) {
            b.d("no pendding image file to upload,");
            try {
                H0(u().f6729i, (byte) 1);
                u().f6730l = this.f5304A;
                return 3;
            } catch (DfuException unused) {
                u().f6727g = u().f6726f;
                return 1;
            }
        }
        b.d("has pending image file to upload");
        if (v().f6755N == 1) {
            try {
                H0(u().f6729i, (byte) 1);
                this.f5309F = this.f5310G;
                this.j = true;
                m();
                b0(true);
                u().getClass();
                b(30000L);
                return 2;
            } catch (DfuException unused2) {
                u().f6727g = u().f6726f;
                return 1;
            }
        }
        if (v().f6755N != 3) {
            try {
                H0(u().f6729i, (byte) 0);
                return 2;
            } catch (DfuException unused3) {
                u().f6727g = u().f6726f;
                return 1;
            }
        }
        a aVar = this.f5347y;
        if (aVar == null) {
            try {
                H0(u().f6729i, (byte) 1);
                return 2;
            } catch (DfuException unused4) {
                u().f6727g = u().f6726f;
                return 1;
            }
        }
        if (!c0(aVar, this.f5304A, v().f6745D * 4096)) {
            try {
                H0(u().f6729i, (byte) 0);
                return 2;
            } catch (DfuException unused5) {
                u().f6727g = u().f6726f;
                return 1;
            }
        }
        try {
            H0(u().f6729i, (byte) 1);
            b.d("make device to enter the ota advertiser mode, and let the app continue update image");
            this.j = true;
            m();
            G0((byte) 1);
            u().getClass();
            b(30000L);
            return 2;
        } catch (DfuException unused6) {
            u().f6727g = u().f6726f;
            return 1;
        }
    }

    public final void G0(byte b10) {
        if (K0(new byte[]{1})) {
            if (p()) {
                N();
            } else {
                b.e("device already disconnected", this.f5328a);
            }
            n(this.x);
        }
    }

    public final void H0(int i3, byte b10) throws OtaException {
        byte[] bArr = {(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), b10};
        b.j(String.format("<< CMD_OTA_VALID (0x%04X)", 1540), this.f5329b);
        if (!g0(1540, bArr)) {
            throw new OtaException("Validate FW failed", 512);
        }
        byte b11 = h0(p000a.b.l(u().f6722a))[0];
        if (b11 == 1) {
            b.j("validate success", this.f5329b);
        } else {
            b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b11)));
            throw new OtaException("Validate FW failed", b11 | 512);
        }
    }

    public final void I0(byte b10) throws OtaException {
        int i3 = this.x.r() + 1 > 16 ? 32 : 16;
        byte[] bArr = new byte[i3];
        a aVar = this.x;
        System.arraycopy(aVar.f4098t, 0, bArr, 0, aVar.r());
        bArr[this.x.r()] = b10;
        if (v().f6780l) {
            d(bArr, i3);
        }
        g0(1538, bArr);
        b.j("... Reading CMD_OTA_START notification", this.f5329b);
        byte b11 = n0()[0];
        if (b11 == 1) {
            return;
        }
        b.k(String.format("start dfu failed (0x%02X)", Byte.valueOf(b11)));
        throw new OtaException("start dfu failed", b11 | 512);
    }

    public final boolean J0(a aVar) {
        byte b10 = aVar.j;
        if ((b10 == 11 || b10 == 17 || b10 == 19) && aVar.f4093o == 520) {
            return true;
        }
        a aVar2 = this.x;
        return aVar2.x == 0 || aVar2.f4101y == 0;
    }

    public final boolean K0(byte[] bArr) throws OtaException {
        int errCode;
        boolean zG0;
        I(524);
        boolean z10 = false;
        try {
            b.e(String.format("<< CMD_OTA_ACTIVE_RESET(0x%04X)", 1542), this.f5328a);
            zG0 = g0(1542, bArr);
            errCode = 0;
        } catch (DfuException e10) {
            errCode = 4128;
            if (e10.getErrCode() != 4128) {
                if (v().f6777g >= 4) {
                    b.d(String.format("activeImageAndReset failed, errcode= 0x%04X", Integer.valueOf(e10.getErrCode())));
                    errCode = e10.getErrCode();
                } else if (t().k) {
                    b.k("active cmd has no response, notify error");
                    errCode = e10.getErrCode();
                } else {
                    b.e("active cmd has no response, ignore", this.f5328a);
                    errCode = 0;
                    zG0 = true;
                }
                zG0 = false;
            } else {
                zG0 = false;
            }
        }
        if (zG0) {
            if (v().f6777g >= 4) {
                try {
                    b.j("... Reading CMD_OTA_ACTIVE_RESET notification", this.f5328a);
                    h0(1600L);
                } catch (DfuException e11) {
                    b.k("Read CMD_OTA_ACTIVE_RESET notification failed");
                    errCode = e11.getErrCode();
                }
            }
            z10 = zG0;
        } else {
            BluetoothSppPeripheral bluetoothSppPeripheral = this.f31124l0;
            if (bluetoothSppPeripheral == null ? true : bluetoothSppPeripheral.isDisConnected()) {
                b.i("connection maybe lost");
                z10 = true;
            } else {
                z10 = zG0;
            }
        }
        if (!z10) {
            throw new OtaException(errCode);
        }
        b.d("image active success");
        return z10;
    }

    public final boolean L0(boolean z10) throws OtaException {
        boolean z11 = false;
        if (v().f6777g < 6) {
            b.e(String.format("<< CMD_OTA_GET_OTHER_INFO (0x%04X)", 1547), this.f5329b);
            byte[] bArrE0 = e0(1547, 1545, null);
            if (bArrE0 == null || bArrE0.length <= 0) {
                v().f6790v = 0;
            } else {
                v().f6790v = bArrE0[0] & 1;
            }
            z11 = v().f6790v == 0;
            if (z11 || z10 || z10) {
                return z11;
            }
            throw new OtaException("rws state not ready", 282);
        }
        if (!this.f35894o0) {
            return true;
        }
        if (v().f6789u == this.f35893n0) {
            k kVarV = v();
            if (!kVarV.x ? true : !kVarV.f6791y) {
                z11 = true;
            }
        }
        if (z11) {
            return z11;
        }
        b.j(String.format("hfpState = 0x%02X", Integer.valueOf(t6.b.k.c(1, P(this.f5310G)))), this.f5329b);
        if (!z10) {
            throw new OtaException(String.format("role swap failed, bud role(%d) didn't change, target is %d", Integer.valueOf(v().f6789u), Integer.valueOf(this.f35893n0)), DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
        }
        b.j(String.format("role swap failed, bud role(%d) didn't change, target is %d, just ignore", Integer.valueOf(v().f6789u), Integer.valueOf(this.f35893n0)), this.f5329b);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[Catch: IOException -> 0x01c1, TryCatch #0 {IOException -> 0x01c1, blocks: (B:10:0x0023, B:13:0x002c, B:15:0x0032, B:17:0x004c, B:18:0x0051, B:23:0x0079, B:25:0x0084, B:20:0x005c, B:22:0x0066, B:12:0x0029), top: B:66:0x0023 }] */
    public final void M0() throws OtaException, LoadFileException {
        int iC;
        boolean z10;
        b.j("updateImageWithBufferCheck", this.f5328a);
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
                    b.e("Reach the bottom of the image: " + iB, this.f5329b);
                }
                b.i(u().toString());
                if (iB <= 0) {
                    if (u().j()) {
                        b.a(3, b.f1716a, "image file has already been send over", this.f5328a);
                        break;
                    } else {
                        b.k("Error while reading file with size: " + iB);
                        throw new OtaException("Error while reading file", 257);
                    }
                }
                if (v().f6780l) {
                    d(bArr, iB);
                }
                int i15 = 0;
                while (i15 < iB) {
                    int iMin = Math.min(i10, iB - i15);
                    System.arraycopy(bArr, i15, bArr2, 0, iMin);
                    i15 += iMin;
                    if (d0(d.b(iMin, bArr2), false)) {
                        u().a(iMin);
                        G();
                    }
                    h();
                }
                short sE = p000a.b.e(bArr, iB);
                b bVar = new b(8);
                bVar.f35887d = iB;
                bVar.f35888e = sE;
                X(bVar);
                b.j(String.format("... waiting EVENT_OTA_BUFFER_CHECK(0x%04X)response", 1542), this.f5328a);
                a aVarA = a.a(n0());
                byte b10 = aVarA.f35885a;
                z10 = true;
                if (b10 == 1) {
                    int i16 = aVarA.f35886b;
                    this.f5319P = i16;
                    b.j(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(i16), Integer.valueOf(this.f5319P)), this.f5329b);
                } else {
                    if (b10 != 5 && b10 != 6) {
                        b.k(String.format("buffer check failed, status=0x%02X ", Byte.valueOf(b10)));
                        throw new OtaException("buffer check failed", aVarA.f35885a | 512);
                    }
                    b.k(String.format("buffer check failed, status=0x%02X ", Byte.valueOf(b10)));
                    z10 = false;
                }
                if (z10) {
                    i3 = 0;
                } else {
                    u().a(0 - iB);
                    i3++;
                }
                if (i3 >= 3) {
                    b.k("Error while buffer check, reach max try times: " + i3 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                    throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                }
            } while (!z10);
        }
    }

    public final void N0(a aVar) throws OtaException {
        int iC;
        b.e("uploadFirmwareImage", this.f5328a);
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
            b.i(u().toString());
            try {
                if (u().f6723b == 0) {
                    int i10 = this.f5314K;
                    byte[] bArr2 = new byte[i10];
                    aVar.C(bArr2, i10 - 12);
                    System.arraycopy(aVar.f4088h, 0, bArr, 0, 12);
                    System.arraycopy(bArr2, 0, bArr, 12, this.f5314K - 12);
                    iC = this.f5314K;
                    u().m(0);
                } else {
                    iC = aVar.C(bArr, i3);
                }
                if (u().f() < this.f5314K) {
                    b.j("reach the end of the file, only read some", this.f5328a);
                    iC = u().f();
                }
                if (iC <= 0) {
                    if (u().j()) {
                        b.h("image file has already been send over");
                        return;
                    }
                    b.k("Error while reading file with size: " + iC);
                    throw new OtaException("Error while reading file", 257);
                }
                if (v().f6780l) {
                    for (int i11 = iC; i11 > 0; i11 -= 16) {
                        if (i11 >= 16) {
                            int i12 = iC - i11;
                            System.arraycopy(f(bArr, i12, 16), 0, bArr, i12, 16);
                            if (v().f6781m == 0) {
                                break;
                            }
                        }
                    }
                }
                if (d0(d.b(iC, bArr), false)) {
                    u().a(iC);
                    G();
                }
                h();
                l();
            } catch (IOException unused) {
                throw new OtaException("Error while reading file", 257);
            }
        }
    }

    public final void O0(int i3) throws OtaException {
        byte[] bArr = {(byte) (i3 & 255), (byte) ((i3 >> 8) & 255)};
        b.j(String.format("<< CMD_COPY_IMAGE (0x%04X)", 1551), this.f5328a);
        if (!g0(1551, bArr)) {
            throw new OtaException("copyImage failed", 512);
        }
        b.j("... waiting CMD_COPY_IMAGE response", this.f5329b);
        byte b10 = h0(30000L)[0];
        if (b10 == 1) {
            return;
        }
        b.k(String.format("copyImage failed, status=0x%02X", Byte.valueOf(b10)));
        throw new OtaException("copyImage failed", DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
    }

    public final void P0(int i3) throws OtaException {
        I(521);
        u().o();
        if (this.f5329b) {
            b.i(String.format("forceCopyProcedure, imageId=0x%04X", Integer.valueOf(i3)));
            b.i(u().toString());
        }
        O0(i3);
        u().l();
        G();
    }

    public final void Q0(int i3) throws OtaException {
        p148l7.a aVar = new p148l7.a(1);
        aVar.f35643e = i3;
        X(aVar);
        b.j("... Reading CMD_OTA_IMAGE_INFO notification", false);
        n nVarA = n.a(n0());
        if (nVarA == null || nVarA.f6360b != 1) {
            b.k(String.format("0x%02X, Get target image info failed", Integer.valueOf(DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED)));
            throw new OtaException("Get target image info failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
        }
        if (this.f5329b) {
            b.i(nVarA.toString());
        }
        this.f5319P = nVarA.f6361d;
        this.f5320Q = nVarA.f6362e;
    }

    public final void R0() throws OtaException {
        int size;
        if (!v().f6756O || v().f6777g < 5) {
            return;
        }
        ArrayList<p099h7.b> arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            size = 0;
        } else {
            size = this.w.size();
            for (a aVar : this.w) {
                if (J0(aVar)) {
                    b.j(aVar.toString(), this.f5329b);
                    arrayList.add(new p099h7.b(aVar.k, aVar.f4099u));
                }
            }
        }
        if (arrayList.size() <= 0) {
            b.j("no item need to check", this.f5329b);
            return;
        }
        new ArrayList();
        int size2 = arrayList.size();
        byte[] bArr = new byte[size2 * 34];
        int i3 = 0;
        for (p099h7.b bVar : arrayList) {
            b.i(bVar.toString());
            byte[] bArr2 = bVar.c;
            if (bArr2.length >= 34) {
                System.arraycopy(bArr2, 0, bArr, i3, 34);
            }
            i3 += 34;
        }
        com.google.zxing.datamatrix.decoder.a aVar2 = new com.google.zxing.datamatrix.decoder.a();
        aVar2.f22138b = size2;
        aVar2.c = bArr;
        if (this.f5328a) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(String.format("CheckSha256Req(0x%04X) {", 1552));
            Locale locale = Locale.US;
            sb2.append("\n\t" + aVar2.toString());
            sb2.append("\n}");
            b.i(sb2.toString());
        }
        if (!g0(1552, aVar2.a())) {
            throw new OtaException("checkImage failed", 512);
        }
        b.j("... waiting CMD_CHECK_IMAGE response", this.f5329b);
        A.n nVarP = A.n.p(h0(30000L));
        if (this.f5329b) {
            b.i(nVarP.toString());
        }
        if (arrayList.size() == size) {
            ArrayList arrayList3 = (ArrayList) nVarP.c;
            if (arrayList3.size() <= 0) {
                return;
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                byte b10 = ((p099h7.a) it.next()).f30812b;
                if (b10 != 1 && b10 != 3) {
                    return;
                }
            }
            throw new OtaException("already be latest version", DfuException.ERROR_DFU_ALREADY_BE_LATEST_VERSION);
        }
    }

    @Override // p114i7.c, X6.b
    public final void T() {
        int i3 = u().f6724d;
        int iC = u().c();
        a aVar = (a) this.w.get(iC);
        this.x = aVar;
        if (aVar != null) {
            u().i(this.x, t().f6708i);
        }
        int i10 = iC + 1;
        if (i10 < i3) {
            this.f5347y = (a) this.w.get(i10);
            this.f5348z = i10;
        } else {
            this.f5347y = null;
            this.f5348z = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: p160m7.e.Y(com.realsil.sdk.bbpro.core.transportlayer.AckPacket):void");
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
                    b.e(String.format("not expect event: 0x%04X", Integer.valueOf(opcode)), this.f5328a);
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
    public final void b0(boolean z10) {
        if (K0(null)) {
            if (z10) {
                if (p()) {
                    N();
                } else {
                    b.j("device already disconnected", this.f5329b);
                }
            }
            n(this.x);
        }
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
                b.k(e10.toString());
                return;
            }
        }
        u().m(i3);
    }

    @Override // p114i7.c
    public final boolean o0() {
        try {
            if (this.f5328a) {
                b.i(String.format("<< CMD_OTA_RESET (0x%04X)", 1541));
            }
            return d0(new Command.Builder().writeType(2).packet(1541, null).build(), true);
        } catch (DfuException e10) {
            b.k(String.format("Send CMD_OTA_RESET failed, ignore it, error code= 0x%04X", Integer.valueOf(e10.getErrCode())));
            this.f5307D = 0;
            return false;
        }
    }

    public final void p0() throws OtaException {
        byte[] bArr;
        int i3;
        if (v().f6777g < 8) {
            return;
        }
        ArrayList arrayList = this.w;
        if (arrayList == null || arrayList.isEmpty()) {
            bArr = null;
            i3 = 0;
        } else {
            bArr = new byte[this.w.size() * 6];
            i3 = 0;
            for (a aVar : this.w) {
                byte[] bArr2 = aVar.f4075E;
                if (bArr2 != null && bArr2.length == 4) {
                    int i10 = i3 * 6;
                    int i11 = aVar.k;
                    bArr[i10] = (byte) (i11 & 255);
                    bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
                    System.arraycopy(bArr2, 0, bArr, i10 + 2, 4);
                    i3++;
                }
            }
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        c cVar = new c(8);
        cVar.f35889d = i3;
        cVar.f35890e = bArr;
        X(cVar);
        b.j(String.format("... waiting EVENT_CHECK_PUBLIC_KEY_HASH(0x%04X) response", 1553), this.f5328a);
        byte[] bArrN0 = n0();
        if (bArrN0 == null || bArrN0.length <= 0 || bArrN0[0] != 1) {
            b.k("check pub key failed");
            throw new OtaException("ERROR_DFU_PUB_KEYS_CONFLICT", DfuException.ERROR_DFU_PUB_KEYS_CONFLICT);
        }
    }

    @Override // V6.a
    public final void q() {
        switch (this.f35895p0) {
            case 0:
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
                    this.f35894o0 = false;
                    this.f5327Y = false;
                    if (D0()) {
                        if (v().f6785q) {
                            x0();
                            b.e("start to upload secondary bud ...", this.f5328a);
                            this.j = true;
                            this.f5335i = false;
                            m();
                            if (D0()) {
                                l0();
                            }
                        } else {
                            l0();
                        }
                    }
                    n(this.x);
                    b.j("DfuThread stopped", false);
                    if (this.f5346v == 525) {
                        I(259);
                        return;
                    }
                    return;
                } catch (DfuException e10) {
                    b.k(e10.toString());
                    E(e10.getErrCode());
                } catch (Exception e11) {
                    b.k(e11.toString());
                    E(0);
                }
                break;
            case 1:
                try {
                    int iZ2 = z();
                    if (iZ2 != 0) {
                        E(iZ2);
                        return;
                    }
                    I(514);
                    this.f5309F = this.f5310G;
                    this.j = true;
                    m();
                    this.f35894o0 = false;
                    if (B0()) {
                        if (v().f6785q) {
                            x0();
                            b.e("start to upload secondary bud ...", this.f5328a);
                            this.j = true;
                            this.f5335i = false;
                            m();
                            if (B0()) {
                                l0();
                            }
                        } else {
                            l0();
                        }
                    }
                    n(this.x);
                    if (this.f5346v == 525) {
                        I(259);
                    }
                    b.d("ProcessorXS0011ForceTemp stopped.");
                    return;
                } catch (Exception e12) {
                    b.k(e12.toString());
                    E(0);
                }
                break;
            case 2:
                try {
                    int iZ3 = z();
                    if (iZ3 != 0) {
                        E(iZ3);
                        return;
                    }
                    I(514);
                    this.f5309F = this.f5310G;
                    this.j = true;
                    m();
                    this.f35894o0 = false;
                    if (B0()) {
                        E0();
                        b.e("start to upload secondary bud ...", this.f5328a);
                        this.j = true;
                        this.f5335i = false;
                        m();
                        if (B0()) {
                            l0();
                        }
                    }
                    n(this.x);
                    b.e("DfuThread stopped", this.f5328a);
                    if (this.f5346v == 525) {
                        I(259);
                        return;
                    }
                    return;
                } catch (DfuException e13) {
                    b.k(e13.toString());
                    E(e13.getErrCode());
                } catch (Exception e14) {
                    b.k(e14.toString());
                    E(0);
                }
                break;
            default:
                try {
                    try {
                        try {
                            int iZ4 = z();
                            if (iZ4 != 0) {
                                E(iZ4);
                                n(this.x);
                                return;
                            }
                            I(514);
                            this.f5309F = this.f5310G;
                            this.j = true;
                            m();
                            this.f35894o0 = false;
                            if (B0()) {
                                if (v().f6785q) {
                                    x0();
                                    b.e("start to upload secondary bud ...", this.f5328a);
                                    this.j = true;
                                    this.f5335i = false;
                                    m();
                                    if (B0()) {
                                        l0();
                                    }
                                } else {
                                    l0();
                                }
                            }
                            n(this.x);
                            b.e("DfuThread stopped", this.f5328a);
                            if (this.f5346v == 525) {
                                I(259);
                                return;
                            }
                            return;
                        } catch (Exception e15) {
                            b.f(e15.toString());
                            E(0);
                        }
                    } catch (DfuException e16) {
                        b.k(e16.toString());
                        E(e16.getErrCode());
                    }
                } catch (Throwable th) {
                    n(this.x);
                    throw th;
                }
                break;
        }
    }

    public final boolean q0() throws OtaException {
        byte[] bArrE0;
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
            b.d(String.format("connect failed:0x%04X", Integer.valueOf(iW)));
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
                        b.j("CMD_OTA_TEST error, ignore", this.f5328a);
                    }
                }
                y0();
                if (v().f6785q) {
                    L0(false);
                }
                if (v().f6777g <= 5) {
                    b.j(String.format("<< CMD_OTA_GET_IMAGE_INFO (0x%04X)", 1537), this.f5328a);
                    bArrE0 = e0(1537, 1537, null);
                } else {
                    b.j(String.format("<< CMD_OTA_GET_IMAGE_INFO (0x%04X), bank=0x00", 1537), this.f5328a);
                    bArrE0 = e0(1537, 1537, new byte[]{0});
                }
                v().x(bArrE0);
                if (v().f6756O && v().f6777g >= 5) {
                    if (v().f6777g <= 5) {
                        b.j(String.format("<< CMD_GET_INACTIVE_BANK_IMAGE_INFO (0x%04X)", 1550), this.f5328a);
                        v().y(e0(1550, 1549, null));
                    } else {
                        b.j(String.format("<< CMD_OTA_GET_IMAGE_INFO (0x%04X), bank=0x01", 1537), this.f5328a);
                        v().x(e0(1537, 1537, new byte[]{1}));
                    }
                }
                if (v().f6755N == 3) {
                    b.j(String.format("<< CMD_OTA_IMAGE_SECTION_SIZE_INFO (0x%04X)", 1546), this.f5329b);
                    v().w(e0(1546, 1544, null));
                }
                if (this.f5328a) {
                    b.d(v().toString());
                }
                U();
                this.f5335i = true;
                b.e("Ota Environment prepared.", this.f5328a);
            }
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    @Override // p114i7.c, V6.a
    public final boolean r() {
        return v().f6777g < 3;
    }

    public final void r0() {
        if (this.f5319P != 0) {
            if ((v().f6776f == 4 || v().f6776f == 6 || v().f6776f == 8 || v().f6776f == 13) && v().f6777g <= 4) {
                b.e("clear soc data", this.f5328a);
                o0();
            }
            this.f5319P = 0;
        }
    }

    public final boolean s0() throws OtaException {
        b.j(String.format("<< CMD_OTA_BUFFER_CHECK_ENABLE (0x%04X)", 1543), this.f5328a);
        if (!g0(1543, null)) {
            b.d("enableBufferCheck failed");
            return false;
        }
        try {
            b.j("... Reading OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE response", this.f5329b);
            d dVarA = d.a(n0());
            b.j(dVarA.toString(), this.f5329b);
            if (dVarA.f35891a != 1) {
                b.e("enableBufferCheck failed", this.f5328a);
                return false;
            }
            int i3 = (this.f5330d != 22 && v().f6777g < 6) ? dVarA.c : v().f6765Y;
            a(dVarA.f35892b);
            this.f5322S = p000a.b.d(2, i3, 256);
            return true;
        } catch (DfuException unused) {
            b.k("wait EnableBufferCheckRsp timeout");
            this.f5307D = DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE;
            throw new OtaException("enableBufferCheck timeout", DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
        }
    }

    public final int t0() throws OtaException {
        byte b10;
        p099h7.a aVar;
        int i3 = 0;
        if (v().f6756O && v().f6777g >= 5) {
            b.e(String.format(Locale.US, "binId=0x%04X, activeCompareVersionFlag=%d, inactiveCompareVersionFlag=%d", Integer.valueOf(this.x.f4093o), Integer.valueOf(this.x.x), Integer.valueOf(this.x.f4101y)), this.f5328a);
            if (J0(this.x)) {
                int i10 = u().f6729i;
                byte[] bArr = this.x.f4099u;
                if (bArr == null || bArr.length != 32) {
                    b.i("invalid sha256:" + com.th3rdwave.safeareacontext.g.d(bArr));
                    b10 = (byte) 0;
                } else {
                    ArrayList<p099h7.b> arrayList = new ArrayList();
                    arrayList.add(new p099h7.b(i10, bArr));
                    new ArrayList();
                    int size = arrayList.size();
                    byte[] bArr2 = new byte[size * 34];
                    int i11 = 0;
                    for (p099h7.b bVar : arrayList) {
                        b.i(bVar.toString());
                        byte[] bArr3 = bVar.c;
                        if (bArr3.length >= 34) {
                            System.arraycopy(bArr3, 0, bArr2, i11, 34);
                        }
                        i11 += 34;
                    }
                    com.google.zxing.datamatrix.decoder.a aVar2 = new com.google.zxing.datamatrix.decoder.a();
                    aVar2.f22138b = size;
                    aVar2.c = bArr2;
                    if (this.f5328a) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(String.format("CheckSha256Req(0x%04X) {", 1552));
                        Locale locale = Locale.US;
                        sb2.append("\n\t" + aVar2.toString());
                        sb2.append("\n}");
                        b.i(sb2.toString());
                    }
                    if (!g0(1552, aVar2.a())) {
                        throw new OtaException("checkImage failed", 512);
                    }
                    b.j("... waiting CMD_CHECK_IMAGE response", this.f5329b);
                    A.n nVarP = A.n.p(h0(30000L));
                    if (this.f5329b) {
                        b.i(nVarP.toString());
                    }
                    ArrayList arrayList2 = (ArrayList) nVarP.c;
                    if (arrayList2.size() > 0) {
                        Iterator it = arrayList2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                aVar = new p099h7.a(i10, (byte) 0);
                                break;
                            }
                            p099h7.a aVar3 = (p099h7.a) it.next();
                            if (aVar3.f30811a == i10) {
                                aVar = aVar3;
                                break;
                            }
                        }
                    } else {
                        aVar = new p099h7.a(i10, (byte) 0);
                    }
                    b10 = aVar.f30812b;
                }
                if ((b10 & 1) == 1) {
                    b.e(String.format("image(0x%04X)'s sha256 is same as the inactive bank image, need to skip", Integer.valueOf(u().f6729i)), this.f5328a);
                    i3 = 1;
                }
                if ((b10 & 2) == 2) {
                    int i12 = u().f6728h;
                    if (i12 == 1024 || i12 == 1040 || i12 == 1280 || i12 == 1538 || i12 == 2304) {
                        b.e(String.format("image(0x%04X)'s sha256 is same as the active bank image, need to copy", Integer.valueOf(u().f6729i)), this.f5328a);
                        return i3 | 2;
                    }
                    b.j(String.format("0x%04X not support copy image", Integer.valueOf(u().f6728h)), this.f5328a);
                    return i3;
                }
            }
        }
        return i3;
    }

    public final boolean u0() {
        return v().f6756O && v().f6777g >= 5 && R();
    }

    public final int v0() {
        a aVar;
        I(521);
        u().o();
        if (this.f5328a) {
            b.i("processCopyProcedure ...");
            b.i(u().toString());
        }
        try {
            O0(u().f6729i);
            u().l();
            G();
            B();
            if (u().k()) {
                b.j("no pendding image file to upload", this.f5329b);
                u().f6730l = this.f5304A;
                return 3;
            }
            b.d("has pending image file to upload");
            if (v().f6755N == 1) {
                this.f5309F = this.f5310G;
                this.j = true;
                m();
                b0(true);
                u().getClass();
                b(30000L);
            } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && c0(aVar, this.f5304A, v().f6745D * 4096)) {
                b.d("make device to enter the ota advertiser mode, and let the app continue update image");
                this.j = true;
                m();
                G0((byte) 1);
                u().getClass();
                b(30000L);
            }
            return 2;
        } catch (DfuException unused) {
            return 1;
        }
    }

    public final void w0() throws OtaException {
        if (S(ErrorCode.MSP_ERROR_INVALID_OPERATION)) {
            P0(ErrorCode.MSP_ERROR_INVALID_OPERATION);
        }
        if (S(ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE)) {
            P0(ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE);
        }
        if (S(10134)) {
            P0(10134);
        }
        if (S(10135)) {
            P0(10135);
        }
        if (S(ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT)) {
            P0(ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT);
        }
        if (S(ErrorCode.MSP_ERROR_BUSY_GRMBUILDING)) {
            P0(ErrorCode.MSP_ERROR_BUSY_GRMBUILDING);
        }
        if (S(ErrorCode.MSP_ERROR_BUSY_LEXUPDATING)) {
            P0(ErrorCode.MSP_ERROR_BUSY_LEXUPDATING);
        }
        if (S(10139)) {
            P0(10139);
        }
    }

    public final void x0() throws OtaException {
        b.j(String.format("processRoleSwapProcedure,bud=%d ...", Integer.valueOf(v().f6789u)), this.f5329b);
        if (v().f6777g <= 5) {
            b0(false);
        } else {
            this.f35894o0 = true;
            if (v().f6789u == 1) {
                this.f35893n0 = 2;
            } else if (v().f6789u == 2) {
                this.f35893n0 = 1;
            } else {
                this.f35893n0 = 1;
            }
            byte[] bArr = {(byte) 0};
            b.j(String.format("<< CMD_OTA_ROLE_SWAP (0x%04X)", 1553), this.f5328a);
            if (!g0(1553, bArr)) {
                throw new OtaException("roleSwap failed", 512);
            }
            b.j("... waiting CMD_OTA_ROLE_SWAP response", this.f5329b);
            byte b10 = h0(30000L)[0];
            if (b10 != 1) {
                b.k(String.format("role swap failed, maybe b2b disconnect, status=0x%02X", Byte.valueOf(b10)));
                throw new OtaException(String.format("roleSwap failed, status=0x%02X", Byte.valueOf(b10)), DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
            }
            b.e("role swap operation done", this.f5328a);
        }
        I(522);
        b.e("wait master to handover ...", this.f5328a);
        try {
            Thread.sleep(((long) t().f6692L) * 1000);
        } catch (InterruptedException unused) {
        }
    }

    public final void y0() throws OtaException {
        this.f5316M = new k(this.f5330d);
        b.j(String.format("<< CMD_GET_TARGET_INFO (0x%04X)", 1536), this.f5329b);
        byte[] bArrE0 = e0(1536, 1536, null);
        if (bArrE0 == null) {
            b.l("Get dev info failed", this.f5328a);
            throw new OtaException("get remote dev info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
        }
        if (this.f5330d == 22) {
            v().u(bArrE0);
        } else {
            v().q(bArrE0);
        }
    }

    public final void z0() {
        if (v().f6777g < 10) {
            return;
        }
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
}
