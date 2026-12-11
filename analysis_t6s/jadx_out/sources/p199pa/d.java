package p199pa;

import Ba.m;
import C4.i;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.bumptech.glide.e;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import com.jieli.jl_rcsp.impl.RcspAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import p085g5.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile d f37154i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothManager f37156b;
    public final RcspAuth c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0.d f37157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f37158e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f37159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f37160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f37161h;

    public d() {
        new ArrayList();
        this.f37160g = new HashMap();
        this.f37161h = new Handler(Looper.getMainLooper(), new i(this, 10));
        b bVar = new b(this);
        c cVar = new c(this);
        BluetoothOption useMultiDevice = BluetoothOption.createDefaultOption().setPriority(0).setScanFilterData("").setBleScanMode(2).setAutoConnectBle(false).setNotAssociatedEDR(true).setBleScanStrategy(3).setNeedChangeBleMtu(true).setMtu(509).setUseMultiDevice(false);
        Context context = e.c;
        this.f37155a = context;
        BluetoothManager bluetoothManager = new BluetoothManager(context, useMultiDevice);
        this.f37156b = bluetoothManager;
        bluetoothManager.registerBluetoothCallback(bVar);
        this.c = new RcspAuth(new j(this, 10), cVar);
        this.f37157d = new D0.d(1);
    }

    public static void a(d dVar, BluetoothDevice bluetoothDevice) {
        int bleMtu;
        int mtu;
        boolean zRequestBleMtu;
        BluetoothManager bluetoothManager = dVar.f37156b;
        boolean zIsConnectedSppDevice = bluetoothManager.isConnectedSppDevice(bluetoothDevice);
        JL_Log.d(LinkFormat.DOMAIN, "-handleDeviceConnectedEvent- device = " + BluetoothUtil.printBtDeviceInfo(e.c, bluetoothDevice) + ", connectWay = " + (zIsConnectedSppDevice ? 1 : 0));
        if (bluetoothDevice != null) {
            Boolean bool = (Boolean) dVar.f37158e.get(bluetoothDevice.getAddress());
            if (bool != null && bool.booleanValue()) {
                if (!zIsConnectedSppDevice && (bleMtu = bluetoothManager.getBleMtu(bluetoothDevice)) != (mtu = bluetoothManager.getBluetoothOption().getMtu())) {
                    if (dVar.f37159f != null) {
                        JL_Log.w(LinkFormat.DOMAIN, "-startChangeMtu- Adjusting the MTU for BLE");
                        zRequestBleMtu = true;
                    } else {
                        zRequestBleMtu = bluetoothManager.requestBleMtu(bluetoothDevice, mtu);
                        JL_Log.i(LinkFormat.DOMAIN, "-startChangeMtu- requestBleMtu = " + zRequestBleMtu + ", change mtu = " + mtu);
                        if (zRequestBleMtu) {
                            m mVar = new m(23, dVar, bluetoothDevice);
                            dVar.f37159f = mVar;
                            dVar.f37161h.postDelayed(mVar, 5000L);
                        }
                    }
                    JL_Log.i(LinkFormat.DOMAIN, "-handleDeviceConnectedEvent- startChangeMtu = " + zRequestBleMtu + ", mtu = " + bleMtu + ", change mtu = " + mtu);
                    if (zRequestBleMtu) {
                        return;
                    }
                }
                dVar.c(bluetoothDevice);
                return;
            }
        }
        boolean zStartAuth = dVar.c.startAuth(bluetoothDevice);
        JL_Log.i(LinkFormat.DOMAIN, "-handleDeviceConnectedEvent- startAuth = " + zStartAuth);
        if (zStartAuth) {
            return;
        }
        dVar.d(bluetoothDevice);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static void b(d dVar, BluetoothDevice bluetoothDevice, byte[] bArr) {
        boolean z10;
        if (bluetoothDevice != null) {
            Boolean bool = (Boolean) dVar.f37158e.get(bluetoothDevice.getAddress());
            if (bool == null || !bool.booleanValue()) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        JL_Log.d(LinkFormat.DOMAIN, "-handleReceiveRawData- device = " + bluetoothDevice + ", isAuthDevice : " + z10 + ", rawData = " + CHexConverter.byte2HexStr(bArr));
        if (!z10) {
            dVar.c.handleAuthData(bluetoothDevice, bArr);
            return;
        }
        D0.d dVar2 = dVar.f37157d;
        dVar2.getClass();
        dVar2.a(new g(bluetoothDevice, bArr));
    }

    public static d e() {
        if (f37154i == null) {
            synchronized (d.class) {
                try {
                    if (f37154i == null) {
                        f37154i = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f37154i;
    }

    public final void c(BluetoothDevice bluetoothDevice) {
        JL_Log.i(LinkFormat.DOMAIN, "-callbackDeviceConnected- device = " + BluetoothUtil.printBtDeviceInfo(e.c, bluetoothDevice));
        if (this.f37160g.get(bluetoothDevice.getAddress()) != null) {
            throw new ClassCastException();
        }
        f(2, bluetoothDevice);
    }

    public final void d(BluetoothDevice bluetoothDevice) {
        Log.e("JingJia_log", "disconnectDevice() ==============================");
        if (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(this.f37155a)) {
            return;
        }
        BluetoothManager bluetoothManager = this.f37156b;
        if (bluetoothManager.isConnectedDevice(bluetoothDevice)) {
            bluetoothManager.disconnectBtDevice(bluetoothDevice);
        } else {
            f(0, bluetoothDevice);
        }
    }

    public final void f(int i3, BluetoothDevice bluetoothDevice) {
        String strPrintBtDeviceInfo = BluetoothUtil.printBtDeviceInfo(e.c, bluetoothDevice);
        Locale locale = Locale.ENGLISH;
        JL_Log.i(LinkFormat.DOMAIN, "-publishDeviceConnectionStatus- device : " + strPrintBtDeviceInfo + ", status: " + i3);
        if (2 == i3 || i3 == 0) {
            m mVar = this.f37159f;
            if (mVar != null && BluetoothUtil.deviceEquals(bluetoothDevice, (BluetoothDevice) mVar.f404b)) {
                JL_Log.i(LinkFormat.DOMAIN, "-stopChangeBleMtu- >>>>");
                m mVar2 = this.f37159f;
                if (mVar2 != null) {
                    this.f37161h.removeCallbacks(mVar2);
                    this.f37159f = null;
                }
            }
            if (i3 == 0 && bluetoothDevice != null) {
                this.f37158e.remove(bluetoothDevice.getAddress());
                JL_Log.i(LinkFormat.DOMAIN, "handleSppReconnectEvent. " + bluetoothDevice + ", null");
            }
        }
        D0.d dVar = this.f37157d;
        dVar.getClass();
        dVar.a(new f(i3, bluetoothDevice));
    }
}
