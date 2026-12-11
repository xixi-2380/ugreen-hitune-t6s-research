package com.realsil.sdk.bbpro.core.peripheral;

import F6.b;
import I5.g;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayer;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import t6.a;
import t6.d;
import t6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BluetoothPeripheral extends Peripheral {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BluetoothAdapter f25299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f25300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f25301i;
    public final Object j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f25302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f25303m;

    public BluetoothPeripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        super(context, str, peripheralParameters);
        this.f25300h = new Object();
        this.f25301i = new Object();
        this.j = new Object();
        this.k = false;
        a aVar = new a() { // from class: com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral.1
            @Override // t6.a
            public void onA2dpStateChanged(BluetoothDevice bluetoothDevice, int i3) {
                if (BluetoothPeripheral.this.isDeviceChanged(bluetoothDevice)) {
                    return;
                }
                if (i3 == 2) {
                    synchronized (BluetoothPeripheral.this.f25301i) {
                        BluetoothPeripheral.this.f25301i.notifyAll();
                    }
                } else if (i3 == 0) {
                    synchronized (BluetoothPeripheral.this.f25301i) {
                        BluetoothPeripheral.this.f25301i.notifyAll();
                    }
                }
            }

            @Override // t6.a
            public void onHfpConnectionStateChanged(BluetoothDevice bluetoothDevice, int i3) {
                if (BluetoothPeripheral.this.isDeviceChanged(bluetoothDevice)) {
                    if (Peripheral.VDBG) {
                        b.i("ignore inactive device's hfp conn state update");
                    }
                } else if (i3 == 2) {
                    BluetoothPeripheral.this.a(true);
                } else if (i3 == 0) {
                    BluetoothPeripheral.this.a(false);
                }
            }
        };
        this.f25302l = aVar;
        e eVar = new e() { // from class: com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral.2
            @Override // t6.e
            public void onBondStateChanged(BluetoothDevice bluetoothDevice, int i3) {
                if (BluetoothPeripheral.this.isActiveDevice(bluetoothDevice)) {
                    int iD = t6.b.k.d(2, BluetoothPeripheral.this.mDeviceAddress);
                    int bondState = bluetoothDevice.getBondState();
                    b.i(String.format(Locale.US, "a2dpState=0x%02X, bondState=%d", Integer.valueOf(iD), Integer.valueOf(bondState)));
                    BluetoothPeripheral.this.notifyBondStateChanged(bondState);
                    if (bondState == 12 && BluetoothPeripheral.this.k && iD != 2) {
                        b.d("auto connect a2dp when paired");
                        BluetoothPeripheral bluetoothPeripheral = BluetoothPeripheral.this;
                        bluetoothPeripheral.connectA2dp(bluetoothPeripheral.mDeviceAddress);
                    }
                }
            }
        };
        this.f25303m = eVar;
        this.f25299g = p195p6.a.t(this.mContext);
        if (t6.b.k == null) {
            t6.b.g(context);
        }
        t6.b bVar = t6.b.k;
        if (bVar != null) {
            bVar.a(aVar);
        }
        if (d.f37742e == null) {
            d.b(context);
        }
        d dVar = d.f37742e;
        if (dVar != null) {
            dVar.a(eVar);
        }
    }

    public void autoConnectA2dp() {
        String str = this.mDeviceAddress;
        if (str == null) {
            b.k("device is null, ignore connect request");
            return;
        }
        int iD = t6.b.k.d(2, str);
        int bondState = a(this.mDeviceAddress).getBondState();
        b.j(String.format(Locale.US, "a2dpState=0x%02X, bondState=%d", Integer.valueOf(iD), Integer.valueOf(bondState)), Peripheral.DBG);
        if (iD == 0) {
            if (bondState == 12) {
                b.j("wait to connect a2dp", Peripheral.DBG);
                connectA2dp(this.mDeviceAddress);
            } else {
                b.e("wait paired and then to connect a2dp", Peripheral.DBG);
                this.k = true;
            }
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
    public void b() {
        boolean z10;
        t6.b bVar;
        BluetoothDevice bluetoothDeviceF;
        int iD;
        BluetoothHeadset bluetoothHeadset;
        int iD2 = t6.b.k.d(1, this.mDeviceAddress);
        boolean zO = false;
        if (2 != iD2) {
            if (1 == iD2) {
                b.e("HFP already connecting..., wait create hfp result", Peripheral.DBG);
                synchronized (this.j) {
                    try {
                        this.j.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    } catch (InterruptedException e10) {
                        b.k(e10.getMessage());
                    }
                }
                iD2 = t6.b.k.d(1, this.mDeviceAddress);
                b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), Peripheral.VDBG);
                if (2 != iD2) {
                    b.d("hfp back connect failed");
                }
                if (z10) {
                    b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), Peripheral.VDBG);
                    bVar = t6.b.k;
                    bluetoothDeviceF = bVar.f(this.mDeviceAddress);
                    if (bluetoothDeviceF != null) {
                        bluetoothHeadset = bVar.f37737f;
                        if (bluetoothHeadset == null) {
                            b.k("BluetoothHeadset service is not connected");
                            bVar.e(1);
                        } else {
                            zO = F0.a.o(bluetoothHeadset, bluetoothDeviceF);
                        }
                    }
                    if (!zO) {
                        b.k("connect Hfp failed");
                        return;
                    }
                    b.j("wait create hfp result", Peripheral.VDBG);
                    iD = t6.b.k.d(1, this.mDeviceAddress);
                    b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD)), Peripheral.VDBG);
                    if (2 != iD) {
                        b.d("hfp connect failed");
                    }
                }
            }
            z10 = true;
            if (z10) {
                b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), Peripheral.VDBG);
                bVar = t6.b.k;
                bluetoothDeviceF = bVar.f(this.mDeviceAddress);
                if (bluetoothDeviceF != null) {
                    bluetoothHeadset = bVar.f37737f;
                    if (bluetoothHeadset == null) {
                        b.k("BluetoothHeadset service is not connected");
                        bVar.e(1);
                    } else {
                        zO = F0.a.o(bluetoothHeadset, bluetoothDeviceF);
                    }
                }
                if (!zO) {
                    b.k("connect Hfp failed");
                    return;
                }
                b.j("wait create hfp result", Peripheral.VDBG);
                iD = t6.b.k.d(1, this.mDeviceAddress);
                b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD)), Peripheral.VDBG);
                if (2 != iD) {
                    b.d("hfp connect failed");
                }
            }
        }
        b.i("HFP already connected");
        z10 = false;
        if (z10) {
            b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD2)), Peripheral.VDBG);
            bVar = t6.b.k;
            bluetoothDeviceF = bVar.f(this.mDeviceAddress);
            if (bluetoothDeviceF != null) {
                bluetoothHeadset = bVar.f37737f;
                if (bluetoothHeadset == null) {
                    b.k("BluetoothHeadset service is not connected");
                    bVar.e(1);
                } else {
                    zO = F0.a.o(bluetoothHeadset, bluetoothDeviceF);
                }
            }
            if (!zO) {
                b.k("connect Hfp failed");
                return;
            }
            b.j("wait create hfp result", Peripheral.VDBG);
            iD = t6.b.k.d(1, this.mDeviceAddress);
            b.j(String.format("hfpState = 0x%02X", Integer.valueOf(iD)), Peripheral.VDBG);
            if (2 != iD) {
                b.d("hfp connect failed");
            }
        }
    }

    public final /* synthetic */ void c(BluetoothDevice bluetoothDevice) {
        if (!b(bluetoothDevice)) {
            b.j("device not bonded", Peripheral.DBG);
            return;
        }
        b.i("connect necessary profiles");
        a();
        b();
    }

    public void connectA2dp(String str) {
        this.k = false;
        if (str == null) {
            return;
        }
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new g(str, 1), 1000L);
        } catch (Exception e10) {
            b.k(e10.toString());
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void destroy() {
        super.destroy();
        t6.b bVar = t6.b.k;
        if (bVar != null) {
            a aVar = this.f25302l;
            CopyOnWriteArrayList copyOnWriteArrayList = bVar.f37735d;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(aVar);
            }
        }
        d dVar = d.f37742e;
        if (dVar != null) {
            e eVar = this.f25303m;
            CopyOnWriteArrayList copyOnWriteArrayList2 = dVar.c;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.remove(eVar);
            }
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public BeeError disconnect() {
        if (this.f25323b == 0) {
            b.d("connection has already disconnected");
            updateConnectionState(this.f25323b);
        } else {
            TransportLayer transportLayer = this.mTransportLayer;
            if (transportLayer == null) {
                b.d("SppTransportLayer has already been released");
            } else if (transportLayer.getConnectionState() == 2 || this.mTransportLayer.getConnectionState() == 1) {
                updateConnectionState(3);
                this.mTransportLayer.disconnect();
            } else if (this.mTransportLayer.getConnectionState() == 3) {
                updateConnectionState(3);
            }
        }
        return new BeeError(0);
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int getConnectState() {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return 0;
        }
        return transportLayer.getConnectionState();
    }

    public boolean isActiveDevice(BluetoothDevice bluetoothDevice) {
        String str;
        if (bluetoothDevice == null || (str = this.mDeviceAddress) == null) {
            return false;
        }
        return str.equals(bluetoothDevice.getAddress());
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public boolean isConnected() {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return false;
        }
        return transportLayer.isConnected();
    }

    public boolean isDeviceChanged(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        String str = this.mDeviceAddress;
        if (str != null) {
            return !str.equals(bluetoothDevice.getAddress());
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public boolean isDisConnected() {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return true;
        }
        return transportLayer.isDisConnected();
    }

    public void notifyBondStateChanged(int i3) {
        if (i3 == 12) {
            synchronized (this.f25300h) {
                this.f25300h.notifyAll();
            }
        } else if (i3 == 10) {
            synchronized (this.f25300h) {
                try {
                    if (this.f25323b == 1) {
                        this.f25300h.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public BeeError sendVendorCommand(Command command) {
        if (isDisConnected()) {
            return new BeeError(32);
        }
        return this.mTransportLayer.sendCommand(command) ? new BeeError(0) : new BeeError(1, "send Cmd failed");
    }

    public void a() {
        int iD = t6.b.k.d(2, this.mDeviceAddress);
        if (2 == iD) {
            b.i("A2DP already connected");
            return;
        }
        if (1 == iD) {
            b.e("A2DP already connecting..., wait create A2DP result", Peripheral.DBG);
            synchronized (this.f25301i) {
                try {
                    this.f25301i.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                } catch (InterruptedException e10) {
                    b.k(e10.getMessage());
                }
            }
            int iD2 = t6.b.k.d(2, this.mDeviceAddress);
            if (2 == iD2) {
                b.e("A2DP Connected", Peripheral.VDBG);
                return;
            } else {
                b.j(String.format("a2dpState = 0x%02X", Integer.valueOf(iD2)), Peripheral.DBG);
            }
        } else {
            b.j(String.format("a2dpState = 0x%02X", Integer.valueOf(iD)), Peripheral.VDBG);
        }
        if (!t6.b.k.b(this.mDeviceAddress)) {
            b.k("connect A2DP failed");
            return;
        }
        b.j("wait create A2DP result", Peripheral.VDBG);
        synchronized (this.f25301i) {
            try {
                this.f25301i.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
            } catch (InterruptedException e11) {
                b.k(e11.getMessage());
            }
        }
        int iD3 = t6.b.k.d(2, this.mDeviceAddress);
        b.j(String.format("a2dpState = 0x%02X", Integer.valueOf(iD3)), Peripheral.VDBG);
        if (2 != iD3) {
            b.l("A2DP connect failed", Peripheral.DBG);
        }
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && bluetoothDevice.getBondState() == 12;
    }

    public static void b(String str) {
        b.j("connect a2dp", Peripheral.VDBG);
        boolean zB = t6.b.k.b(str);
        b.e("connectA2dpSource:" + zB, Peripheral.DBG);
    }

    public BluetoothDevice a(String str) {
        if (TextUtils.isEmpty(str)) {
            b.k("address can not null or empty");
            return null;
        }
        BluetoothAdapter bluetoothAdapter = this.f25299g;
        if (bluetoothAdapter == null) {
            b.k("mBluetoothAdapter == null");
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            b.k(e10.toString());
            return null;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void a(int i3) {
        if (i3 == 0) {
            this.k = false;
        }
        super.a(i3);
    }

    public boolean a(BluetoothDevice bluetoothDevice, int i3) {
        if (!p289y3.a.t(i3, bluetoothDevice) && Peripheral.VDBG) {
            b.d("createBond failed, maybe need to confirm pair dialog");
        }
        try {
            synchronized (this.f25300h) {
                try {
                    if (!b(bluetoothDevice)) {
                        b.j("wait bond result", Peripheral.VDBG);
                        this.f25300h.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                    } else {
                        b.j("device bond success", Peripheral.VDBG);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (InterruptedException e10) {
            b.k(e10.getMessage());
            return true;
        }
    }

    public void a(BluetoothDevice bluetoothDevice) {
        a(new com.jieli.jl_bt_ota.impl.e(7, this, bluetoothDevice));
    }

    public final void a(boolean z10) {
        synchronized (this.j) {
            this.j.notifyAll();
        }
        synchronized (this.f25324d) {
            try {
                List list = this.f25325e;
                if (list != null && !list.isEmpty()) {
                    Iterator it = this.f25325e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onHfpConnectionStateChanged(this, z10);
                    }
                } else {
                    b.j("no callback registered", Peripheral.VDBG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
