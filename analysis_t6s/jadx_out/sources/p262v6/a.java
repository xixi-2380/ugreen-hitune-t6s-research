package p262v6;

import F6.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothSocket;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.startburst.sdk.req.WsAsrReq;
import com.ugreen.qrcode.decoding.g;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends BluetoothClient {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final UUID f37939G = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public UUID f37940A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p303z6.a f37941B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public g f37942C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f37943D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Object f37944E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public volatile Boolean f37945F;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f37946y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f37947z;

    public a(b bVar) {
        UUID uuid = f37939G;
        this.x = false;
        this.f37940A = uuid;
        this.f37943D = -1;
        this.f37944E = new Object();
        this.f37945F = Boolean.FALSE;
        this.f37940A = uuid;
        this.mCallback = bVar;
        b.j("initialize...", this.DBG);
        c();
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            b.d("bluetoothAdapter not initialized ");
            this.f37947z = false;
        } else if (bluetoothAdapter.isEnabled()) {
            this.f37947z = true;
        } else {
            b.d("bluetooth is disabled");
            this.f37947z = false;
        }
    }

    public static void p(a aVar) {
        b.j("connectionLost", aVar.DBG);
        aVar.updateConnectionState(0);
        synchronized (aVar.f37944E) {
            aVar.f37945F = Boolean.FALSE;
        }
        synchronized (aVar) {
            aVar.u();
        }
    }

    public static void s(a aVar) {
        Boolean bool;
        if (aVar.x) {
            aVar.x = false;
            int i3 = aVar.c;
            if (i3 != 1) {
                b.j(String.format("mConnState=0x%04X", Integer.valueOf(i3)), aVar.VDBG);
            } else {
                int bondState = aVar.getBondState();
                b.j(String.format("bondState=0x%02X", Integer.valueOf(bondState)), aVar.VDBG);
                if (bondState == 12) {
                    int iD = t6.b.k.d(1, aVar.mDeviceAddress);
                    b.j(String.format("hfpState=0x%02X", Integer.valueOf(iD)), aVar.VDBG);
                    if (iD == 2) {
                        aVar.x = false;
                        synchronized (aVar.f37944E) {
                            bool = Boolean.FALSE;
                            aVar.f37945F = bool;
                        }
                        aVar.c = 0;
                        b.j("processAbnormalDisconnection ..", aVar.VDBG);
                        if (aVar.e(aVar.f37946y)) {
                            return;
                        }
                        b.j("processAbnormalDisconnection failed", aVar.DBG);
                        aVar.updateConnectionState(0);
                        synchronized (aVar.f37944E) {
                            aVar.f37945F = bool;
                        }
                        synchronized (aVar) {
                            aVar.u();
                        }
                        return;
                    }
                }
            }
        }
        b.j("connectionFailed", aVar.DBG);
        aVar.updateConnectionState(0);
        synchronized (aVar.f37944E) {
            aVar.f37945F = Boolean.FALSE;
        }
        synchronized (aVar) {
            aVar.u();
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public final synchronized void destroy() {
        super.destroy();
        v();
    }

    public final synchronized void disconnect() {
        try {
            synchronized (this) {
                this.f25821d = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        if (this.c == 2) {
            updateConnectionState(3);
        }
        p303z6.a aVar = this.f37941B;
        if (aVar != null) {
            aVar.b();
            this.f37941B.interrupt();
            this.f37941B = null;
        }
        g gVar = this.f37942C;
        if (gVar != null) {
            gVar.a();
            this.f37942C.interrupt();
            this.f37942C = null;
        }
        synchronized (this.f37944E) {
            this.f37945F = Boolean.FALSE;
        }
    }

    public final boolean e(c cVar) {
        synchronized (this.f37944E) {
            try {
                if (this.f37945F.booleanValue()) {
                    b.k("device is busy");
                    return false;
                }
                this.f37945F = Boolean.TRUE;
                if (!this.f37947z) {
                    b.j("initialize...", this.DBG);
                    c();
                    BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
                    if (bluetoothAdapter == null) {
                        b.d("bluetoothAdapter not initialized ");
                        this.f37947z = false;
                    } else if (bluetoothAdapter.isEnabled()) {
                        this.f37947z = true;
                    } else {
                        b.d("bluetooth is disabled");
                        this.f37947z = false;
                    }
                }
                b.j("createNewConnection:" + cVar.toString(), this.DBG);
                this.f37946y = cVar;
                String str = cVar.f37949a;
                this.mDeviceAddress = str;
                this.f37940A = cVar.c;
                BluetoothSocket bluetoothSocket = cVar.f37950b;
                if (bluetoothSocket != null) {
                    i(bluetoothSocket, str);
                    return true;
                }
                j();
                p303z6.a aVar = new p303z6.a(this, this.mDeviceAddress);
                this.f37941B = aVar;
                aVar.start();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean h(c cVar) {
        String str = cVar.f37949a;
        String str2 = this.mDeviceAddress;
        if (str2 != null) {
            if (str2.equals(str)) {
                int i3 = this.c;
                if (i3 == 2) {
                    b.j("device already connected", this.DBG);
                    updateConnectionState(2);
                    return true;
                }
                if (i3 == 1) {
                    b.j("device is already at connecting state", this.DBG);
                    updateConnectionState(1);
                    return true;
                }
            } else {
                int i10 = this.c;
                if (i10 == 2) {
                    b.j("other device already connected", this.DBG);
                    j();
                    return false;
                }
                if (i10 == 1) {
                    b.j("other device is at connecting state", this.DBG);
                    j();
                    return false;
                }
            }
        }
        this.x = true;
        return e(cVar);
    }

    public final synchronized void i(BluetoothSocket bluetoothSocket, String str) {
        b.e("spp connected: " + str, this.DBG);
        this.mDeviceAddress = str;
        j();
        g gVar = new g(this, bluetoothSocket);
        this.f37942C = gVar;
        gVar.start();
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public final boolean isConnected() {
        return this.c == 2;
    }

    public final void j() {
        b.j("cancelPreviousConnection", this.VDBG);
        p303z6.a aVar = this.f37941B;
        if (aVar != null) {
            aVar.b();
            this.f37941B.interrupt();
            this.f37941B = null;
        }
        g gVar = this.f37942C;
        if (gVar != null) {
            gVar.a();
            this.f37942C.interrupt();
            this.f37942C = null;
        }
    }

    public final synchronized void u() {
        try {
            b.j("start secure: true", this.DBG);
            p303z6.a aVar = this.f37941B;
            if (aVar != null) {
                aVar.b();
                this.f37941B.interrupt();
                this.f37941B = null;
            }
            g gVar = this.f37942C;
            if (gVar != null) {
                gVar.a();
                this.f37942C.interrupt();
                this.f37942C = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void v() {
        b.j(WsAsrReq.TYPE_STOP, this.VDBG);
        disconnect();
    }

    public final boolean w(byte[] bArr, boolean z10) {
        synchronized (this) {
            try {
                if (this.c != 2) {
                    b.e("not connected", this.DBG);
                    return false;
                }
                g gVar = this.f37942C;
                if (gVar == null) {
                    b.d("ConnectedThread not created");
                    return false;
                }
                if (((BufferedOutputStream) gVar.f29415d) == null) {
                    return false;
                }
                try {
                    a aVar = (a) gVar.f29416e;
                    if (aVar.VDBG) {
                        Locale locale = Locale.US;
                        b.i("<< " + p058e3.a.j(aVar.mDeviceAddress) + ": (" + bArr.length + ") " + com.th3rdwave.safeareacontext.g.d(bArr));
                    }
                    ((BufferedOutputStream) gVar.f29415d).write(bArr);
                    if (z10) {
                        ((BufferedOutputStream) gVar.f29415d).flush();
                    }
                    return true;
                } catch (IOException e10) {
                    b.k("Exception during write： " + e10);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
