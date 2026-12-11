package p075f7;

import F6.b;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import p033c7.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {
    @Override // V6.a
    public final int A() throws OtaException, LoadFileException {
        if (!r0()) {
            return 0;
        }
        d1();
        u0();
        u().o();
        H0(u().f6729i);
        o0();
        if (v().f6788t) {
            s0();
        }
        if (this.f5319P == 0) {
            if (this.f5312I == 22) {
                i1((byte) 2);
            } else if (this.x.f4079I) {
                i1((byte) 3);
            } else {
                i1((byte) 0);
            }
        }
        if (this.f5319P - 12 >= u().f6722a) {
            b.i("Last send reach the bottom");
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
            b.e("no pending image file to upload.", this.f5328a);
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
        b.e("has pending image file to upload", this.f5328a);
        if (v().f6755N == 1) {
            e1(u().f6729i, (byte) 1);
            this.f5309F = this.f5310G;
            this.j = false;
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
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        if (!z0(aVar, this.f5304A, v().f6745D * 4096)) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
        e1(u().f6729i, (byte) 1);
        this.f5309F = null;
        this.j = true;
        m();
        A0();
        C();
        return 2;
    }

    @Override // p033c7.a
    public final boolean O0() throws OtaException, LoadFileException {
        if (this.j) {
            if (TextUtils.isEmpty(this.f5309F)) {
                h0();
            }
            D0(this.f5309F);
            if (this.f5335i) {
                T();
            } else {
                n1();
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
                n1();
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

    public final void n1() throws OtaException, LoadFileException {
        this.f5335i = false;
        I(517);
        try {
            Thread.sleep(1500L);
        } catch (InterruptedException unused) {
        }
        a1();
        if (this.f6339u0 != null) {
            if (this.f5328a) {
                b.i("start to read remote dev Mac Addr info");
            }
            v().n(a0(this.f6339u0));
        }
        Z0();
        c1();
        if (this.f5328a) {
            b.d(v().toString());
        }
        U();
        this.f5335i = true;
        b.d("Ota Environment prepared.");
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
            this.j = false;
            T0();
            n(this.x);
            b.e("ProcessorXG0010N stopped", this.f5328a);
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            b.k(e10.toString());
            E(0);
        }
    }
}
