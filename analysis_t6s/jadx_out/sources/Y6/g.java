package Y6;

import C4.p;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends f {

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public final b f6330C1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public UUID f6331b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public UUID f6332i1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public BluetoothGattService f6333k1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public BluetoothGattCharacteristic f6334p1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public UUID f6335q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public BluetoothGattService f6336r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public BluetoothGattCharacteristic f6337s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public BluetoothGattCharacteristic f6338t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public BluetoothGattCharacteristic f6339u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public UUID f6340v0;
    public BluetoothGattCharacteristic v1;
    public byte x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f6341y1;

    public g(Context context, Z6.g gVar, Y y6) {
        super(context, gVar, y6);
        this.f6335q0 = m.f6353a;
        this.f6340v0 = h.f6342a;
        this.f6331b1 = h.f6343b;
        this.f6332i1 = h.c;
        this.x1 = (byte) -1;
        this.f6341y1 = false;
        this.f6330C1 = new b(this, 1);
    }

    public final void A0() throws OtaException {
        C0(new byte[]{4, 1});
    }

    public abstract void B0(l lVar);

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    public final void C0(byte[] bArr) throws OtaException {
        int errCode;
        boolean Z7;
        I(524);
        boolean z10 = false;
        try {
            F6.b.j("<< OPCODE_DFU_ACTIVE_IMAGE_RESET(0x04)", this.f5329b);
            Z7 = Z(this.f6334p1, bArr, false);
        } catch (DfuException e10) {
            if (e10.getErrCode() == 4128) {
                errCode = 4128;
            } else if (t().k) {
                F6.b.k("active cmd has no response, notify error");
                errCode = e10.getErrCode();
            } else {
                F6.b.e("active cmd has no response, ignore", this.f5328a);
                Z7 = true;
            }
            if (z10) {
                throw new OtaException(errCode);
            }
            F6.b.e("image active success", this.f5329b);
            f0(this.f5307D);
            n(this.x);
        }
        z10 = Z7;
        errCode = 0;
        if (z10) {
            throw new OtaException(errCode);
        }
        F6.b.e("image active success", this.f5329b);
        f0(this.f5307D);
        n(this.x);
    }

    public final void D0(String str) throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(520);
        int iF0 = F0(str);
        if (iF0 == 0) {
            return;
        }
        if (iF0 != 4128) {
            throw new OtaException("connectOtaRemoteDevice failed", iF0);
        }
        throw new OtaException("aborted, connectRemoteDevice failed", iF0);
    }

    public final void E0(String str) throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(516);
        int iF0 = F0(str);
        if (iF0 == 0) {
            return;
        }
        if (iF0 == 4128) {
            throw new OtaException("aborted, connectRemoteDevice failed", iF0);
        }
        p270w6.f fVar = new p270w6.f(17);
        fVar.j = 31000L;
        ArrayList arrayList = new ArrayList();
        p270w6.b bVar = new p270w6.b(1);
        if (str == null) {
            bVar.c = str;
        } else {
            bVar.a(0, str, null);
        }
        arrayList.add(bVar.b());
        fVar.f38190r = arrayList;
        fVar.f38181g = str;
        O(fVar);
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        int iF1 = F0(str);
        if (iF1 == 0) {
            return;
        }
        if (iF1 != 4128) {
            throw new OtaException("connectRemoteDevice failed", iF1);
        }
        throw new OtaException("aborted, connectRemoteDevice failed", iF1);
    }

    public final int F0(String str) {
        int i3 = t().f6685E.f3898i;
        int i10 = t().x;
        int i11 = 0;
        while (!this.f5334h) {
            int i12 = 264;
            if (P(str) != null) {
                K(256);
                this.f5307D = 0;
                this.k = false;
                if (this.f5328a) {
                    F6.b.i("Connecting to device:" + p058e3.a.j(str) + ", isConnectedCallbackCome=" + this.k);
                }
                this.f6322h0.k(str, this.f6330C1);
                boolean zC = this.f6322h0.c(str, i3, this.f6330C1);
                BluetoothGatt bluetoothGattF = this.f6322h0.f(str);
                this.f6323i0 = bluetoothGattF;
                if (zC) {
                    synchronized (this.f5336l) {
                        try {
                            if (this.f5329b) {
                                F6.b.i(String.format("isConnectedCallbackCome=%b, mErrorState=0x%04X", Boolean.valueOf(this.k), Integer.valueOf(this.f5307D)));
                            }
                            if (!this.k && this.f5307D == 0) {
                                if (this.f5328a) {
                                    F6.b.d("wait for connect gatt for " + t().f6720y + " ms");
                                }
                                try {
                                    this.f5336l.wait(t().f6720y);
                                } catch (InterruptedException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (this.f5307D == 0) {
                    if (!this.k) {
                        F6.b.k("wait connect callback timeout");
                        this.f5307D = 260;
                    } else if (bluetoothGattF == null || this.f5337m != 515) {
                        F6.b.k("connect with some error, mConnectionState=" + this.f5337m);
                        this.f5307D = 264;
                    }
                }
                this.f6322h0.g(str);
                i12 = this.f5307D;
            }
            if (i12 == 0) {
                return 0;
            }
            if ((i12 & (-2049)) != 133) {
                c0(this.f6323i0);
            } else {
                F6.b.l("connect fail with GATT_ERROR, do not need disconnect", this.f5329b);
            }
            W(this.f6323i0);
            try {
                Thread.sleep(1600L);
            } catch (InterruptedException unused2) {
            }
            i11++;
            F6.b.e("tryConnectTime=" + i11, this.f5329b);
            if (i11 >= i10) {
                return i12;
            }
        }
        return 4128;
    }

    public boolean G0(BluetoothGatt bluetoothGatt) {
        BluetoothGattService service = bluetoothGatt.getService(this.f6335q0);
        this.f6336r0 = service;
        if (service == null) {
            F6.b.k("OTA_SERVICE not found: " + this.f6335q0.toString());
            return false;
        }
        UUID uuid = m.c;
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid);
        this.f6337s0 = characteristic;
        if (characteristic == null) {
            F6.b.e("OTA_CONTROL_ENTER_OTA_MODE_CHARACTERISTIC not found: " + uuid, this.f5328a);
        } else {
            characteristic.setWriteType(1);
        }
        BluetoothGattService bluetoothGattService = this.f6336r0;
        UUID uuid2 = m.f6355d;
        BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(uuid2);
        this.f6339u0 = characteristic2;
        if (characteristic2 == null) {
            F6.b.e("OTA_MAC_ADDR_CHARACTERISTIC_UUID not found:" + uuid2, this.f5328a);
        }
        BluetoothGattService bluetoothGattService2 = this.f6336r0;
        UUID uuid3 = m.f6356e;
        BluetoothGattCharacteristic characteristic3 = bluetoothGattService2.getCharacteristic(uuid3);
        this.f6338t0 = characteristic3;
        if (characteristic3 == null) {
            F6.b.e("OTA_DEVICE_INFO_CHARACTERISTIC_UUID not found:" + uuid3, this.f5328a);
        }
        return true;
    }

    public void H0(int i3) throws OtaException {
        n nVar;
        int i10;
        int i11;
        int i12;
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        int i13 = 0;
        l lVarV0 = v0((byte) 6, new byte[]{6, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255)});
        if (lVarV0 == null || (i10 = lVarV0.f6351d) == 0) {
            nVar = new n((byte) 2, 0, 0, 0);
        } else {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(lVarV0.f6352e);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            byte b10 = byteBufferWrap.get();
            if (i10 == 7) {
                int i14 = byteBufferWrap.getShort(1) & 65535;
                i11 = byteBufferWrap.getInt(3);
                i12 = 0;
                i13 = i14;
            } else if (i10 == 11) {
                i13 = byteBufferWrap.getInt(1);
                int i15 = byteBufferWrap.getInt(5);
                i12 = byteBufferWrap.getShort(9) & 65535;
                i11 = i15;
            } else {
                i11 = 0;
                i12 = 0;
            }
            nVar = new n(b10, i13, i11, i12);
        }
        byte b11 = nVar.f6360b;
        if (b11 != 1) {
            String str = String.format("0x%02X, Get target image info failed", Byte.valueOf(b11));
            F6.b.k(str);
            throw new OtaException(str, b11 | 512);
        }
        F6.b.j(nVar.toString(), this.f5329b);
        this.f5319P = nVar.f6361d;
        this.f5320Q = nVar.f6362e;
    }

    public final void I0(int i3) throws OtaException {
        int i10 = v().f6769b;
        int i11 = v().f6777g;
        n nVar = new n(0);
        nVar.c = i10;
        nVar.f6361d = i11;
        nVar.f6362e = i3;
        nVar.f6360b = (byte) 0;
        if (this.f5328a) {
            F6.b.d(nVar.toString());
        }
        Z(this.f6334p1, nVar.b(), false);
        byte b10 = b0(p000a.b.l(u().f6722a)).f6352e[0];
        if (b10 != 1) {
            F6.b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b10)));
            throw new OtaException("Validate FW failed", b10 | 512);
        }
        if (this.f5329b) {
            F6.b.d("Validate FW success");
        }
    }

    public void J0() throws OtaException {
        C0(new byte[]{4});
    }

    public final void K0() throws OtaException {
        if (this.f6333k1 == null) {
            F6.b.l("DFU_SERVICE not found:" + this.f6340v0.toString(), this.f5328a);
            throw new OtaException("load dfu service failed", 262);
        }
        if (this.f6334p1 == null) {
            F6.b.l("not found DFU_CONTROL_POINT_UUID : " + this.f6332i1.toString(), this.f5328a);
            throw new OtaException("load dfu service failed", 263);
        }
        if (this.v1 != null) {
            return;
        }
        F6.b.l("not found DFU_DATA_UUID :" + this.f6331b1.toString(), this.f5328a);
        throw new OtaException("load dfu service failed", 263);
    }

    public final int l0() {
        if (this.f6336r0 == null) {
            F6.b.k("OTA SERVICE not found:" + this.f6335q0.toString());
            return 262;
        }
        if (this.f6337s0 != null) {
            return 0;
        }
        F6.b.k("not found OTA_CONTROL_ENTER_OTA_MODE_CHARACTERISTIC : " + m.c.toString());
        return 263;
    }

    public final boolean m0() {
        int i3 = this.f5319P;
        boolean z10 = i3 == -1 || i3 == u().f6723b;
        if (this.f5329b) {
            Locale locale = Locale.US;
            int i10 = this.f5319P;
            int i11 = u().f6723b;
            StringBuilder sb2 = new StringBuilder("checkUpdateOffsetAlignment(");
            sb2.append(z10);
            sb2.append("), imageUpdateOffset=");
            sb2.append(i10);
            sb2.append(", localOffset=");
            B.k(sb2, i11);
        }
        return z10;
    }

    public final void n0() {
        try {
            this.f6335q0 = t().f6685E.f3893d.getUuid();
            this.f6340v0 = t().f6685E.f3894e.getUuid();
            this.f6331b1 = t().f6685E.f3895f.getUuid();
            this.f6332i1 = t().f6685E.f3896g.getUuid();
        } catch (Exception e10) {
            F6.b.k(e10.toString());
        }
    }

    public final void o0() {
        if (t().j || this.f5319P == 0) {
            return;
        }
        this.f5319P = 0;
        F6.b.j(String.format(Locale.US, "correctImageUpdateOffsetForBreakResume, imageUpdateOffset=0x%08X(%d)", 0, Integer.valueOf(this.f5319P)), this.f5328a);
    }

    public final void p0() throws OtaException {
        BluetoothGatt bluetoothGatt = this.f6323i0;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6334p1;
        int properties = bluetoothGattCharacteristic.getProperties();
        if ((properties & 16) == 0) {
            F6.b.k("check properties failed: " + properties);
            return;
        }
        if (this.f5328a) {
            F6.b.i("setCharacteristicNotification() - uuid: " + bluetoothGattCharacteristic.getUuid() + " enabled: true");
        } else {
            F6.b.i("setCharacteristicNotification() enabled: true");
        }
        if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true)) {
            this.f5307D = DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR;
            throw new OtaException("setCharacteristicNotification failed", this.f5307D);
        }
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(m.f6354b);
        if (descriptor == null) {
            this.f5307D = DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR;
            throw new OtaException("no descriptor exist", this.f5307D);
        }
        boolean z10 = descriptor.getValue() != null && descriptor.getValue().length == 2 && descriptor.getValue()[0] > 0 && descriptor.getValue()[1] == 0;
        AbstractC1141j.B("current cccd state: ", z10, this.f5328a);
        if (z10) {
            F6.b.k("cccd already enabled");
            return;
        }
        this.f5307D = 0;
        this.k0 = false;
        if (!p254u6.a.d(bluetoothGatt, descriptor, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE)) {
            this.f5307D = DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR;
            throw new OtaException("writeDescriptor failed", this.f5307D);
        }
        synchronized (this.f5315L) {
            try {
                if (this.f5307D == 0 && !this.k0) {
                    try {
                        if (this.f5329b) {
                            F6.b.i("wait writeDescriptor for 15000ms");
                        }
                        this.f5315L.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    } catch (InterruptedException e10) {
                        F6.b.e("wait writeDescriptor interrupted: " + e10.toString(), this.f5328a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f5307D == 0 && !this.k0) {
            F6.b.k("Enabling ".concat(" notifications failed"));
            this.f5307D = DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR;
        }
        if (this.f5307D != 0) {
            throw new OtaException("Unable to set notifications state", this.f5307D);
        }
        if (this.f5328a) {
            F6.b.i("enable".concat(" notifications success"));
        }
    }

    public final boolean q0() throws OtaException {
        boolean Z7;
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        if (this.f6337s0 == null) {
            return false;
        }
        I(518);
        F6.b.e("<< enable device to enter OTA mode", this.f5328a);
        try {
            Z7 = Z(this.f6337s0, m.f6358g, false);
        } catch (DfuException e10) {
            boolean z10 = e10.getErrCode() != 267;
            F6.b.d("<< enter ota mode failed, ignore it: " + e10.getMessage());
            this.f5307D = 0;
            Z7 = z10;
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
        if (Z7 && t().f6693M) {
            N();
        }
        W(this.f6323i0);
        return Z7;
    }

    public final boolean r0() throws OtaException {
        if (this.f5334h) {
            F(4128, true);
            return false;
        }
        if (!e()) {
            return false;
        }
        I(521);
        F6.b.e(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)), this.f5329b);
        if (this.f5329b) {
            F6.b.i(u().toString());
        }
        p0();
        if (t().f6685E.f3898i != 1) {
            BluetoothGatt bluetoothGatt = this.f6323i0;
            this.f5307D = 0;
            this.f6326m0 = false;
            if (this.f5328a) {
                F6.b.d("requestMtu: 256");
            }
            if (bluetoothGatt.requestMtu(256)) {
                try {
                    synchronized (this.f5315L) {
                        try {
                            if (!this.f6326m0 && this.f5307D == 0) {
                                this.f5315L.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException e10) {
                    F6.b.l("requestMtu: Sleeping interrupted, e = " + e10, this.f5328a);
                }
                if (!this.f6326m0 && this.f5307D == 0 && this.f5329b) {
                    F6.b.d("requestMtu No CallBack");
                }
            } else {
                F6.b.k("requestMtu failed");
            }
        }
        j0();
        return true;
    }

    public final void s0() {
        byte b10;
        int i3 = this.f5330d;
        int i10 = v().f6777g;
        int i11 = u().f6729i;
        int i12 = u().f6725e + 1;
        int i13 = u().f6724d;
        if (i3 == 16) {
            b10 = 19;
        } else {
            b10 = (i3 == 21 || i3 == 20) ? (byte) 18 : (byte) 0;
        }
        if (this.f5328a) {
            F6.b.d(String.format("ReportImageNumberCmd(0x%02X) {", Byte.valueOf(b10)) + String.format(Locale.US, "\t%d/%d imageId=0x%04X", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i11)) + "}");
        }
        Z(this.f6334p1, new byte[]{b10, (byte) (i11 & 255), (byte) ((i11 >> 8) & 255), (byte) (i12 & 255), (byte) (i13 & 255)}, false);
    }

    public final boolean t0() {
        try {
            F6.b.j("<< OPCODE_DFU_RESET_SYSTEM", this.f5329b);
            return Z(this.f6334p1, new byte[]{5}, true);
        } catch (DfuException e10) {
            F6.b.l(String.format("Send OPCODE_DFU_RESET_SYSTEM failed, ignore it, error code= 0x%04X", Integer.valueOf(e10.getErrCode())), this.f5329b);
            this.f5307D = 0;
            return false;
        }
    }

    public final void u0() throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        byte[] bArr = new byte[8];
        Z6.e eVar = t().f6684D;
        if (eVar != null) {
            int i3 = eVar.f6677b;
            bArr[0] = (byte) (i3 & 255);
            bArr[1] = (byte) ((i3 >> 8) & 255);
            int i10 = eVar.f6676a;
            bArr[2] = (byte) (i10 & 255);
            bArr[3] = (byte) ((i10 >> 8) & 255);
            int i11 = eVar.c;
            bArr[4] = (byte) (i11 & 255);
            bArr[5] = (byte) ((i11 >> 8) & 255);
            int i12 = eVar.f6678d;
            bArr[6] = (byte) (i12 & 255);
            bArr[7] = (byte) ((i12 >> 8) & 255);
        }
        boolean z10 = this.f5329b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("BleDfuCmd(0x%02X) {", (byte) 7));
        Locale locale = Locale.US;
        sb2.append("\n\tparams=" + com.th3rdwave.safeareacontext.g.d(bArr));
        sb2.append("\n}");
        F6.b.j(sb2.toString(), z10);
        try {
            byte[] bArr2 = new byte[9];
            bArr2[0] = 7;
            System.arraycopy(bArr, 0, bArr2, 1, 8);
            v0((byte) 7, bArr2);
        } catch (DfuException e10) {
            F6.b.k("ignore connection parameters update exception: " + e10.getMessage());
            this.f5307D = 0;
        }
    }

    public final l v0(byte b10, byte[] bArr) {
        return w0(bArr, t().f6697Q, b10);
    }

    public final l w0(byte[] bArr, long j, byte b10) throws OtaException {
        F6.b.j(String.format("<< sendControlCommandWithResponse(0x%02X)", Byte.valueOf(b10)), this.f5329b);
        this.x1 = b10;
        Z(this.f6334p1, bArr, false);
        l lVarB0 = b0(j);
        this.x1 = (byte) -1;
        return lVarB0;
    }

    public final void x0(int i3, int i10) {
        int i11 = v().f6777g;
        p pVar = new p(1);
        pVar.f619b = i3;
        pVar.c = i10;
        if (this.f5329b) {
            F6.b.i(pVar.toString());
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6334p1;
        int i12 = pVar.f619b;
        int i13 = pVar.c;
        Z(bluetoothGattCharacteristic, new byte[]{2, (byte) (i12 & 255), (byte) ((i12 >> 8) & 255), (byte) (i13 & 255), (byte) ((i13 >> 8) & 255), (byte) ((i13 >> 16) & 255), (byte) ((i13 >> 24) & 255)}, false);
    }

    @Override // Y6.f, X6.b, V6.a
    public final void y() {
        super.y();
        n0();
        this.f5333g = true;
        F6.b.j("DfuTask initialized", this.f5328a);
    }

    public final void y0(l lVar) {
        synchronized (this.f5315L) {
            try {
                if (this.x1 == 7) {
                    this.f6324j0 = lVar;
                    this.f6325l0 = true;
                    this.f5315L.notifyAll();
                } else {
                    F6.b.j("ignore connection parameters notification", this.f5329b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean z0(P6.a aVar, int i3, int i10) {
        if (aVar.f4072B == 0) {
            F6.b.j(String.format(Locale.US, "ignore temp buffer check (0x%04X)", Integer.valueOf(aVar.k)), this.f5329b);
            return false;
        }
        boolean z10 = this.f5329b;
        Locale locale = Locale.US;
        StringBuilder sbL = androidx.media3.common.d.l(aVar.F(), i3, "nextBinSize=", ", used=", ", bufferSize=");
        sbL.append(i10);
        F6.b.j(sbL.toString(), z10);
        return aVar.F() + i3 > i10;
    }
}
