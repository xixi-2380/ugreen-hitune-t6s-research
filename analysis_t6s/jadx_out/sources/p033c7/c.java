package p033c7;

import F6.b;
import P6.a;
import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.baidu.platform.comapi.UIMsg;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.th3rdwave.safeareacontext.g;
import java.util.ArrayList;
import java.util.Arrays;
import p270w6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {
    @Override // V6.a
    public final int A() throws OtaException {
        if (!b1()) {
            return 0;
        }
        B();
        if (u().k()) {
            b.d("no pending image file to upload.");
            e1(u().f6729i, (byte) 1);
            u().f6730l = this.f5304A;
            if (!this.f5313J) {
                I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                return 3;
            }
            J0();
            I(258);
            return 3;
        }
        b.d(String.format("updateMechanism=%d, has pending image file to upload", Integer.valueOf(v().f6755N)));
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
        a aVar = this.f5347y;
        if (aVar == null) {
            e1(u().f6729i, (byte) 1);
            return 2;
        }
        if (!h1(this.x, aVar, this.f5348z, this.f5305B, v().f6745D * 4096)) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        e1(u().f6729i, (byte) 1);
        b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
        this.j = true;
        m();
        A0();
        C();
        return 2;
    }

    @Override // p033c7.a
    public final boolean M0() throws OtaException, LoadFileException {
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
            X0();
            if (this.f6339u0 != null) {
                if (this.f5328a) {
                    b.i("start to read remote dev Mac Addr info");
                }
                v().n(a0(this.f6339u0));
            }
            V0();
            Z0();
            if (this.f5328a) {
                b.d(v().toString());
            }
            U();
            this.f5335i = true;
            b.d("Ota Environment prepared.");
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    @Override // Y6.f
    public final void Y(d dVar) {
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
                    b.j("manufacturerSpecificData=" + g.d(bArrF), false);
                    b.j("rwsBdAddr= " + g.d(v().f6743B), false);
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
            }
        }
    }

    @Override // p033c7.a
    public final void g1(DfuException dfuException) {
        int errCode = dfuException.getErrCode();
        if (errCode == 4128) {
            F(errCode, true);
        } else if (errCode == 4097 || errCode == 265) {
            F(errCode, false);
        } else {
            t0();
            F(errCode, false);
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
            if (T0()) {
                if (this.f5313J) {
                    J0();
                    I(258);
                } else {
                    I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                }
            }
            n(this.x);
            b.j("DfuTask complete", this.f5329b);
            J();
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            b.k(e10.toString());
            E(0);
        }
    }
}
