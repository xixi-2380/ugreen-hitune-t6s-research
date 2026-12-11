package com.realsil.sdk.core.bluetooth.connection;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.text.TextUtils;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import t6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BluetoothClient {
    public static final int STATE_BONDING = 5;
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_DISCONNECTED = 0;
    public static final int STATE_DISCONNECTING = 3;
    public static final int STATE_LISTEN = 4;
    public static final int STATE_NONE = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f25823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t6.d f25824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f25825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t6.a f25826i;
    public final e j;

    @p080g.a
    protected BluetoothAdapter mBluetoothAdapter;

    @p080g.a
    protected BluetoothManager mBluetoothManager;

    @p080g.a
    protected c mCallback;

    @p080g.a
    protected Context mContext;

    @p080g.a
    protected boolean DBG = false;

    @p080g.a
    protected boolean VDBG = false;

    @p080g.a
    protected boolean TVDBG = false;

    @p080g.a
    protected boolean DUMP_RX_DATA_ENABLED = false;

    @p080g.a
    protected String mDeviceAddress = "";

    @p080g.a
    protected int mBondState = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25819a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f25820b = new Object();
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25821d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25822e = 20;

    public BluetoothClient() {
        d dVar = new d();
        dVar.f25829a = 0;
        dVar.f25830b = 0;
        this.f25823f = dVar;
        this.f25825h = new Object();
        this.f25826i = new a(this);
        this.j = new b(this, 0);
    }

    public final void a() {
        int iD = t6.b.k.d(2, this.mDeviceAddress);
        if (2 == iD) {
            F6.b.i("A2DP already connected");
            return;
        }
        if (1 == iD) {
            synchronized (this.f25819a) {
                try {
                    F6.b.e("A2DP already connecting...", this.DBG);
                    this.f25819a.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                } catch (InterruptedException e10) {
                    F6.b.k(e10.getMessage());
                }
            }
            int iD2 = t6.b.k.d(2, this.mDeviceAddress);
            F6.b.j(String.format("a2dpState = 0x%02X", Integer.valueOf(iD2)), this.VDBG);
            if (2 == iD2) {
                return;
            } else {
                F6.b.d("A2DP back connect failed");
            }
        } else {
            F6.b.j(String.format("a2dpState = 0x%02X", Integer.valueOf(iD)), this.VDBG);
        }
        if (!t6.b.k.b(this.mDeviceAddress)) {
            F6.b.k("connect A2DP failed");
            return;
        }
        F6.b.j("wait create A2DP result", this.VDBG);
        synchronized (this.f25819a) {
            try {
                this.f25819a.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
            } catch (InterruptedException e11) {
                F6.b.k(e11.getMessage());
            }
        }
        int iD3 = t6.b.k.d(2, this.mDeviceAddress);
        F6.b.j(String.format("a2dpState = 0x%02X", Integer.valueOf(iD3)), this.VDBG);
        if (2 != iD3) {
            F6.b.l("A2DP connect failed", this.DBG);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public final void b() {
        boolean z10;
        t6.b bVar;
        BluetoothDevice bluetoothDeviceF;
        int iD;
        BluetoothHeadset bluetoothHeadset;
        int iD2 = t6.b.k.d(1, this.mDeviceAddress);
        boolean zO = false;
        if (2 != iD2) {
            if (1 == iD2) {
                F6.b.e("HFP already connecting..., wait create hfp result", this.DBG);
                synchronized (this.f25820b) {
                    try {
                        this.f25820b.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    } catch (InterruptedException e10) {
                        F6.b.k(e10.getMessage());
                    }
                }
                iD2 = t6.b.k.d(1, this.mDeviceAddress);
                F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), this.VDBG);
                if (2 != iD2) {
                    F6.b.d("hfp back connect failed");
                }
                if (z10) {
                    F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), this.VDBG);
                    bVar = t6.b.k;
                    bluetoothDeviceF = bVar.f(this.mDeviceAddress);
                    if (bluetoothDeviceF != null) {
                        bluetoothHeadset = bVar.f37737f;
                        if (bluetoothHeadset == null) {
                            F6.b.k("BluetoothHeadset service is not connected");
                            bVar.e(1);
                        } else {
                            zO = F0.a.o(bluetoothHeadset, bluetoothDeviceF);
                        }
                    }
                    if (!zO) {
                        F6.b.k("connect Hfp failed");
                        return;
                    }
                    F6.b.j("wait create hfp result", this.VDBG);
                    iD = t6.b.k.d(1, this.mDeviceAddress);
                    F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD)), this.VDBG);
                    if (2 != iD) {
                        F6.b.d("hfp connect failed");
                    }
                }
            }
            z10 = true;
            if (z10) {
                F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), this.VDBG);
                bVar = t6.b.k;
                bluetoothDeviceF = bVar.f(this.mDeviceAddress);
                if (bluetoothDeviceF != null) {
                    bluetoothHeadset = bVar.f37737f;
                    if (bluetoothHeadset == null) {
                        F6.b.k("BluetoothHeadset service is not connected");
                        bVar.e(1);
                    } else {
                        zO = F0.a.o(bluetoothHeadset, bluetoothDeviceF);
                    }
                }
                if (!zO) {
                    F6.b.k("connect Hfp failed");
                    return;
                }
                F6.b.j("wait create hfp result", this.VDBG);
                iD = t6.b.k.d(1, this.mDeviceAddress);
                F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD)), this.VDBG);
                if (2 != iD) {
                    F6.b.d("hfp connect failed");
                }
            }
        }
        F6.b.i("HFP already connected");
        z10 = false;
        if (z10) {
            F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), this.VDBG);
            bVar = t6.b.k;
            bluetoothDeviceF = bVar.f(this.mDeviceAddress);
            if (bluetoothDeviceF != null) {
                bluetoothHeadset = bVar.f37737f;
                if (bluetoothHeadset == null) {
                    F6.b.k("BluetoothHeadset service is not connected");
                    bVar.e(1);
                } else {
                    zO = F0.a.o(bluetoothHeadset, bluetoothDeviceF);
                }
            }
            if (!zO) {
                F6.b.k("connect Hfp failed");
                return;
            }
            F6.b.j("wait create hfp result", this.VDBG);
            iD = t6.b.k.d(1, this.mDeviceAddress);
            F6.b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD)), this.VDBG);
            if (2 != iD) {
                F6.b.d("hfp connect failed");
            }
        }
    }

    public void c() {
        this.DBG = p195p6.a.c;
        this.VDBG = p195p6.a.f37125d;
        this.TVDBG = false;
        p195p6.a.f37124b.getClass();
        this.DUMP_RX_DATA_ENABLED = false;
        this.mBluetoothAdapter = p195p6.a.t(this.mContext);
        this.c = 0;
        t6.d dVar = t6.d.f37742e;
        this.f25824g = dVar;
        if (dVar == null) {
            t6.d.b(this.mContext);
            this.f25824g = t6.d.f37742e;
        }
        t6.d dVar2 = this.f25824g;
        if (dVar2 != null) {
            dVar2.a(this.j);
        } else {
            F6.b.l("RtkBluetoothManager not initialized", this.DBG);
        }
        t6.b.k.a(this.f25826i);
    }

    public synchronized void destroy() {
        try {
            if (this.VDBG) {
                F6.b.i("destroy bluetooth client");
            }
            this.mCallback = null;
            t6.d dVar = this.f25824g;
            if (dVar != null) {
                e eVar = this.j;
                CopyOnWriteArrayList copyOnWriteArrayList = dVar.c;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(eVar);
                }
            }
            t6.b bVar = t6.b.k;
            t6.a aVar = this.f25826i;
            CopyOnWriteArrayList copyOnWriteArrayList2 = bVar.f37735d;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.remove(aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void dispatchDataReceived(byte[] bArr) {
        c cVar = this.mCallback;
        if (cVar != null) {
            cVar.onDataReceive(this, bArr);
        }
    }

    public int getBondState() {
        BluetoothDevice bluetoothDeviceA = a(this.mDeviceAddress);
        if (bluetoothDeviceA == null) {
            return 10;
        }
        return bluetoothDeviceA.getBondState();
    }

    public int getConnectionState() {
        return this.c;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDeviceAddress() {
        return this.mDeviceAddress;
    }

    public d getDeviceConfigInfo() {
        return this.f25823f;
    }

    public int getMtuSize() {
        return this.f25822e;
    }

    public boolean isConnected() {
        return false;
    }

    public boolean isDeviceChanged(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        String str = this.mDeviceAddress;
        if (str == null) {
            return true;
        }
        return !str.equals(bluetoothDevice.getAddress());
    }

    public synchronized void updateConnectionState(int i3) {
        updateConnectionState(i3, 0);
    }

    public boolean isConnected(String str) {
        String str2 = this.mDeviceAddress;
        if (str2 == null || !str2.equals(str)) {
            return false;
        }
        return isConnected();
    }

    public synchronized void updateConnectionState(int i3, int i10) {
        try {
            int i11 = this.c;
            if (i3 != i11) {
                F6.b.i(String.format(Locale.US, "connection sate changed: %02X -> %02X(%d)", Integer.valueOf(i11), Integer.valueOf(i3), Integer.valueOf(i10)));
            }
            this.c = i3;
            c cVar = this.mCallback;
            if (cVar != null) {
                cVar.onConnectionStateChanged(this, i3, i10);
            } else {
                F6.b.j("no channel callback", this.VDBG);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public boolean isConnected(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return isConnected(bluetoothDevice.getAddress());
    }

    public static boolean a(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && bluetoothDevice.getBondState() == 12;
    }

    public final boolean b(String str) {
        String str2 = this.mDeviceAddress;
        if (str2 == null) {
            return true;
        }
        return !str2.equals(str);
    }

    public final boolean a(BluetoothDevice bluetoothDevice, int i3) {
        updateConnectionState(5);
        F6.b.j("pending to create bond", this.DBG);
        boolean zT = p289y3.a.t(i3, bluetoothDevice);
        if (!zT) {
            if (this.DBG) {
                F6.b.d("createBond failed, maybe need to confirm pair dialog");
            }
            return zT;
        }
        try {
            synchronized (this.f25825h) {
                try {
                    if (!a(bluetoothDevice)) {
                        F6.b.j("wait bond result", this.VDBG);
                        this.f25825h.wait(30000L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zT;
        } catch (InterruptedException e10) {
            F6.b.k(e10.getMessage());
            return zT;
        }
    }

    public final BluetoothDevice a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            F6.b.l("mBluetoothAdapter == null", this.VDBG);
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return null;
        }
    }

    public void processBondStateChanged(BluetoothDevice bluetoothDevice, int i3) {
    }
}
