package p046d7;

import F6.b;
import Z6.g;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.jieli.jl_rcsp.BuildConfig;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import java.util.ArrayList;
import java.util.Arrays;
import p270w6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p033c7.a {

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public final /* synthetic */ int f30103J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, g gVar, Y y6, int i3) {
        super(context, gVar, y6, 2);
        this.f30103J1 = i3;
    }

    @Override // Y6.f
    public void Y(d dVar) {
        switch (this.f30103J1) {
            case 1:
                BluetoothDevice bluetoothDevice = dVar.f38170a;
                f fVarH = f.h(dVar.c);
                boolean zContains = false;
                if (this.f5346v == 515) {
                    String str = this.f5310G;
                    if (str != null && str.equals(bluetoothDevice.getAddress())) {
                        zContains = true;
                    }
                } else {
                    if (this.f5346v != 527) {
                        b.d("ignore process state: " + this.f5346v);
                        return;
                    }
                    if (fVarH == null) {
                        b.e("ignore , specScanRecord is null", this.f5328a);
                    } else {
                        b.i(fVarH.toString());
                        byte[] bArrF = fVarH.f(t().f6683C);
                        if (bArrF != null) {
                            b.j("manufacturerSpecificData=" + com.th3rdwave.safeareacontext.g.d(bArrF), this.f5329b);
                            b.j("rwsBdAddr= " + com.th3rdwave.safeareacontext.g.d(v().f6743B), this.f5329b);
                            boolean zEquals = Arrays.equals(bArrF, v().f6743B);
                            if (zEquals) {
                                ArrayList arrayList = (ArrayList) fVarH.f19368d;
                                zContains = arrayList != null ? arrayList.contains(ParcelUuid.fromString("020002fd-3c17-d293-8e48-14fe2e4da212")) : zEquals;
                            } else {
                                b.j("not the same device", this.f5329b);
                            }
                        }
                    }
                }
                if (zContains) {
                    this.f5308E = dVar.f38171b;
                    this.f5309F = bluetoothDevice.getAddress();
                    b.e("find target device: name=" + this.f5308E + " address=" + this.f5309F, this.f5328a);
                    k0();
                    synchronized (this.f5747b0) {
                        this.f5748c0 = true;
                        this.f5747b0.notifyAll();
                        break;
                    }
                    return;
                }
                return;
            default:
                super.Y(dVar);
                return;
        }
    }

    public boolean n1() throws OtaException, LoadFileException {
        if (this.j) {
            if (TextUtils.isEmpty(this.f5309F)) {
                h0();
            }
            D0(this.f5309F);
            if (this.f5335i) {
                T();
            } else {
                r1();
            }
            if (this.x == null) {
                E(4097);
                return false;
            }
        } else {
            E0(this.f5309F);
            int iL0 = l0();
            if (iL0 != 0) {
                throw new OtaException("load ota service failed", iL0);
            }
            if (this.f5335i) {
                T();
            } else {
                r1();
            }
            if (this.x == null) {
                E(4097);
                return false;
            }
            if (!q0()) {
                E(DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                return false;
            }
            h0();
            D0(this.f5309F);
        }
        K0();
        this.j = true;
        return true;
    }

    public boolean o1() throws OtaException, LoadFileException {
        E0(this.f5309F);
        K0();
        if (this.f5335i) {
            T();
        } else {
            this.f5335i = false;
            I(517);
            try {
                Thread.sleep(1500L);
            } catch (InterruptedException unused) {
            }
            P0();
            if (v().f6785q && v().f6790v != 0) {
                throw new OtaException("rws state not ready", 282);
            }
            if (this.f6339u0 != null) {
                if (this.f5329b) {
                    b.i("start to read remote dev Mac Addr info");
                }
                v().n(a0(this.f6339u0));
            }
            N0();
            R0();
            if (this.f5328a) {
                b.d(v().toString());
            }
            U();
            this.f5335i = true;
            b.e("Ota Environment prepared.", this.f5328a);
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    public void p1() {
        P6.a aVar;
        boolean z10 = false;
        while (!this.f5334h) {
            try {
                if (n1() && s1()) {
                    B();
                    if (u().k()) {
                        b.d("no pending image file to upload.");
                        e1(u().f6729i, (byte) 1);
                        u().f6730l = this.f5304A;
                        if (this.f5313J) {
                            J0();
                            I(258);
                        } else {
                            I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                        }
                        z10 = true;
                    } else {
                        b.d("has pending image file to upload");
                        if (v().f6755N == 1) {
                            e1(u().f6729i, (byte) 1);
                            this.f5309F = this.f5310G;
                            this.j = false;
                            m();
                            J0();
                            C();
                        } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && z0(aVar, this.f5305B, v().f6745D * 4096)) {
                            b.d("make device to enter the ota advertiser mode, and let the app continue update image");
                            e1(u().f6729i, (byte) 1);
                            this.f5309F = null;
                            this.j = true;
                            m();
                            A0();
                            C();
                        } else {
                            e1(u().f6729i, (byte) 0);
                        }
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                    if (z10) {
                        return;
                    }
                }
                return;
            } catch (DfuException e10) {
                b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                int errCode = e10.getErrCode();
                if (errCode == 4128) {
                    F(errCode, true);
                    return;
                }
                if (errCode == 4097 || errCode == 265) {
                    F(errCode, false);
                    return;
                }
                if (t0() && this.f5312I == 0) {
                    N();
                }
                F(errCode, false);
                return;
            }
        }
        F(4128, true);
    }

    @Override // Y6.f, V6.a
    public final void q() {
        switch (this.f30103J1) {
            case 0:
                super.q();
                try {
                    int iZ = z();
                    if (iZ != 0) {
                        E(iZ);
                        return;
                    }
                    I(514);
                    this.f5309F = this.f5310G;
                    this.j = false;
                    p1();
                    n(this.x);
                    b.e("ProcessorXG0010N stopped", this.f5328a);
                    if (this.f5346v == 525) {
                        I(259);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    b.k(e10.toString());
                    E(0);
                }
                break;
            default:
                super.q();
                try {
                    int iZ2 = z();
                    if (iZ2 != 0) {
                        E(iZ2);
                        return;
                    }
                    I(514);
                    this.f5309F = this.f5310G;
                    this.j = true;
                    if (q1()) {
                        if (v().f6785q) {
                            J0();
                            I(522);
                            b.e("wait master to handover ...", this.f5328a);
                            ArrayList arrayList = new ArrayList();
                            int i3 = t().f6683C;
                            byte[] bArr = v().f6743B;
                            if (bArr != null && i3 < 0) {
                                throw new IllegalArgumentException("invalid manufacture id");
                            }
                            arrayList.add(new p280x6.a(null, null, null, null, null, null, null, null, null, i3, bArr, null, 0, null));
                            p270w6.f fVar = new p270w6.f(17);
                            fVar.j = 31000L;
                            fVar.f38190r = arrayList;
                            u1(fVar);
                            b.d("start to upload secondary bud ...");
                            this.j = true;
                            this.f5335i = false;
                            m();
                            if (q1()) {
                                if (this.f5313J) {
                                    J0();
                                    I(258);
                                } else {
                                    I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                                }
                            }
                        } else if (this.f5313J) {
                            J0();
                            I(258);
                        } else {
                            I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                        }
                    }
                    n(this.x);
                    b.e("ProcessorXG0010S stopped", this.f5328a);
                    J();
                    if (this.f5346v == 525) {
                        I(259);
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    b.k(e11.toString());
                    E(0);
                }
                break;
        }
    }

    public boolean q1() {
        while (!this.f5334h) {
            try {
                if (o1() && t1()) {
                    B();
                    if (u().k()) {
                        b.d("no pending image file to upload.");
                        e1(u().f6729i, (byte) 1);
                        u().f6730l = this.f5304A;
                        return true;
                    }
                    b.d("has pending image file to upload");
                    if (v().f6755N == 1) {
                        e1(u().f6729i, (byte) 1);
                        this.f5309F = this.f5310G;
                        this.j = true;
                        m();
                        J0();
                        C();
                    } else if (v().f6755N == 3) {
                        P6.a aVar = this.f5347y;
                        if (aVar == null) {
                            e1(u().f6729i, (byte) 1);
                        } else if (z0(aVar, this.f5305B, v().f6745D * 4096)) {
                            e1(u().f6729i, (byte) 1);
                            b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                            this.j = true;
                            m();
                            A0();
                            C();
                        } else {
                            e1(u().f6729i, (byte) 0);
                        }
                    } else {
                        e1(u().f6729i, (byte) 0);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (DfuException e10) {
                b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                int errCode = e10.getErrCode();
                if (errCode == 4128) {
                    F(errCode, true);
                } else if (errCode == 4097 || errCode == 265) {
                    F(errCode, false);
                } else {
                    t0();
                    F(errCode, false);
                }
            }
            return false;
        }
        F(4128, true);
        return false;
    }

    public void r1() throws OtaException, LoadFileException {
        this.f5335i = false;
        I(517);
        try {
            Thread.sleep(1500L);
        } catch (InterruptedException unused) {
        }
        P0();
        if (this.f6339u0 != null) {
            if (this.f5329b) {
                b.i("start to read remote dev Mac Addr info");
            }
            v().n(a0(this.f6339u0));
        }
        N0();
        R0();
        if (this.f5328a) {
            b.d(v().toString());
        }
        U();
        this.f5335i = true;
        b.e("Ota Environment prepared.", this.f5328a);
    }

    public boolean s1() throws OtaException, LoadFileException {
        if (!r0()) {
            return false;
        }
        S0();
        u0();
        u().o();
        H0(u().f6729i);
        o0();
        s0();
        if (this.f5319P == 0) {
            V0();
        }
        if (this.f5319P - 12 >= u().f6722a) {
            b.j("Last send reach the bottom", this.f5329b);
        } else {
            x0(u().f6729i, this.f5319P);
            if (!m0()) {
                U();
                j(this.f5319P, false);
            }
            if (this.f5318O == 1) {
                j1(this.f6323i0, this.v1, this.x);
            } else {
                f1(this.f6323i0, this.v1, this.x);
            }
        }
        u().l();
        return true;
    }

    public boolean t1() throws OtaException, LoadFileException {
        if (!r0()) {
            return false;
        }
        S0();
        u().o();
        H0(u().f6729i);
        o0();
        s0();
        if (this.f5319P == 0) {
            V0();
        }
        if (this.f5319P - 12 >= u().f6722a) {
            b.j("Last send reach the bottom", this.f5329b);
        } else {
            x0(u().f6729i, this.f5319P);
            if (!m0()) {
                U();
                j(this.f5319P, false);
            }
            if (this.f5318O == 1) {
                j1(this.f6323i0, this.v1, this.x);
            } else {
                f1(this.f6323i0, this.v1, this.x);
            }
        }
        u().l();
        return true;
    }

    public void u1(p270w6.f fVar) throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(BuildConfig.VERSION_CODE);
        this.f5307D = 0;
        this.f5748c0 = false;
        Q(fVar);
        try {
            synchronized (this.f5747b0) {
                try {
                    if (this.f5307D == 0 && !this.f5748c0) {
                        this.f5747b0.wait(31000L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            b.k("findRemoteDevice interrupted, e = " + e10.toString());
            this.f5307D = 259;
        }
        if (this.f5307D == 0 && !this.f5748c0) {
            b.k("didn't find the secondary bud device");
            this.f5307D = 265;
        }
        if (this.f5307D != 0) {
            throw new OtaException("Error while scan remote device", this.f5307D);
        }
    }
}
