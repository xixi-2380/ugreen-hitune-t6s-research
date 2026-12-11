package p114i7;

import X6.b;
import Y6.e;
import Z6.g;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import androidx.media3.common.d;
import com.baidu.platform.comapi.UIMsg;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothSppPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralManager;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import p167n.B;
import p270w6.a;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public a f31118e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public volatile boolean f31119f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public e f31120g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public volatile byte[] f31121h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public volatile boolean f31122i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public HashSet f31123j0;
    public HashMap k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public BluetoothSppPeripheral f31124l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f31125m0;

    public c(Context context, g gVar, Y y6) {
        super(context, gVar, y6);
        this.f31121h0 = null;
        this.f31122i0 = false;
        this.f31125m0 = new b(this);
    }

    @Override // V6.a
    public final void F(int i3, boolean z10) {
        if (this.f5334h) {
            i3 = 4128;
        }
        if (this.f5328a) {
            F6.b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
        }
        if (i3 != 4128) {
            I(260);
        }
        if (z10) {
            o0();
        }
        a aVar = this.f31118e0;
        if (aVar != null) {
            aVar.l();
        }
        if (t().b(1)) {
            f0(true);
        }
        n(this.x);
        Y y6 = this.f5332f;
        if (y6 != null) {
            y6.onError(i3);
        }
        this.f5334h = true;
    }

    @Override // V6.a
    public final void J() {
        F6.b.j("onDestroy", this.f5329b);
        this.f31119f0 = false;
        a aVar = this.f31118e0;
        if (aVar != null) {
            aVar.i();
        }
        BluetoothSppPeripheral bluetoothSppPeripheral = this.f31124l0;
        if (bluetoothSppPeripheral != null) {
            bluetoothSppPeripheral.unregisterPeripheralCallback(this.f31125m0);
        }
    }

    @Override // X6.b
    public final boolean Q(f fVar) {
        if (this.f5328a) {
            F6.b.i("start le scan");
        }
        this.f31119f0 = true;
        a aVar = this.f31118e0;
        if (aVar == null) {
            if (this.f31120g0 == null) {
                this.f31120g0 = new e(this, 1);
            }
            this.f31118e0 = new a(this.c, fVar, this.f31120g0);
        } else {
            aVar.f328d = fVar;
        }
        return this.f31118e0.j();
    }

    @Override // X6.b
    public void T() {
        int i3 = u().f6724d;
        int iC = u().c();
        P6.a aVar = (P6.a) this.w.get(iC);
        this.x = aVar;
        if (aVar != null) {
            u().i(this.x, t().f6708i);
        }
        int i10 = iC + 1;
        if (i10 < i3) {
            this.f5347y = (P6.a) this.w.get(i10);
            this.f5348z = i10;
        } else {
            this.f5347y = null;
            this.f5348z = -1;
        }
    }

    @Override // X6.b
    public final void U() {
        n(this.x);
        R6.c cVar = new R6.c();
        cVar.f4510f = t().f6703d;
        cVar.a(t().f6688H);
        cVar.f4506a = this.c;
        cVar.f4522t = this.f5312I;
        cVar.f4509e = t().f6700T;
        cVar.f4503A = t().f6698R;
        cVar.f4517o = v();
        cVar.f4520r = t().c();
        cVar.f4521s = t().f();
        boolean zG = t().g();
        int i3 = t().f6706g;
        cVar.f4518p = zG;
        cVar.f4519q = i3;
        ArrayList arrayListB = R6.b.B(cVar.b());
        this.w = arrayListB;
        if (arrayListB == null || arrayListB.size() <= 0) {
            F6.b.j("pendingImageInputStreams == null || pendingImageInputStreams.size() <= 0", this.f5329b);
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
    }

    public final int W(String str, int i3) {
        int i10 = 0;
        while (!this.f5334h) {
            int i11 = 4112;
            if (P(str) != null) {
                K(256);
                this.f5307D = 0;
                this.k = false;
                BluetoothSppPeripheral bluetoothSppPeripheral = (BluetoothSppPeripheral) PeripheralManager.getInstance().registerPeripheral(this.c, 1, str, this.f31125m0);
                this.f31124l0 = bluetoothSppPeripheral;
                if (bluetoothSppPeripheral != null) {
                    F6.b.j("connecting to ".concat(p058e3.a.j(str)), this.f5328a);
                    if (this.f31124l0.startConnect(new SppTransportConnParams.Builder(str).uuid(t().a().f30620a.getUuid()).transport(t().a().f30621b).build()) != 0) {
                        this.f5307D = 264;
                        i11 = this.f5307D;
                    } else {
                        try {
                            synchronized (this.f5336l) {
                                try {
                                    if (!this.k && this.f5307D == 0) {
                                        F6.b.e("wait for connect for " + t().f6720y + " ms", this.f5328a);
                                        this.f5336l.wait(t().f6720y);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (InterruptedException e10) {
                            F6.b.k("Sleeping interrupted : " + e10.toString());
                            this.f5307D = 259;
                        }
                        if (this.f5307D == 0) {
                            if (!this.k) {
                                F6.b.k("wait connect callback timeout");
                                this.f5307D = 260;
                            } else if (this.f5337m != 515) {
                                F6.b.k("connect with some error, mConnectionState" + this.f5337m);
                                this.f5307D = 264;
                            }
                        }
                        if (this.f5307D == 0) {
                            F6.b.j("connected the device which going to upgrade", this.f5329b);
                        } else if (this.f5337m == 256) {
                            K(0);
                        }
                        i11 = this.f5307D;
                    }
                }
            }
            if (i11 == 0) {
                return 0;
            }
            if ((i11 & (-2049)) != 133) {
                int i12 = this.f5337m;
                if (i12 == 0 || i12 == 1280) {
                    F6.b.e("already disconnect", this.f5328a);
                } else {
                    BluetoothSppPeripheral bluetoothSppPeripheral2 = this.f31124l0;
                    if (bluetoothSppPeripheral2 != null) {
                        bluetoothSppPeripheral2.disconnect();
                    }
                    N();
                }
            } else {
                F6.b.l("connect fail with GATT_ERROR, do not need disconnect", this.f5328a);
            }
            K(1280);
            try {
                Thread.sleep(1600L);
            } catch (InterruptedException unused) {
            }
            i10++;
            if (i10 > i3) {
                return i11;
            }
        }
        return 4128;
    }

    public final void X(com.bumptech.glide.e eVar) {
        F6.b.j(eVar.toString(), this.f5329b);
        g0(eVar.d(), eVar.a());
    }

    public abstract void Y(AckPacket ackPacket);

    public abstract void Z(TransportLayerPacket transportLayerPacket);

    public final void a0(DfuException dfuException) {
        int errCode = dfuException.getErrCode();
        if (errCode == 4128) {
            F(errCode, true);
            return;
        }
        if (errCode == 4097) {
            F(errCode, false);
        } else if (errCode == 287) {
            F(errCode, false);
        } else {
            o0();
            E(errCode);
        }
    }

    public abstract void b0(boolean z10);

    public final boolean c0(P6.a aVar, int i3, int i10) {
        boolean z10 = this.f5328a;
        Locale locale = Locale.US;
        StringBuilder sbL = d.l(aVar.F(), i3, "nextBinSize=", ", mBytesSentBuffer=", ", bufferSize=");
        sbL.append(i10);
        F6.b.j(sbL.toString(), z10);
        return aVar.F() + i3 > i10;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a A[Catch: all -> 0x0050, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:22:0x003e, B:24:0x0042, B:26:0x0048, B:34:0x006a, B:31:0x0053, B:33:0x0066), top: B:52:0x003e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean d0(Command command, boolean z10) throws OtaException {
        boolean z11;
        if (this.f5334h && !z10) {
            throw new OtaException("user aborted", 4128);
        }
        this.f31121h0 = null;
        this.f5344t = true;
        boolean z12 = false;
        this.f5342r = false;
        BluetoothSppPeripheral bluetoothSppPeripheral = this.f31124l0;
        if (bluetoothSppPeripheral != null) {
            if (bluetoothSppPeripheral.sendVendorCommand(command).code == 0) {
                z11 = true;
            }
            if (z11) {
                F6.b.k("write spp data error");
                this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
            } else {
                if (command.getWriteType() == 1) {
                    return true;
                }
                synchronized (this.f5341q) {
                    try {
                        if (this.f5342r && this.f5337m == 515) {
                            this.f5341q.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                        }
                    } catch (InterruptedException e10) {
                        F6.b.k("mWriteLock Sleeping interrupted,e:" + e10);
                        if (this.f5307D == 0) {
                            this.f5307D = 259;
                        }
                    }
                }
                if (this.f5307D != 0) {
                    z12 = z11;
                } else {
                    if (!this.f5342r) {
                        F6.b.e("send command but no callback", this.f5328a);
                        this.f5307D = 261;
                    } else if (this.f5343s != 0) {
                        F6.b.k(String.format("write failed, mWriteRequestStatus=0x%02X", Integer.valueOf(this.f5343s)));
                        this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
                    }
                    z12 = z11;
                }
            }
            if (this.f5307D == 0) {
                return z12;
            }
            throw new OtaException("Error while send command", this.f5307D);
        }
        F6.b.k("mTransportLayer == null");
        z11 = false;
        if (z11) {
            F6.b.k("write spp data error");
            this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
        } else {
            if (command.getWriteType() == 1) {
                return true;
            }
            synchronized (this.f5341q) {
                if (this.f5342r) {
                    if (this.f5307D != 0) {
                        z12 = z11;
                    } else {
                        if (!this.f5342r) {
                            F6.b.e("send command but no callback", this.f5328a);
                            this.f5307D = 261;
                        } else if (this.f5343s != 0) {
                            F6.b.k(String.format("write failed, mWriteRequestStatus=0x%02X", Integer.valueOf(this.f5343s)));
                            this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
                        }
                        z12 = z11;
                    }
                } else if (this.f5307D != 0) {
                    z12 = z11;
                } else {
                    if (!this.f5342r) {
                        F6.b.e("send command but no callback", this.f5328a);
                        this.f5307D = 261;
                    } else if (this.f5343s != 0) {
                        F6.b.k(String.format("write failed, mWriteRequestStatus=0x%02X", Integer.valueOf(this.f5343s)));
                        this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
                    }
                    z12 = z11;
                }
            }
        }
        if (this.f5307D == 0) {
            return z12;
        }
        throw new OtaException("Error while send command", this.f5307D);
    }

    public final byte[] e0(int i3, int i10, byte[] bArr) {
        this.f5307D = 0;
        this.f5340p = null;
        this.f5339o = false;
        this.f31123j0.add(Integer.valueOf(i10));
        Command commandBuild = new Command.Builder().writeType(2).packet(i3, bArr).build();
        BluetoothSppPeripheral bluetoothSppPeripheral = this.f31124l0;
        if (bluetoothSppPeripheral == null || bluetoothSppPeripheral.sendVendorCommand(commandBuild).code != 0) {
            return null;
        }
        synchronized (this.f5338n) {
            try {
                if (this.f5307D == 0 && !this.f5339o && this.f5337m == 515) {
                    this.f5338n.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                }
            } catch (InterruptedException e10) {
                F6.b.l("sleeping interrupted:" + e10, this.f5328a);
                this.f5307D = 259;
            }
        }
        if (this.f5307D == 0 && !this.f5339o) {
            F6.b.e("read value but no callback", this.f5329b);
            this.f5307D = 261;
        }
        if (this.f5307D == 0) {
            return this.f5340p;
        }
        throw new OtaException("Error while send command", this.f5307D);
    }

    public final void f0(boolean z10) {
        int i3;
        if (this.f5329b) {
            F6.b.d("terminateConnection");
        }
        if (z10 && (i3 = this.f5337m) != 0 && i3 != 1280) {
            if (i3 == 0 || i3 == 1280) {
                F6.b.e("already disconnect", this.f5328a);
            } else {
                BluetoothSppPeripheral bluetoothSppPeripheral = this.f31124l0;
                if (bluetoothSppPeripheral != null) {
                    bluetoothSppPeripheral.disconnect();
                }
                N();
            }
        }
        BluetoothSppPeripheral bluetoothSppPeripheral2 = this.f31124l0;
        if (bluetoothSppPeripheral2 != null) {
            bluetoothSppPeripheral2.unregisterPeripheralCallback(this.f31125m0);
        }
        K(1280);
    }

    public final boolean g0(int i3, byte[] bArr) {
        return d0(new Command.Builder().writeType(2).packet(i3, bArr).build(), false);
    }

    public final byte[] h0(long j) throws OtaException {
        this.f5307D = 0;
        this.f31122i0 = true;
        try {
            synchronized (this.f5315L) {
                try {
                    if (this.f5307D == 0 && this.f31121h0 == null && this.f5337m == 515) {
                        this.f31122i0 = false;
                        this.f5315L.wait(j);
                    }
                    if (this.f5307D == 0 && !this.f31122i0) {
                        F6.b.l("wait notification timeout", this.f5329b);
                        this.f5307D = DfuException.ERROR_NOTIFICATION_NO_RESPONSE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            F6.b.k("readNotificationResponse interrupted, " + e10.toString());
            this.f5307D = 259;
        }
        if (this.f5307D == 0) {
            return this.f31121h0 == null ? new byte[0] : this.f31121h0;
        }
        throw new OtaException("Unable to receive notification", this.f5307D);
    }

    public final void i0(int i3) {
        synchronized (this.f5341q) {
            try {
                if (i3 == 0) {
                    this.f5344t = false;
                } else {
                    this.f5344t = false;
                }
                this.f5343s = i3;
                this.f5342r = true;
                this.f5341q.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j0(int i3) {
        if (this.f5319P == 0 && r()) {
            this.f5319P = 12;
            B.k(new StringBuilder("reset imageUpdateOffset to "), this.f5319P);
        }
        if (k0()) {
            return;
        }
        F6.b.j("reload image bin file", this.f5329b);
        U();
        i(this.f5319P, false);
    }

    public final boolean k0() {
        int i3 = this.f5319P;
        boolean z10 = i3 == -1 || i3 == u().f6723b;
        if (this.f5329b) {
            F6.b.i(String.format(Locale.US, "checkUpdateOffsetAlignment, imageUpdateOffset=0x%08X(%d), localOffset=%d", Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P), Integer.valueOf(u().f6723b)));
        }
        return z10;
    }

    public final void l0() {
        if (!this.f5313J) {
            I(UIMsg.MsgDefine.MSG_COMMON_ENGINE);
            return;
        }
        b0(true);
        if ((t().f6710m & 1) == 1) {
            t6.b bVar = t6.b.k;
            BluetoothDevice bluetoothDeviceF = bVar.f(this.f5309F);
            if (bluetoothDeviceF == null) {
                F6.b.k("device is null");
            } else {
                BluetoothA2dp bluetoothA2dp = bVar.f37738g;
                if (bluetoothA2dp == null) {
                    F6.b.k("A2DP not initialized");
                    bVar.e(2);
                } else {
                    F0.a.a0(bluetoothA2dp, bluetoothDeviceF);
                    F0.a.w(bVar.f37738g, bluetoothDeviceF);
                }
            }
            t6.b bVar2 = t6.b.k;
            BluetoothDevice bluetoothDeviceF2 = bVar2.f(this.f5309F);
            if (bluetoothDeviceF2 != null) {
                BluetoothHeadset bluetoothHeadset = bVar2.f37737f;
                if (bluetoothHeadset == null) {
                    F6.b.k("BluetoothHeadset service is not connected");
                    bVar2.e(1);
                } else {
                    F0.a.w(bluetoothHeadset, bluetoothDeviceF2);
                }
            }
        }
        I(258);
    }

    public final boolean m0() {
        if (this.f5334h) {
            F(4128, true);
            return false;
        }
        if (!e()) {
            return false;
        }
        I(521);
        if (this.f5328a) {
            F6.b.d(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)));
            F6.b.i(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
        }
        if (this.f5329b) {
            F6.b.i(u().toString());
        }
        return true;
    }

    public final byte[] n0() {
        return h0(t().f6697Q);
    }

    public abstract boolean o0();

    @Override // V6.a
    public boolean r() {
        return this instanceof p148l7.b;
    }

    @Override // X6.b, V6.a
    public final void y() {
        super.y();
        this.f31123j0 = new HashSet();
        this.k0 = new HashMap();
        if (this.f31120g0 == null) {
            this.f31120g0 = new e(this, 1);
        }
        this.f31118e0 = new a(this.c, null, this.f31120g0);
        this.f5333g = true;
        F6.b.j("initialize success", this.f5328a);
    }
}
