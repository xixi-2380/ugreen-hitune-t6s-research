package p061e7;

import P6.a;
import R6.c;
import Y6.l;
import Z6.g;
import Z6.k;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import p167n.B;
import p270w6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p020b7.b {

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public final /* synthetic */ int f30254L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Context context, g gVar, Y y6, int i3) {
        super(context, gVar, y6, 1);
        this.f30254L1 = i3;
    }

    @Override // V6.a
    public void C() {
        BluetoothDevice next;
        switch (this.f30254L1) {
            case 1:
                if (!t().f6694N) {
                    F6.b.j("wait back connect", this.f5328a);
                    super.C();
                } else if (this.f5309F != null) {
                    Set<BluetoothDevice> bondedDevices = this.f5746a0.getBondedDevices();
                    if (bondedDevices == null || bondedDevices.size() <= 0) {
                        next = null;
                    } else {
                        Iterator<BluetoothDevice> it = bondedDevices.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next != null && this.f5309F.equals(next.getAddress())) {
                                }
                            } else {
                                next = null;
                            }
                        }
                    }
                    if (next == null) {
                        F6.b.i("device not paired, wait back connect");
                        super.C();
                    } else if (t6.b.k.c(4, next) != 2) {
                        F6.b.i("wait hid device back connect");
                        b(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    } else {
                        F6.b.i("HID device already connected:" + next.getAddress());
                        super.C();
                    }
                } else {
                    F6.b.i("invalid mOtaDeviceAddress, wait back connect");
                    super.C();
                }
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // p020b7.b
    public final boolean N0() {
        boolean zF1;
        a aVar;
        a aVar2;
        a aVar3;
        switch (this.f30254L1) {
            case 0:
                I(514);
                this.f5309F = this.f5310G;
                this.j = false;
                boolean z10 = false;
                while (!this.f5334h) {
                    try {
                        if (this.j) {
                            if (TextUtils.isEmpty(this.f5309F)) {
                                h0();
                            }
                            D0(this.f5309F);
                            if (this.f5335i) {
                                T();
                            } else {
                                g1();
                            }
                            if (this.x == null) {
                                E(4097);
                                zF1 = false;
                            } else {
                                K0();
                                this.j = true;
                                zF1 = true;
                            }
                        } else {
                            zF1 = f1();
                        }
                        if (zF1 && j1()) {
                            B();
                            if (u().k()) {
                                F6.b.i("no pending image file to upload.");
                                u().f6730l = this.f5304A;
                                if (this.f5313J) {
                                    L0();
                                    J0();
                                    I(258);
                                } else {
                                    I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                                }
                                z10 = true;
                            } else {
                                F6.b.i("has pending image file to upload");
                                if (v().f6755N == 1) {
                                    this.f5309F = this.f5310G;
                                    this.j = false;
                                    m();
                                    L0();
                                    J0();
                                    C();
                                } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && z0(aVar, this.f5304A, v().f6745D * 4096)) {
                                    F6.b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                                    this.f5309F = null;
                                    this.j = true;
                                    m();
                                    L0();
                                    A0();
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
                        int errCode = e10.getErrCode();
                        if (errCode == 4128) {
                            F(errCode, true);
                        } else {
                            if (errCode != 4097 && errCode != 265 && t0()) {
                                N();
                            }
                            F(errCode, false);
                        }
                    }
                }
                F(4128, true);
                return false;
            case 1:
                I(514);
                this.f5309F = this.f5310G;
                this.j = true;
                boolean z11 = false;
                while (!this.f5334h) {
                    try {
                        if (d1() && h1()) {
                            B();
                            if (u().k()) {
                                F6.b.i("no pending image file to upload.");
                                u().f6730l = this.f5304A;
                                if (this.f5313J) {
                                    L0();
                                    J0();
                                    I(258);
                                } else {
                                    I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                                }
                                z11 = true;
                            } else {
                                F6.b.i("has pending image file to upload");
                                if (v().f6755N == 1) {
                                    this.f5309F = this.f5310G;
                                    this.j = true;
                                    m();
                                    L0();
                                    J0();
                                    C();
                                } else if (v().f6755N == 3 && (aVar2 = this.f5347y) != null && z0(aVar2, this.f5304A, v().f6745D * 4096)) {
                                    F6.b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                                    this.j = true;
                                    m();
                                    L0();
                                    A0();
                                    C();
                                }
                            }
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused2) {
                            }
                            if (z11) {
                                return z11;
                            }
                        }
                        return false;
                    } catch (DfuException e11) {
                        F6.b.k(R5.a.N(this.f5346v) + ", " + e11.toString());
                        int errCode2 = e11.getErrCode();
                        if (errCode2 == 4128) {
                            F(errCode2, true);
                        } else if (errCode2 == 4097 || errCode2 == 265) {
                            F(errCode2, false);
                        } else {
                            t0();
                            F(errCode2, false);
                        }
                    }
                }
                F(4128, true);
                return false;
            default:
                I(514);
                this.f5309F = this.f5310G;
                this.j = true;
                boolean z12 = false;
                while (!this.f5334h) {
                    try {
                        if (e1() && i1()) {
                            B();
                            if (u().k()) {
                                F6.b.d("no pending image file to upload.");
                                u().f6730l = this.f5304A;
                                if (this.f5313J) {
                                    L0();
                                    J0();
                                    I(258);
                                } else {
                                    I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                                }
                                z12 = true;
                            } else {
                                F6.b.i("has pending image file to upload");
                                if (v().f6755N == 1) {
                                    this.f5309F = this.f5310G;
                                    this.j = true;
                                    m();
                                    this.f5335i = false;
                                    L0();
                                    J0();
                                    C();
                                } else if (v().f6755N == 3 && (aVar3 = this.f5347y) != null && z0(aVar3, this.f5304A, v().f6745D * 4096)) {
                                    F6.b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                                    this.j = true;
                                    m();
                                    this.f5335i = false;
                                    L0();
                                    A0();
                                    C();
                                }
                            }
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused3) {
                            }
                            if (z12) {
                                return z12;
                            }
                        }
                        return false;
                    } catch (DfuException e12) {
                        F6.b.k(R5.a.N(this.f5346v) + ", " + e12.toString());
                        int errCode3 = e12.getErrCode();
                        if (errCode3 == 4128) {
                            F(errCode3, true);
                        } else if (errCode3 == 4097 || errCode3 == 265) {
                            F(errCode3, false);
                        } else {
                            t0();
                            F(errCode3, false);
                        }
                    }
                }
                F(4128, true);
                return false;
        }
    }

    @Override // p020b7.b
    public boolean P0() throws OtaException {
        switch (this.f30254L1) {
            case 2:
                this.f5316M = new k(this.f5330d);
                if (this.f5334h) {
                    throw new OtaException("user aborted", 4128);
                }
                F6.b.e(String.format(Locale.US, "<< OPCODE_DFU_DEVICE_INFO (0x%02X)", (byte) 13), this.f5328a);
                Z(this.f6334p1, new byte[]{13}, false);
                if (this.f5329b) {
                    F6.b.i("... waiting OPCODE_DFU_DEVICE_INFO response");
                }
                l lVarI0 = i0();
                if (lVarI0.f6352e[0] == 1) {
                    v().o(1, lVarI0.f6352e);
                    return true;
                }
                F6.b.f("Get dev info failed");
                throw new OtaException("get remote dev info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
            default:
                return super.P0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    @Override // X6.b
    public void T() {
        int i3;
        switch (this.f30254L1) {
            case 2:
                for (a aVar : this.w) {
                    int[] iArr = this.f5749d0;
                    int i10 = aVar.k;
                    if (iArr == null || iArr.length <= 0) {
                        i3 = -1;
                    } else {
                        int length = iArr.length - 1;
                        int i11 = 0;
                        while (true) {
                            if (i11 > length) {
                                i3 = ~i11;
                            } else {
                                i3 = (i11 + length) >>> 1;
                                int i12 = iArr[i3];
                                if (i12 < i10) {
                                    i11 = i3 + 1;
                                } else if (i12 > i10) {
                                    length = i3 - 1;
                                }
                            }
                        }
                    }
                    if (i3 >= 0) {
                        F6.b.d(String.format("ignore 0x%04X, already ota", Integer.valueOf(aVar.k)));
                    } else if (aVar.k == v().f6766Z) {
                        F6.b.d(String.format("find NoTempImageId: 0x%04X", Integer.valueOf(aVar.k)));
                        this.x = aVar;
                        if (this.x != null) {
                            u().i(this.x, t().f6708i);
                        }
                        this.f5347y = null;
                        this.f5348z = -1;
                        break;
                    }
                }
                if (this.x != null) {
                    u().i(this.x, t().f6708i);
                }
                this.f5347y = null;
                this.f5348z = -1;
                break;
            default:
                super.T();
                break;
        }
    }

    @Override // X6.b
    public void U() throws LoadFileException {
        switch (this.f30254L1) {
            case 2:
                n(this.x);
                c cVar = new c();
                cVar.f4510f = t().f6703d;
                cVar.a(t().f6688H);
                cVar.f4506a = this.c;
                cVar.f4509e = t().f6700T;
                cVar.f4503A = t().f6698R;
                cVar.f4522t = t().c;
                cVar.f4517o = v();
                cVar.f4520r = t().c();
                cVar.f4521s = t().f();
                boolean zG = t().g();
                int i3 = t().f6706g;
                cVar.f4518p = zG;
                cVar.f4519q = i3;
                ArrayList<a> arrayListB = R6.b.B(cVar.b());
                this.w = new ArrayList();
                if (arrayListB != null && !arrayListB.isEmpty()) {
                    for (a aVar : arrayListB) {
                        if (this.f5329b) {
                            F6.b.d(String.format("0x%04X, 0x%04X", Integer.valueOf(aVar.k), Integer.valueOf(v().f6766Z)));
                        }
                        if (aVar.k == v().f6766Z) {
                            this.w.add(aVar);
                        }
                    }
                }
                ArrayList arrayList = this.w;
                if (arrayList == null || arrayList.size() <= 0) {
                    F6.b.l("pendingImageInputStreams == null || pendingImageInputStreams.size() <= 0", this.f5328a);
                    throw new LoadFileException("no available file to update", LoadFileException.ERROR_NO_AVAILABLE_FILE_TO_UPDATE);
                }
                if (u().f6727g == 0) {
                    this.f5749d0 = new int[this.w.size()];
                }
                u().n(this.w);
                if (this.f5328a) {
                    F6.b.i(u().toString());
                }
                T();
                return;
            default:
                super.U();
                return;
        }
    }

    @Override // Y6.f
    public void Y(d dVar) {
        switch (this.f30254L1) {
            case 2:
                BluetoothDevice bluetoothDevice = dVar.f38170a;
                f fVarH = f.h(dVar.c);
                boolean zEquals = false;
                if (this.f5346v == 519) {
                    if (fVarH == null) {
                        F6.b.e("ignore , specScanRecord is null", this.f5328a);
                        return;
                    }
                    if (this.f5329b) {
                        F6.b.i(fVarH.toString());
                    }
                    byte[] bArrF = fVarH.f(t().f6683C);
                    if (bArrF == null) {
                        F6.b.e("no match manufacture data found", this.f5328a);
                        return;
                    }
                    if (this.f5328a) {
                        F6.b.i("manufacturerSpecificData=" + com.th3rdwave.safeareacontext.g.d(bArrF));
                    }
                    if (v().f6776f <= 3) {
                        String strK = p058e3.a.k(bArrF, false);
                        if (this.f5329b) {
                            F6.b.i("manufacturerAddr= " + p058e3.a.j(strK) + ", mDeviceAddress= " + p058e3.a.j(this.f5310G));
                        }
                        if (strK.equals(this.f5310G)) {
                            zEquals = true;
                        }
                    } else {
                        if (this.f5329b) {
                            F6.b.i("deviceMac= " + com.th3rdwave.safeareacontext.g.d(v().f6746E));
                        }
                        zEquals = Arrays.equals(bArrF, v().f6746E);
                    }
                } else {
                    if (this.f5346v != 515) {
                        B.k(new StringBuilder("ignore process state: "), this.f5346v);
                        return;
                    }
                    if (fVarH == null) {
                        F6.b.d("ignore , specScanRecord is null");
                        return;
                    }
                    if (this.f5328a) {
                        F6.b.i(fVarH.toString());
                    }
                    byte[] bArrF2 = fVarH.f(t().f6683C);
                    if (bArrF2 == null) {
                        return;
                    }
                    if (this.f5329b) {
                        F6.b.i("manufacturerSpecificData=" + com.th3rdwave.safeareacontext.g.d(bArrF2));
                    }
                    String strK2 = p058e3.a.k(bArrF2, false);
                    if (this.f5329b) {
                        F6.b.i("manufacturerAddr= " + p058e3.a.j(strK2) + ", mDeviceAddress= " + p058e3.a.j(this.f5310G));
                    }
                    zEquals = "00:E0:12:34:77:88".equals(strK2);
                }
                if (zEquals) {
                    this.f5308E = dVar.f38171b;
                    this.f5309F = bluetoothDevice.getAddress();
                    if (this.f5328a) {
                        F6.b.d("find target device: name=" + this.f5308E + " address=" + this.f5309F);
                    }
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

    public boolean d1() throws OtaException, LoadFileException {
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
            O0();
            if (this.f5328a) {
                F6.b.d(v().toString());
            }
            U();
            this.f5335i = true;
            F6.b.d("Ota Environment prepared.");
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    public boolean e1() throws OtaException, LoadFileException {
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
            O0();
            if (this.f5328a) {
                F6.b.d(v().toString());
            }
            U();
            this.f5335i = true;
            F6.b.d("Ota Environment prepared.");
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    public boolean f1() throws OtaException, LoadFileException {
        E0(this.f5309F);
        int iL0 = l0();
        if (iL0 != 0) {
            throw new OtaException("load ota service failed", iL0);
        }
        if (this.f5335i) {
            T();
        } else {
            g1();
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
        K0();
        this.j = true;
        return true;
    }

    public void g1() throws OtaException, LoadFileException {
        this.f5335i = false;
        I(517);
        try {
            Thread.sleep(1500L);
        } catch (InterruptedException unused) {
        }
        P0();
        if (this.f6339u0 != null) {
            if (this.f5329b) {
                F6.b.i("start to read remote dev Mac Addr info");
            }
            v().m(a0(this.f6339u0));
        }
        O0();
        if (this.f5328a) {
            F6.b.d(v().toString());
        }
        U();
        this.f5335i = true;
        F6.b.d("Ota Environment prepared.");
    }

    public boolean h1() throws OtaException, LoadFileException {
        if (!r0()) {
            return false;
        }
        if (v().f6776f <= 3) {
            if (t().f6681A) {
                try {
                    Thread.sleep(((long) t().f6682B) * 1000);
                } catch (InterruptedException unused) {
                }
            }
            this.f5318O = R0();
            if (this.f5329b) {
                B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
            }
            if (this.f5318O == 1) {
                Q0();
            }
        } else {
            if (v().k) {
                this.f5318O = M0();
            } else {
                this.f5318O = 0;
            }
            if (this.f5329b) {
                B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
            }
        }
        u().o();
        H0(u().f6729i);
        o0();
        if (this.f5319P == 0) {
            T0();
        }
        if (this.f5319P - 12 >= u().f6722a) {
            F6.b.d("Last send reach the bottom");
        } else if (v().f6776f <= 3) {
            c1(u().f6729i);
            if (this.f5318O == 1) {
                V0(this.f6323i0, this.v1, this.x);
            } else {
                X0(this.f6323i0, this.v1, this.x);
            }
        } else {
            b1(u().f6729i);
            if (this.f5318O == 1) {
                Z0(this.f6323i0, this.v1);
            } else {
                Y0(this.f6323i0, this.v1, this.x);
            }
        }
        u().l();
        I0(u().f6729i);
        return true;
    }

    public boolean i1() throws OtaException, LoadFileException {
        if (!r0()) {
            return false;
        }
        if (v().f6776f <= 3) {
            if (t().f6681A) {
                try {
                    Thread.sleep(((long) t().f6682B) * 1000);
                } catch (InterruptedException unused) {
                }
            }
            this.f5318O = R0();
            if (this.f5328a) {
                B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
            }
            if (this.f5318O == 1) {
                Q0();
            }
        } else {
            if (this.f5328a) {
                F6.b.d("isBufferCheckEnabled=" + v().k);
            }
            if (v().k) {
                this.f5318O = M0();
            } else {
                this.f5318O = 0;
            }
            if (this.f5328a) {
                B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
            }
        }
        u().o();
        H0(u().f6729i);
        o0();
        if (this.f5319P == 0) {
            T0();
        }
        if (this.f5319P - 12 >= u().f6722a) {
            F6.b.d("Last send reach the bottom");
        } else if (v().f6776f <= 3) {
            c1(u().f6729i);
            if (this.f5318O == 1) {
                V0(this.f6323i0, this.v1, this.x);
            } else {
                X0(this.f6323i0, this.v1, this.x);
            }
        } else {
            b1(u().f6729i);
            if (this.f5318O == 1) {
                Z0(this.f6323i0, this.v1);
            } else {
                Y0(this.f6323i0, this.v1, this.x);
            }
        }
        this.f5749d0[u().f6725e] = this.x.k;
        u().l();
        I0(u().f6729i);
        return true;
    }

    public boolean j1() throws OtaException, LoadFileException {
        if (!r0()) {
            return false;
        }
        if (v().f6776f <= 3) {
            this.f5318O = R0();
            if (this.f5329b) {
                B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
            }
            if (this.f5318O == 1) {
                Q0();
            }
        } else {
            if (v().k) {
                this.f5318O = M0();
            } else {
                this.f5318O = 0;
            }
            if (this.f5329b) {
                B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
            }
        }
        u0();
        u().o();
        H0(u().f6729i);
        o0();
        if (this.f5319P == 0) {
            T0();
        }
        if (this.f5319P - 12 >= u().f6722a) {
            F6.b.d("Last send reach the bottom");
        } else if (v().f6776f <= 3) {
            c1(u().f6729i);
            if (this.f5318O == 1) {
                V0(this.f6323i0, this.v1, this.x);
            } else {
                X0(this.f6323i0, this.v1, this.x);
            }
        } else {
            b1(u().f6729i);
            if (this.f5318O == 1) {
                Z0(this.f6323i0, this.v1);
            } else {
                Y0(this.f6323i0, this.v1, this.x);
            }
        }
        u().l();
        I0(u().f6729i);
        return true;
    }
}
