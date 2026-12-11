package p173n7;

import F6.b;
import Y6.h;
import Z6.g;
import Z6.k;
import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.realsil.sdk.core.usb.GlobalUsbGatt;
import com.realsil.sdk.core.usb.UsbGatt;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import p058e3.a;
import p107i.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public GlobalUsbGatt f36115a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public UsbGatt f36116b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public volatile boolean f36117c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Handler f36118d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final G f36119e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final UUID f36120f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f36121g0;

    public c(Context context, g gVar, Y y6) {
        super(context, gVar, y6);
        W();
        try {
            t().f6685E.f3895f.getUuid();
            this.f36120f0 = t().f6685E.f3896g.getUuid();
        } catch (Exception e10) {
            b.k(e10.toString());
        }
        this.f5333g = true;
        this.f36117c0 = false;
        this.f36118d0 = new Handler(Looper.getMainLooper());
        this.f36119e0 = new G(this, 3);
        UUID uuid = h.f6342a;
        this.f36120f0 = h.c;
        this.f36121g0 = new b();
    }

    @Override // V6.a
    public final void F(int i3, boolean z10) {
        if (this.f5334h) {
            i3 = 4128;
        }
        if (i3 != 4128) {
            I(260);
        }
        b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
        if (z10) {
            P();
        }
        n(this.x);
        if (t().b(1)) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
            b.d(String.format("terminateConnection, error = 0x%04X", Integer.valueOf(i3)));
            UsbGatt usbGatt = this.f36116b0;
            if (usbGatt != null) {
                V(usbGatt);
                t().getClass();
                T(this.f36116b0);
            }
        }
        Y y6 = this.f5332f;
        if (y6 != null) {
            y6.onError(i3);
        }
        this.f5334h = true;
    }

    public final void P() {
        try {
            b.e("<< OPCODE_DFU_RESET_SYSTEM (0x05)", this.f5328a);
            S(new byte[]{5}, true);
        } catch (DfuException e10) {
            b.d(String.format("Send OPCODE_DFU_RESET_SYSTEM failed, ignore it, errorcode= 0x%04X", Integer.valueOf(e10.getErrCode())));
            this.f5307D = 0;
        }
    }

    public final boolean Q() throws OtaException {
        if (this.f5334h) {
            F(4128, true);
            return false;
        }
        if (!e()) {
            return false;
        }
        I(521);
        b.d(String.format("mOtaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)));
        if (this.f5328a) {
            b.i(u().toString());
        }
        R(this.f36116b0);
        if (v().f6776f <= 3) {
            if (this.f5312I == 16 && t().f6681A) {
                try {
                    Thread.sleep(((long) t().f6682B) * 1000);
                } catch (InterruptedException unused) {
                }
            }
            b.k("no mControlPointCharacteristic found");
            this.f5318O = 0;
            b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5328a);
            if (this.f5318O == 1) {
                b.d("<<  OPCODE_DFU_REPORT_CURRENT_BUFFER_SIZE(0x0A)");
                S(new byte[]{10}, false);
                b.e("... Reading OPCODE_DFU_REPORT_CURRENT_BUFFER_SIZE notification", this.f5328a);
                a0();
                throw null;
            }
        } else {
            b.d("isBufferCheckEnabled=" + v().k);
            if (v().k) {
                b.k("no mControlPointCharacteristic found");
                this.f5318O = 0;
            } else {
                this.f5318O = 0;
            }
            b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5328a);
        }
        u().o();
        int i3 = u().f6729i;
        b.e("<< OPCODE_DFU_REPORT_TARGET_IMAGE_INFO(0x06)", this.f5328a);
        S(new byte[]{6, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255)}, false);
        b.e("... Reading OPCODE_DFU_REPORT_TARGET_IMAGE_INFO(0x06) notification", this.f5329b);
        a0();
        b.k(String.format("0x%02X, Get target image info failed", Integer.valueOf(DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED)));
        throw new OtaException("Get target image info failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
    }

    public final void R(UsbGatt usbGatt) {
        this.f5307D = 0;
        b.e("requestMtu: 256", this.f5328a);
        if (!usbGatt.requestMtu(256)) {
            b.k("requestMtu failed");
            return;
        }
        try {
            synchronized (this.f5315L) {
                try {
                    if (this.f5307D == 0) {
                        if (this.f5329b) {
                            b.i("wait mtu request callback for 15000ms");
                        }
                        this.f5315L.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            b.k("requestMtu: Sleeping interrupted, e = " + e10);
        }
        if (this.f5307D == 0) {
            b.e("requestMtu No CallBack", this.f5328a);
        }
    }

    public final boolean S(byte[] bArr, boolean z10) throws OtaException {
        UsbGatt usbGatt = this.f36116b0;
        int length = bArr.length;
        if (!z10 && this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        if (length < 0) {
            b.k("value == null || size < 0");
            return false;
        }
        this.f5344t = true;
        int i3 = 0;
        while (this.f5344t) {
            this.f5342r = false;
            if (i3 > 0) {
                b.e("re-send command just wait a while", this.f5328a);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (!z10 && this.f5334h) {
                    throw new OtaException("user aborted", 4128);
                }
            }
            if (usbGatt == null) {
                b.k("gatt == null");
            } else {
                b.k("characteristic == null");
            }
            b.k("writePacket failed");
            this.f5307D = DfuException.ERROR_WRITE_CHARAC_ERROR;
            if (this.f5307D != 0 || i3 <= 3) {
                i3++;
            } else {
                b.k("send command reach max try time");
                this.f5307D = DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES;
            }
            if (this.f5307D != 0) {
                throw new OtaException("Error while send command", this.f5307D);
            }
        }
        return false;
    }

    public final void T(UsbGatt usbGatt) {
        if (usbGatt != null) {
            UsbDevice device = usbGatt.getDevice();
            b.e("close gatt connection: " + device.getDeviceName(), this.f5328a);
            GlobalUsbGatt globalUsbGatt = this.f36115a0;
            if (globalUsbGatt != null) {
                globalUsbGatt.closeGatt(device.getDeviceName());
            } else {
                usbGatt.close();
            }
        }
        K(1280);
    }

    public final int U(String str) {
        UsbDevice usbDevice;
        K(256);
        this.f5307D = 0;
        this.k = false;
        b.e("Connecting to device...".concat(a.j(str)), this.f5328a);
        UsbGatt bluetoothGatt = null;
        if (TextUtils.isEmpty(str)) {
            usbDevice = null;
        } else {
            UsbManager usbManager = this.f36114Z;
            if (usbManager == null) {
                b.k("mUsbManager == null");
            } else {
                HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
                if (deviceList == null || deviceList.isEmpty()) {
                    b.d("no usb device exist");
                } else {
                    usbDevice = deviceList.get(str);
                }
            }
            usbDevice = null;
        }
        if (usbDevice == null) {
            b.k("device is null");
            this.f36116b0 = null;
            return 256;
        }
        this.f36115a0.unRegisterCallback(str, this.f36121g0);
        if (this.f36115a0.connect(usbDevice, this.c, this.f36121g0)) {
            bluetoothGatt = this.f36115a0.getBluetoothGatt(str);
            this.f36116b0 = bluetoothGatt;
            try {
                synchronized (this.f5336l) {
                    try {
                        if (!this.k && this.f5307D == 0) {
                            b.e("wait for connect gatt for " + t().f6720y + " ms", this.f5328a);
                            this.f5336l.wait(t().f6720y);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (InterruptedException e10) {
                b.k("Sleeping interrupted : " + e10.toString());
                this.f5307D = 259;
            }
        } else {
            this.f5307D = 256;
        }
        if (this.f5307D == 0) {
            if (!this.k) {
                b.k("wait connect callback timeout");
                this.f5307D = 260;
            } else if (bluetoothGatt == null || this.f5337m != 515) {
                b.k("connect with some error, ConnectionState=" + this.f5337m);
                this.f5307D = 264;
            }
        }
        if (this.f5307D == 0) {
            b.j("connected the device which going to upgrade", this.f5328a);
        }
        return this.f5307D;
    }

    public final void V(UsbGatt usbGatt) {
        int i3 = this.f5337m;
        if (i3 == 0 || i3 == 1280) {
            b.e("already disconnect", this.f5328a);
            return;
        }
        if (usbGatt == null) {
            b.e("gatt == null", this.f5328a);
            K(0);
        } else {
            K(1024);
            usbGatt.disconnect();
            N();
        }
    }

    public final void W() {
        super.y();
        this.f36115a0 = GlobalUsbGatt.getInstance();
    }

    public final void X() {
        if (this.f36116b0 == null) {
            b.k("mUsbGatt == null");
            this.f5307D = 258;
            D();
        } else {
            if (this.f5334h) {
                b.k("task already aborted, ignore");
                return;
            }
            b.e("Attempting to start service discovery...", this.f5329b);
            if (this.f36116b0.discoverServices()) {
                return;
            }
            b.l("discoverServices failed", this.f5328a);
            this.f5307D = 258;
            D();
        }
    }

    public final boolean Y() throws OtaException, LoadFileException {
        int iU;
        String str = this.f5309F;
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(516);
        int i3 = t().x;
        int i10 = 0;
        do {
            if (this.f5334h) {
                iU = 4128;
                break;
            }
            iU = U(str);
            if (iU == 0) {
                iU = 0;
                break;
            }
            if ((iU & (-2049)) != 133) {
                V(this.f36116b0);
            } else {
                b.k("connect fail with GATT_ERROR, do not need disconnect");
            }
            T(this.f36116b0);
            try {
                Thread.sleep(1600L);
            } catch (InterruptedException unused) {
            }
            i10++;
            b.e("tryConnectTime=" + i10, this.f5328a);
        } while (i10 <= i3);
        if (iU != 0) {
            if (iU == 4128) {
                throw new OtaException("aborted, connectRemoteDevice failed", iU);
            }
            throw new OtaException("connectRemoteDevice failed", iU);
        }
        b.k("not found DFU_CONTROL_POINT_UUID : " + this.f36120f0.toString());
        if (this.f5335i) {
            O();
        } else {
            this.f5335i = false;
            I(517);
            try {
                Thread.sleep(1500L);
            } catch (InterruptedException unused2) {
            }
            this.f5316M = new k(this.f5330d);
            if (v().f6776f != 5 && v().f6776f != 9 && v().f6776f != 4 && v().f6776f != 6 && v().f6776f != 7 && v().f6776f != 8 && v().f6776f != 11 && v().f6776f != 17 && v().f6776f != 19) {
                int i11 = v().f6776f;
            }
            if (v().f6777g != 0) {
                v().x(null);
                b.e("no ImageVersionCharacteristics to read", this.f5328a);
            }
            if (this.f5328a) {
                b.d(v().toString());
            }
            n(this.x);
            R6.c cVar = new R6.c();
            cVar.f4510f = t().f6703d;
            cVar.a(t().f6688H);
            cVar.f4506a = this.c;
            cVar.f4509e = t().f6700T;
            cVar.f4503A = t().f6698R;
            cVar.f4517o = v();
            cVar.f4520r = t().c();
            cVar.f4521s = t().f();
            boolean zG = t().g();
            int i12 = t().f6706g;
            cVar.f4518p = zG;
            cVar.f4519q = i12;
            ArrayList arrayListB = R6.b.B(cVar.b());
            this.w = arrayListB;
            if (arrayListB == null || arrayListB.size() <= 0) {
                b.k("pendingImageInputStreams == null || pendingImageInputStreams.size() <= 0");
                throw new LoadFileException("no available file to update", LoadFileException.ERROR_NO_AVAILABLE_FILE_TO_UPDATE);
            }
            if (u().f6727g == 0) {
                int[] iArr = new int[this.w.size()];
            }
            u().n(this.w);
            b.i(u().toString());
            O();
            this.f5335i = true;
            b.d("Ota Environment prepared.");
        }
        if (this.x != null) {
            return true;
        }
        E(4097);
        return false;
    }

    public final void Z() {
        I(514);
        this.f5309F = this.f5310G;
        this.j = this.f5312I != 0;
        if (this.f5334h) {
            F(4128, true);
            return;
        }
        try {
            if (Y()) {
                Q();
            }
        } catch (DfuException e10) {
            b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
            int errCode = e10.getErrCode();
            if (errCode == 4128) {
                F(errCode, true);
            } else if (errCode == 4097 || errCode == 265) {
                F(errCode, false);
            } else {
                P();
                F(errCode, false);
            }
        }
    }

    public final byte[] a0() throws OtaException {
        long j = t().f6697Q;
        this.f5307D = 0;
        this.f36117c0 = true;
        try {
            synchronized (this.f5315L) {
                try {
                    if (this.f5307D == 0 && this.f5337m == 515) {
                        this.f36117c0 = false;
                        b.j("wait for notification, wait for " + j + "ms", false);
                        this.f5315L.wait(j);
                    }
                    if (this.f5307D == 0 && !this.f36117c0) {
                        b.k("wait for notification, but not come");
                        this.f5307D = DfuException.ERROR_NOTIFICATION_NO_RESPONSE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            b.k("readNotificationResponse interrupted, " + e10.toString());
            this.f5307D = 259;
        }
        if (this.f5307D == 0) {
            return null;
        }
        throw new OtaException("Unable to receive notification", this.f5307D);
    }

    @Override // V6.a
    public final void g() {
        Handler handler = this.f36118d0;
        if (handler != null) {
            handler.removeCallbacks(this.f36119e0);
        }
        super.g();
    }

    @Override // V6.a
    public final void q() {
        try {
            int iZ = z();
            if (iZ != 0) {
                E(iZ);
                return;
            }
            Z();
            n(this.x);
            b.e("GattDfuTaskX0000 stopped", this.f5328a);
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            b.k(e10.toString());
            E(0);
        }
    }
}
