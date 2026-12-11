package Y6;

import B4.z;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f extends X6.b {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public p270w6.e f6319e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public volatile boolean f6320f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public e f6321g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public t6.c f6322h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public BluetoothGatt f6323i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public volatile l f6324j0;
    public volatile boolean k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public volatile boolean f6325l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public volatile boolean f6326m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public volatile boolean f6327n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Handler f6328o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final z f6329p0;

    public f(Context context, Z6.g gVar, Y y6) {
        super(context, gVar, y6);
        this.f6324j0 = null;
        this.k0 = false;
        this.f6325l0 = false;
        this.f6326m0 = false;
        this.f6327n0 = false;
        this.f6328o0 = new Handler(Looper.getMainLooper());
        this.f6329p0 = new z(this, 10);
    }

    @Override // V6.a
    public final void J() {
        this.f6320f0 = false;
        p270w6.e eVar = this.f6319e0;
        if (eVar != null) {
            eVar.i();
        }
    }

    @Override // X6.b
    public final boolean Q(p270w6.f fVar) {
        if (this.f5329b) {
            F6.b.i("start le scan");
        }
        this.f6320f0 = true;
        p270w6.e eVar = this.f6319e0;
        if (eVar == null) {
            if (this.f6321g0 == null) {
                this.f6321g0 = new e(this, 0);
            }
            this.f6319e0 = new p270w6.e(this.c, fVar, this.f6321g0);
        } else {
            eVar.f328d = fVar;
        }
        return this.f6319e0.j();
    }

    public final void W(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null) {
            BluetoothDevice device = bluetoothGatt.getDevice();
            boolean zB = t().b(4);
            if (this.f5328a) {
                F6.b.i("close gatt connection: " + p058e3.a.j(device.getAddress()) + ", closeClient=" + zB);
            }
            t6.c cVar = this.f6322h0;
            if (cVar != null) {
                cVar.b(device.getAddress(), zB);
            } else if (zB) {
                bluetoothGatt.close();
            }
        }
        K(1280);
    }

    public final void X(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) throws OtaException {
        byte[] bArr2;
        d0(bluetoothGatt, bluetoothGattCharacteristic, bArr, i3, false);
        if (this.f6327n0) {
            return;
        }
        if (bArr.length > i3) {
            byte[] bArr3 = new byte[i3];
            System.arraycopy(bArr, 0, bArr3, 0, i3);
            bArr2 = bArr3;
        } else {
            bArr2 = bArr;
        }
        u().a(bArr2.length);
        G();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    public void Y(p270w6.d dVar) {
        BluetoothDevice bluetoothDevice = dVar.f38170a;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVarH = com.bumptech.glide.load.engine.bitmap_recycle.f.h(dVar.c);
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
            String str = this.f5310G;
            if (str != null && str.equals(bluetoothDevice.getAddress())) {
                zEquals = true;
            }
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
            }
        }
    }

    public final boolean Z(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, boolean z10) {
        return d0(this.f6323i0, bluetoothGattCharacteristic, bArr, bArr != null ? bArr.length : -1, z10);
    }

    public final byte[] a0(BluetoothGattCharacteristic bluetoothGattCharacteristic) throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        if (this.f6323i0 == null) {
            F6.b.k("gatt == null");
            return null;
        }
        if (bluetoothGattCharacteristic == null) {
            F6.b.k("characteristic == null");
            return null;
        }
        if ((bluetoothGattCharacteristic.getProperties() & 2) == 0) {
            F6.b.k("characteristic not support PROPERTY_READ");
            return null;
        }
        boolean z10 = this.f5328a;
        Locale locale = Locale.US;
        F6.b.j("readCharacteristic:(handler=" + bluetoothGattCharacteristic.getInstanceId() + ") " + bluetoothGattCharacteristic.getUuid().toString(), z10);
        this.f5307D = 0;
        this.f5340p = null;
        this.f5339o = false;
        if (t6.c.f37741q.h(this.f6323i0, bluetoothGattCharacteristic)) {
            synchronized (this.f5338n) {
                try {
                    if (this.f5307D == 0 && !this.f5339o && this.f5337m == 515) {
                        this.f5338n.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    }
                } catch (InterruptedException e10) {
                    F6.b.k("mCharacteristicReadCalledLock Sleeping interrupted,e:" + e10);
                    this.f5307D = 259;
                }
            }
            if (this.f5307D == 0 && !this.f5339o) {
                F6.b.k("read value but no callback");
                this.f5307D = 261;
            }
        } else {
            F6.b.e("readCharacteristic failed", this.f5328a);
            this.f5307D = DfuException.ERROR_SEND_COMMAND_FAIL;
        }
        if (this.f5307D == 0) {
            return this.f5340p;
        }
        throw new OtaException("Error while send command", this.f5307D);
    }

    public final l b0(long j) throws OtaException {
        this.f5307D = 0;
        this.f6325l0 = true;
        try {
            synchronized (this.f5315L) {
                try {
                    if (this.f5307D == 0 && this.f6324j0 == null && this.f5337m == 515) {
                        this.f6325l0 = false;
                        this.f5315L.wait(j);
                    }
                    if (this.f5307D == 0 && !this.f6325l0) {
                        F6.b.l(String.format("wait notification timeout(%d)", Long.valueOf(j)), this.f5329b);
                        this.f5307D = DfuException.ERROR_NOTIFICATION_NO_RESPONSE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            F6.b.l("readNotificationResponse interrupted, " + e10.toString(), this.f5329b);
            this.f5307D = 259;
        }
        if (this.f5307D == 0) {
            return this.f6324j0;
        }
        throw new OtaException("Unable to receive notification", this.f5307D);
    }

    public final void c0(BluetoothGatt bluetoothGatt) {
        int i3 = this.f5337m;
        if (i3 == 0 || i3 == 1280) {
            if (this.f5328a) {
                F6.b.d("already disconnect");
            }
        } else if (bluetoothGatt == null) {
            if (this.f5328a) {
                F6.b.i("gatt == null");
            }
            K(0);
        } else {
            K(1024);
            if (this.f5328a) {
                F6.b.i("disconnect()");
            }
            bluetoothGatt.disconnect();
            N();
        }
    }

    public final boolean d0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3, boolean z10) throws OtaException {
        byte[] bArr2;
        boolean zL;
        int i10 = 4128;
        if (!z10 && this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        if (bluetoothGattCharacteristic == null) {
            F6.b.k("characteristic == null");
            return false;
        }
        if (bArr == null || i3 < 0) {
            F6.b.k("value == null || size < 0");
            return false;
        }
        this.f6324j0 = null;
        this.f5344t = true;
        boolean z11 = false;
        int i11 = 0;
        while (this.f5344t) {
            this.f5342r = false;
            if (i11 > 0) {
                if (this.f5329b) {
                    F6.b.i("re-send command just wait a while");
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (!z10 && this.f5334h) {
                    throw new OtaException("user aborted", i10);
                }
            }
            long j = bluetoothGattCharacteristic.getWriteType() == 2 ? 30000L : AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
            if (bluetoothGatt == null) {
                F6.b.k("gatt == null");
                zL = false;
            } else {
                if (bArr.length > i3) {
                    bArr2 = new byte[i3];
                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                } else {
                    bArr2 = bArr;
                }
                if (this.f5328a) {
                    F6.b.i(String.format(Locale.US, "[TX] WRITE_TYPE_0x%02X, (%d)%s << (%d)%s", Integer.valueOf(bluetoothGattCharacteristic.getWriteType()), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bArr2.length), com.th3rdwave.safeareacontext.g.d(bArr2)));
                }
                zL = t6.c.f37741q.l(bluetoothGatt, bluetoothGattCharacteristic, bArr2);
            }
            if (zL || t().f6685E.f3897h) {
                synchronized (this.f5341q) {
                    try {
                        if (!this.f5342r && this.f5337m == 515) {
                            this.f5341q.wait(j);
                        }
                    } catch (InterruptedException e10) {
                        F6.b.l("mWriteLock Sleeping interrupted,e:" + e10, this.f5328a);
                        if (this.f5307D == 0) {
                            this.f5307D = 259;
                        }
                    }
                }
                if (this.f5307D == 0 && !this.f5342r) {
                    F6.b.k("send command but no callback");
                    this.f5307D = 261;
                }
                z11 = zL;
            } else {
                F6.b.k("writePacket failed");
                this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
                z11 = false;
            }
            if (this.f5307D != 0 || i11 <= 3) {
                i11++;
            } else {
                F6.b.k("send command reach max try time");
                this.f5307D = DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES;
            }
            if (this.f5307D != 0) {
                throw new OtaException("Error while send command", this.f5307D);
            }
            i10 = 4128;
        }
        return z11;
    }

    public final void e0(int i3) {
        Z6.f fVar = t().f6689I;
        this.f5322S = p000a.b.d(fVar.f6679a, i3 - 3, fVar.f6680b);
    }

    public final void f0(int i3) {
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
        F6.b.e(String.format("terminateConnection, error = 0x%04X", Integer.valueOf(i3)), this.f5328a);
        BluetoothGatt bluetoothGatt = this.f6323i0;
        if (bluetoothGatt != null) {
            c0(bluetoothGatt);
            BluetoothGatt bluetoothGatt2 = this.f6323i0;
            if (t().b(2) || bluetoothGatt2.getDevice().getBondState() == 10) {
                p254u6.a.b(bluetoothGatt2);
            }
            W(this.f6323i0);
        }
    }

    @Override // V6.a
    public final void g() {
        Handler handler = this.f6328o0;
        if (handler != null) {
            handler.removeCallbacks(this.f6329p0);
        }
        super.g();
    }

    public final boolean g0() {
        if (this.f6323i0 == null) {
            F6.b.k("mBluetoothGatt == null");
            this.f5307D = 258;
            D();
            return false;
        }
        if (this.f5334h) {
            F6.b.k("task already aborted, ignore");
            this.f5307D = 4128;
            return false;
        }
        if (this.f5329b) {
            F6.b.d("Attempting to start service discovery...");
        }
        boolean zDiscoverServices = this.f6323i0.discoverServices();
        if (!zDiscoverServices) {
            if (this.f5329b) {
                F6.b.k("discoverServices failed");
            }
            this.f5307D = 258;
            D();
        }
        return zDiscoverServices;
    }

    public final void h0() throws OtaException {
        p270w6.f fVar = new p270w6.f(17);
        fVar.j = 31000L;
        ArrayList arrayList = new ArrayList();
        if (v().f6776f <= 3) {
            int i3 = t().f6683C;
            String str = this.f5310G;
            byte[] bArr = new byte[6];
            if (str != null) {
                bArr[5] = (byte) (Character.digit(str.charAt(16), 16) + (Character.digit(str.charAt(15), 16) * 16));
                bArr[4] = (byte) (Character.digit(str.charAt(13), 16) + (Character.digit(str.charAt(12), 16) * 16));
                bArr[3] = (byte) (Character.digit(str.charAt(10), 16) + (Character.digit(str.charAt(9), 16) * 16));
                bArr[2] = (byte) (Character.digit(str.charAt(7), 16) + (Character.digit(str.charAt(6), 16) * 16));
                bArr[1] = (byte) (Character.digit(str.charAt(4), 16) + (Character.digit(str.charAt(3), 16) * 16));
                bArr[0] = (byte) (Character.digit(str.charAt(1), 16) + (Character.digit(str.charAt(0), 16) * 16));
            } else {
                bArr[0] = 0;
                bArr[1] = 0;
                bArr[2] = 0;
                bArr[3] = 0;
                bArr[4] = 0;
                bArr[5] = 0;
            }
            if (i3 < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            arrayList.add(new p280x6.a(null, null, null, null, null, null, null, null, null, i3, bArr, null, 0, null));
        } else {
            int i10 = t().f6683C;
            byte[] bArr2 = v().f6746E;
            if (bArr2 != null && i10 < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            arrayList.add(new p280x6.a(null, null, null, null, null, null, null, null, null, i10, bArr2, null, 0, null));
        }
        fVar.f38190r = arrayList;
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(519);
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
            F6.b.k("scanLeDevice interrupted, e = " + e10.toString());
            this.f5307D = 259;
        }
        if (this.f5307D == 0 && !this.f5748c0) {
            F6.b.k("didn't find the special device");
            this.f5307D = 265;
        }
        if (this.f5307D != 0) {
            throw new OtaException("Error while scan remote ota device", this.f5307D);
        }
    }

    public final l i0() {
        return b0(t().f6697Q);
    }

    public final void j0() {
        if (this.f5334h) {
            F6.b.k("task already aborted, ignore");
            return;
        }
        int i3 = t().f6685E.c;
        if (i3 == 0) {
            F6.b.j("no need to set phy", this.f5329b);
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            F6.b.j("PHY not supported", this.f5329b);
            return;
        }
        if (this.f6323i0 == null) {
            F6.b.k("mBluetoothGatt == null");
            return;
        }
        F6.b.j("setPreferredPhy:" + i3, this.f5328a);
        if (i3 == 1) {
            this.f6323i0.setPreferredPhy(2, 2, 0);
            return;
        }
        if (i3 == 2) {
            this.f6323i0.setPreferredPhy(4, 4, 1);
        } else if (i3 != 3) {
            this.f6323i0.setPreferredPhy(2, 2, 0);
        } else {
            this.f6323i0.setPreferredPhy(4, 4, 2);
        }
    }

    public final boolean k0() {
        this.f6320f0 = false;
        p270w6.e eVar = this.f6319e0;
        if (eVar != null) {
            return eVar.l();
        }
        return true;
    }

    @Override // V6.a
    public void q() {
        this.f6327n0 = t().f6685E.f3892b;
    }

    @Override // X6.b, V6.a
    public void y() {
        super.y();
        this.f6322h0 = t6.c.f37741q;
        if (this.f6321g0 == null) {
            this.f6321g0 = new e(this, 0);
        }
        this.f6319e0 = new p270w6.e(this.c, null, this.f6321g0);
    }
}
