package p033c7;

import P6.a;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {
    @Override // V6.a
    public final int A() throws OtaException {
        if (!b1()) {
            return 0;
        }
        B();
        if (u().k()) {
            F6.b.e("no pending image file to upload.", this.f5328a);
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
        F6.b.e("has pending image file to upload", this.f5328a);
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
        a aVar = this.f5347y;
        if (aVar == null) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        if (!h1(this.x, aVar, this.f5348z, this.f5305B, v().f6745D * 4096)) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        e1(u().f6729i, (byte) 1);
        F6.b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
        this.f5309F = null;
        this.j = true;
        m();
        A0();
        C();
        return 2;
    }

    @Override // p033c7.a
    public final boolean M0() throws OtaException, LoadFileException {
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

    @Override // p033c7.a
    public final void g1(DfuException dfuException) {
        int errCode = dfuException.getErrCode();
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
    }

    public final void n1() throws OtaException, LoadFileException {
        this.f5335i = false;
        I(517);
        try {
            Thread.sleep(1500L);
        } catch (InterruptedException unused) {
        }
        X0();
        if (this.f6339u0 != null) {
            if (this.f5328a) {
                F6.b.i("start to read remote dev Mac Addr info");
            }
            v().n(a0(this.f6339u0));
        }
        V0();
        Z0();
        if (this.f5328a) {
            F6.b.d(v().toString());
        }
        U();
        this.f5335i = true;
        F6.b.d("Ota Environment prepared.");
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
            F6.b.e("ProcessorXG0010N stopped", this.f5328a);
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            E(0);
        }
    }
}
