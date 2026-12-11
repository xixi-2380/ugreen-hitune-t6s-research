package p076f8;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.realsil.sdk.bbpro.BeeProParams;
import com.realsil.sdk.bbpro.MultiPeripheralConnectionManager;
import com.realsil.sdk.bbpro.PeripheralConnectionManager;
import com.ugreen.unisdk.h6magic.utlis.g;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.h;
import p034c8.e;
import p183o6.a;
import p183o6.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f30389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PeripheralConnectionManager f30390b;

    public c(e eVar) {
        this.f30389a = eVar;
        Application application = eVar.f14159a;
        J.c.b(application);
        BeeProParams.Builder builderTransport = new BeeProParams.Builder().syncDataWhenConnected(true).connectA2dp(true).listenHfp(true).uuid(UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F")).transport(1);
        MultiPeripheralConnectionManager multiPeripheralConnectionManager = MultiPeripheralConnectionManager.getInstance(application);
        BluetoothDevice bluetoothDeviceG = eVar.f14163f.g();
        PeripheralConnectionManager peripheralConnectionManager = multiPeripheralConnectionManager.getPeripheralConnectionManager(bluetoothDeviceG != null ? bluetoothDeviceG.getAddress() : null);
        h.f(peripheralConnectionManager, "getInstance(context)\n   …tor.getDevice()?.address)");
        this.f30390b = peripheralConnectionManager;
        peripheralConnectionManager.initialize(builderTransport.build());
        if (b.f36292o == null) {
            synchronized (b.class) {
                try {
                    if (b.f36292o == null) {
                        b.f36292o = new b(application.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (b.f36292o == null) {
            F6.b.k("please call setup(Context, BeeProManager) first");
        }
        b bVar = b.f36292o;
        h.f(bVar, "getInstance()");
        peripheralConnectionManager.registerModel(bVar);
        File externalCacheDir = application.getExternalCacheDir();
        if (externalCacheDir != null) {
            if (a.f36290b == null) {
                synchronized (a.class) {
                    try {
                        if (a.f36290b == null) {
                            a.f36290b = new a(0);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            a aVar = a.f36290b;
            String absolutePath = externalCacheDir.getAbsolutePath();
            aVar.getClass();
            if (TextUtils.isEmpty(absolutePath)) {
                F6.b.f("set cache dir failed, input parameter can not be null");
            } else {
                File file = new File(absolutePath);
                if (file.exists() || file.mkdirs()) {
                    F6.b.h("set cache dir: " + absolutePath);
                } else {
                    F6.b.f("set cache dir failed, can not create dir in your specified position");
                }
            }
        }
        eVar.f14163f.f3446n.n(new g(this, 4), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
    }
}
