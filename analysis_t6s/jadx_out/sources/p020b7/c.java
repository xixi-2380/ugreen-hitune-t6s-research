package p020b7;

import F6.b;
import P6.a;
import Z6.g;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.Iterator;
import java.util.Set;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public final /* synthetic */ int f13906L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Context context, g gVar, Y y6, int i3) {
        super(context, gVar, y6, 0);
        this.f13906L1 = i3;
    }

    @Override // V6.a
    public void C() {
        BluetoothDevice next;
        switch (this.f13906L1) {
            case 1:
                if (!t().f6694N) {
                    b.i("wait back connect");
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
                        b.j("device not paired, wait back connect", this.f5329b);
                        super.C();
                    } else if (t6.b.k.c(4, next) != 2) {
                        b.j("wait hid device back connect", this.f5329b);
                        b(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    } else {
                        b.j("HID device already connected:" + next.getAddress(), this.f5329b);
                        super.C();
                    }
                } else {
                    b.i("invalid mOtaDeviceAddress, wait back connect");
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
        a aVar;
        a aVar2;
        switch (this.f13906L1) {
            case 0:
                I(514);
                this.f5309F = this.f5310G;
                this.j = false;
                boolean z10 = false;
                while (!this.f5334h) {
                    try {
                        if (d1() && U0()) {
                            B();
                            if (u().k()) {
                                b.i("no pending image file to upload.");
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
                                    this.j = false;
                                    m();
                                    J0();
                                    C();
                                } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && z0(aVar, this.f5304A, v().f6745D * 4096)) {
                                    b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                                    this.f5309F = null;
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
                        W0(e10);
                    }
                }
                F(4128, true);
                return false;
            default:
                I(514);
                this.f5309F = this.f5310G;
                this.j = true;
                boolean z11 = false;
                while (!this.f5334h) {
                    try {
                        E0(this.f5309F);
                        K0();
                        if (this.f5335i) {
                            T();
                        } else {
                            O0();
                        }
                        if (this.x == null) {
                            E(4097);
                            return false;
                        }
                        if (!U0()) {
                            return false;
                        }
                        B();
                        if (u().k()) {
                            b.i("no pending image file to upload.");
                            u().f6730l = this.f5304A;
                            if (this.f5313J) {
                                J0();
                                I(258);
                            } else {
                                I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
                            }
                            z11 = true;
                        } else {
                            b.i("has pending image file to upload");
                            if (v().f6755N == 1) {
                                this.f5309F = this.f5310G;
                                this.j = true;
                                m();
                                J0();
                                C();
                            } else if (v().f6755N == 3 && (aVar2 = this.f5347y) != null && z0(aVar2, this.f5304A, v().f6745D * 4096)) {
                                b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                                this.j = true;
                                m();
                                A0();
                                C();
                            }
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused2) {
                        }
                        if (z11) {
                        }
                    } catch (DfuException e11) {
                        W0(e11);
                    }
                    return z11;
                }
                F(4128, true);
                return false;
        }
    }

    @Override // p020b7.b
    public boolean U0() throws OtaException, LoadFileException {
        switch (this.f13906L1) {
            case 1:
                if (!r0()) {
                    return false;
                }
                if (v().k) {
                    this.f5318O = M0();
                } else {
                    this.f5318O = 0;
                }
                if (this.f5329b) {
                    B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
                }
                u().o();
                a1(ErrorCode.MSP_ERROR_USER_CANCELLED);
                H0(u().f6729i);
                o0();
                if (this.f5319P == 0) {
                    S0();
                }
                if (this.f5319P - 12 >= u().f6722a) {
                    b.j("Last send reach the bottom", this.f5329b);
                } else {
                    b1(u().f6729i);
                    if (this.f5318O == 1) {
                        X0(this.f6323i0, this.v1, this.x);
                    } else {
                        V0(this.f6323i0, this.v1, this.x);
                    }
                }
                u().l();
                I0(u().f6729i);
                return true;
            default:
                return super.U0();
        }
    }

    public boolean d1() throws OtaException, LoadFileException {
        if (this.j) {
            if (TextUtils.isEmpty(this.f5309F)) {
                h0();
            }
            D0(this.f5309F);
            if (this.f5335i) {
                T();
            } else {
                O0();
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
                O0();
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
