package p061e7;

import P6.a;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.baidu.platform.comapi.UIMsg;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import java.io.IOException;
import p020b7.b;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {
    @Override // p020b7.b
    public final boolean N0() {
        a aVar;
        I(514);
        this.f5309F = this.f5310G;
        this.j = true;
        boolean z10 = false;
        while (!this.f5334h) {
            try {
                if (d1() && e1()) {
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
                        z10 = true;
                    } else {
                        F6.b.i("has pending image file to upload");
                        if (v().f6755N == 1) {
                            this.f5309F = this.f5310G;
                            this.j = true;
                            m();
                            L0();
                            J0();
                            C();
                        } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && z0(aVar, this.f5304A, v().f6745D * 4096)) {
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
                } else if (errCode == 4097 || errCode == 265) {
                    F(errCode, false);
                } else {
                    t0();
                    F(errCode, false);
                }
                return z10;
            }
        }
        F(4128, true);
        return false;
    }

    @Override // p020b7.b
    public final void X0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, a aVar) throws OtaException {
        int iC;
        o();
        this.f5307D = 0;
        this.f5345u = false;
        byte[] bArr = new byte[this.f5314K];
        while (!this.f5345u) {
            if (this.f5334h) {
                throw new OtaException("user aborted", 4128);
            }
            if (this.f5328a) {
                F6.b.i(u().toString());
            }
            L();
            try {
                int i3 = u().f6723b;
                if (i3 == 0) {
                    int i10 = this.f5314K;
                    byte[] bArr2 = new byte[i10];
                    aVar.C(bArr2, i10 - 12);
                    System.arraycopy(aVar.f4088h, 0, bArr, 0, 12);
                    System.arraycopy(bArr2, 0, bArr, 12, this.f5314K - 12);
                    iC = this.f5314K;
                } else {
                    iC = (i3 % 256 == 0 || (i3 % 256) % 240 != 0) ? aVar.C(bArr, aVar.f4100v) : aVar.C(bArr, 16);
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
                        return;
                    }
                    F6.b.f("Error while reading file with size: " + iC);
                    throw new OtaException("Error while reading file", 257);
                }
                if (v().f6780l) {
                    k(bArr, iC);
                }
                X(bluetoothGatt, bluetoothGattCharacteristic, bArr, iC);
                h();
                l();
            } catch (IOException unused) {
                throw new OtaException("Error while reading file", 257);
            }
        }
    }

    @Override // p020b7.b
    public final void Y0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, a aVar) throws OtaException {
        int iC;
        F6.b.e("uploadFirmwareImageForBeeUpdate", this.f5328a);
        o();
        this.f5307D = 0;
        this.f5345u = false;
        byte[] bArr = new byte[this.f5314K];
        while (!this.f5345u) {
            if (this.f5334h) {
                throw new OtaException("user aborted", 4128);
            }
            L();
            if (this.f5328a) {
                F6.b.i(u().toString());
            }
            try {
                int i3 = u().f6723b;
                if (i3 == 0) {
                    int i10 = this.f5314K;
                    byte[] bArr2 = new byte[i10];
                    aVar.C(bArr2, i10 - 12);
                    System.arraycopy(aVar.f4088h, 0, bArr, 0, 12);
                    System.arraycopy(bArr2, 0, bArr, 12, this.f5314K - 12);
                    iC = this.f5314K;
                } else {
                    iC = (i3 % 256 == 0 || (i3 % 256) % 240 != 0) ? aVar.C(bArr, aVar.f4100v) : aVar.C(bArr, 16);
                }
                if (u().f() < this.f5314K) {
                    F6.b.i("reach the end of the file, only read some");
                    iC = u().f();
                }
                if (iC <= 0) {
                    if (u().j()) {
                        F6.b.h("image file has already been send over");
                        return;
                    }
                    F6.b.f("Error while reading file with size: " + iC);
                    throw new OtaException("Error while reading file", 257);
                }
                if (v().f6780l) {
                    k(bArr, iC);
                }
                X(bluetoothGatt, bluetoothGattCharacteristic, bArr, iC);
                h();
                l();
            } catch (IOException unused) {
                throw new OtaException("Error while reading file", 257);
            }
        }
    }

    public final boolean d1() throws OtaException, LoadFileException {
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

    public final boolean e1() throws OtaException, LoadFileException {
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
            x0(u().f6729i, this.f5319P);
            if (u().f6723b != this.f5319P) {
                F6.b.j("mBytesSent != mImageUpdateOffset, reload image bin file", this.f5329b);
                U();
                j(this.f5319P, false);
            }
            if (u().f6723b != 0) {
                u().a(12);
            }
            if (this.f5328a) {
                F6.b.d(u().toString());
            }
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
        try {
            Thread.sleep(30L);
        } catch (InterruptedException unused2) {
        }
        I0(u().f6729i);
        return true;
    }
}
