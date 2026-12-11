package p006a7;

import F6.b;
import P6.a;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.OtaException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {
    @Override // p006a7.b
    public final boolean L0() {
        a aVar;
        I(514);
        this.f5309F = this.f5310G;
        this.j = this.f5312I != 0;
        boolean z10 = false;
        while (!this.f5334h) {
            try {
                if (Q0() && N0()) {
                    B();
                    if (u().k()) {
                        b.d("no pending image file to upload.");
                        u().f6730l = this.f5304A;
                        if (this.f5313J) {
                            J0();
                            I(258);
                        } else {
                            I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                        }
                        z10 = true;
                    } else {
                        b.i("has pending image file to upload");
                        if (v().f6755N == 1) {
                            this.f5309F = this.f5310G;
                            this.j = this.f5312I != 0;
                            m();
                            J0();
                            C();
                        } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && z0(aVar, this.f5305B, v().f6745D * 4096)) {
                            b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                            if (this.f5312I == 0) {
                                this.f5309F = null;
                            }
                            this.j = true;
                            m();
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
                O0(e10);
                return z10;
            }
        }
        F(4128, true);
        return false;
    }

    public final boolean Q0() throws OtaException {
        if (this.f5312I != 0) {
            E0(this.f5309F);
            K0();
            if (this.f5335i) {
                T();
            } else {
                M0();
            }
            if (this.x != null) {
                return true;
            }
            E(4097);
            return false;
        }
        if (this.j) {
            if (TextUtils.isEmpty(this.f5309F)) {
                h0();
            }
            D0(this.f5309F);
            if (this.f5335i) {
                T();
            } else {
                M0();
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
                M0();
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
}
