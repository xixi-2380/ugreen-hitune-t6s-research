package p185oa;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.lib.gif.GifConverter;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.unisdk.h6magic.customdial.e;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import p199pa.d;
import p222ra.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f36302b;
    public final G1.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BluetoothDevice f36303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.ugreen.unisdk.h6magic.utlis.b f36304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f36305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f36307h;

    public b(Context context) {
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "getApplicationContext(...)");
        this.f36301a = applicationContext;
        h.f(Executors.newSingleThreadExecutor(), "newSingleThreadExecutor(...)");
        GifConverter.getInstance();
        this.c = new G1.b(this);
        if (e.f29903g == null) {
            synchronized (e.class) {
                try {
                    if (e.f29903g == null) {
                        e.f29903g = new e(applicationContext.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f36305f = "";
        this.f36307h = new a(this, 0);
    }

    public static void b(String str) {
        boolean z10 = l.f27667a;
        Log.e(String.valueOf(k.f33897a.b(b.class).w()), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean, int] */
    public final void a(String str) {
        BluetoothDevice remoteDevice;
        this.f36303d = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str);
        d dVarE = d.e();
        BluetoothDevice bluetoothDevice = this.f36303d;
        Context context = dVarE.f37155a;
        BluetoothManager bluetoothManager = dVarE.f37156b;
        if (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(context)) {
            return;
        }
        int type = bluetoothDevice.getType();
        if (type == 0 || type == 3) {
            ?? r3 = 0;
            connectType = 0;
            ?? connectType = 0;
            if (ConnectUtil.isHasConnectPermission(context)) {
                if (bluetoothManager.isConnectedDevice(bluetoothDevice)) {
                    ?? IsConnectedSppDevice = bluetoothManager.isConnectedSppDevice(bluetoothDevice);
                    String str2 = "getCacheConnectWay() isConnectedDevice connectWay = " + IsConnectedSppDevice;
                    h.d(str2);
                    android.util.Log.e("JingJia_log", str2);
                    connectType = IsConnectedSppDevice;
                } else {
                    HistoryRecord historyRecord = bluetoothManager.getHistoryRecord(bluetoothDevice.getAddress());
                    if (historyRecord != null && !bluetoothDevice.getAddress().equals(historyRecord.getUpdateAddress())) {
                        connectType = historyRecord.getConnectType();
                    }
                }
                String str3 = "getCacheConnectWay() connectWay = " + (connectType == true ? 1 : 0);
                h.d(str3);
                android.util.Log.e("JingJia_log", str3);
                r3 = connectType;
            }
            if (r3 == 1) {
                String mappedDeviceAddress = bluetoothManager.getMappedDeviceAddress(bluetoothDevice.getAddress());
                if (BluetoothAdapter.checkBluetoothAddress(mappedDeviceAddress) && (remoteDevice = BluetoothUtil.getRemoteDevice(com.bumptech.glide.e.c, mappedDeviceAddress)) != null && remoteDevice.getType() != 2) {
                    bluetoothDevice = remoteDevice;
                }
            }
        }
        bluetoothManager.connectBLEDevice(bluetoothDevice);
    }
}
