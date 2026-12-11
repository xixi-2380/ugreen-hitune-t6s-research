package p075f7;

import Z6.k;
import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.baidu.platform.comapi.UIMsg;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.jieli.jl_rcsp.BuildConfig;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.th3rdwave.safeareacontext.g;
import java.util.ArrayList;
import java.util.Arrays;
import p033c7.a;
import p270w6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public boolean f30388J1;

    @Override // V6.a
    public final int A() throws OtaException, LoadFileException {
        if (!r0()) {
            return 0;
        }
        L0();
        d1();
        u().o();
        H0(u().f6729i);
        o0();
        if (v().f6788t) {
            s0();
        }
        if (this.f5319P == 0) {
            if (this.f5312I == 23) {
                i1((byte) 2);
            } else if (this.x.f4079I) {
                i1((byte) 3);
            } else {
                i1((byte) 0);
            }
        }
        if (this.f5319P - 12 >= u().f6722a) {
            F6.b.d("Last send reach the bottom");
        } else {
            m1(u().f6729i);
            if (this.f5318O == 1) {
                j1(this.f6323i0, this.v1, this.x);
            } else {
                f1(this.f6323i0, this.v1, this.x);
            }
        }
        u().l();
        B();
        if (u().k()) {
            F6.b.e("no pending image file to upload.", this.f5328a);
            e1(u().f6729i, (byte) 1);
            u().f6730l = this.f5304A;
            return 3;
        }
        F6.b.e("has pending image file to upload", this.f5328a);
        if (v().f6755N == 1) {
            e1(u().f6729i, (byte) 1);
            this.f5309F = this.f5310G;
            this.j = true;
            m();
            J0();
            C();
            return 2;
        }
        if (v().f6755N != 3) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        P6.a aVar = this.f5347y;
        if (aVar == null) {
            e1(u().f6729i, (byte) 1);
            return 2;
        }
        if (!z0(aVar, this.f5304A, v().f6745D * 4096)) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        e1(u().f6729i, (byte) 1);
        F6.b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
        this.j = true;
        m();
        A0();
        C();
        return 2;
    }

    @Override // p033c7.a
    public final boolean O0() throws OtaException, LoadFileException {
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
            a1();
            if (v().f6785q) {
                if (v().f6777g < 5) {
                    if (v().f6790v != 0) {
                        throw new OtaException("rws state not ready", 282);
                    }
                } else if (this.f30388J1) {
                    k kVarV = v();
                    if (!(!kVarV.x ? true : !kVarV.f6791y)) {
                        throw new OtaException("role swap failed, not target bud", DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
                    }
                }
            }
            if (this.f6339u0 != null) {
                if (this.f5328a) {
                    F6.b.i("start to read remote dev Mac Addr info");
                }
                v().n(a0(this.f6339u0));
            }
            Z0();
            c1();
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

    @Override // Y6.f
    public final void Y(d dVar) {
        ArrayList arrayList;
        BluetoothDevice bluetoothDevice = dVar.f38170a;
        f fVarH = f.h(dVar.c);
        boolean zContains = false;
        if (this.f5346v == 515) {
            String str = this.f5309F;
            if (str != null && str.equals(bluetoothDevice.getAddress())) {
                zContains = true;
            }
        } else {
            if (this.f5346v != 527) {
                F6.b.e("ignore process state: " + this.f5346v, this.f5329b);
                return;
            }
            if (fVarH == null) {
                F6.b.e("ignore , specScanRecord is null", this.f5328a);
            } else {
                F6.b.i(fVarH.toString());
                byte[] bArrF = fVarH.f(t().f6683C);
                if (bArrF != null) {
                    F6.b.j("manufacturerSpecificData=" + g.d(bArrF), false);
                    F6.b.j("rwsBdAddr= " + g.d(v().f6743B), false);
                    boolean zEquals = Arrays.equals(bArrF, v().f6743B);
                    if (zEquals) {
                        zContains = (v().f6777g < 5 || (arrayList = (ArrayList) fVarH.f19368d) == null) ? zEquals : arrayList.contains(ParcelUuid.fromString("020002fd-3c17-d293-8e48-14fe2e4da212"));
                    } else {
                        F6.b.j("not the same device", this.f5329b);
                    }
                }
            }
        }
        if (zContains) {
            this.f5308E = dVar.f38171b;
            this.f5309F = bluetoothDevice.getAddress();
            F6.b.e("find target device: name=" + this.f5308E + " address=" + this.f5309F, this.f5328a);
            k0();
            synchronized (this.f5747b0) {
                this.f5748c0 = true;
                this.f5747b0.notifyAll();
            }
        }
    }

    public final void n1() throws OtaException {
        J0();
        I(522);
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
            F6.b.k("findSecondaryBudDevice interrupted, e = " + e10.toString());
            this.f5307D = 259;
        }
        if (this.f5307D == 0 && !this.f5748c0) {
            F6.b.k("didn't find the secondary bud device");
            this.f5307D = 265;
        }
        if (this.f5307D != 0) {
            throw new OtaException("Error while scan remote device", this.f5307D);
        }
        F6.b.e("start to upload secondary bud ...", this.f5328a);
        this.j = true;
        this.f5335i = false;
        m();
        this.f30388J1 = true;
        if (T0()) {
            if (!this.f5313J) {
                I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
            } else {
                J0();
                I(258);
            }
        }
    }

    @Override // Y6.f, V6.a
    public final void q() {
        super.q();
        try {
            int iZ = z();
            if (iZ != 0) {
                E(iZ);
                return;
            }
            I(514);
            this.f5309F = this.f5310G;
            this.j = true;
            this.f30388J1 = false;
            if (T0()) {
                if (v().f6785q) {
                    n1();
                } else if (this.f5313J) {
                    J0();
                    I(258);
                } else {
                    I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                }
            }
            n(this.x);
            F6.b.e("ProcessorXG0010S stopped", this.f5328a);
            J();
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            E(0);
        }
    }
}
