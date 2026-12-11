package p150la;

import D1.e;
import W8.a;
import W8.b;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.Lazy;
import kotlin.jvm.internal.h;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f35667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f35668b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BluetoothDevice f35669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f35670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f35671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f35672g;

    public d(Context context, e otaCallBack, c taskManager) {
        h.g(context, "context");
        h.g(otaCallBack, "otaCallBack");
        h.g(taskManager, "taskManager");
        this.f35667a = otaCallBack;
        this.f35668b = taskManager;
        new Handler(Looper.getMainLooper());
        b bVar = new b(this, 0);
        this.f35672g = kotlin.d.b(new S8.a(this, 23));
        JL_Log.setLog(true);
        this.f35669d = (BluetoothDevice) otaCallBack.f801b;
        e eVar = new e(context, otaCallBack);
        this.c = eVar;
        eVar.registerBluetoothCallback(bVar);
    }

    public static void b(String str) {
        boolean z10 = l.f27667a;
        Log.i("H5OtaManager", str);
    }

    public final void a() {
        if (this.f35670e) {
            return;
        }
        this.f35670e = true;
        try {
            e eVar = this.c;
            if (eVar != null) {
                eVar.release();
            } else {
                h.n("realOtaManager");
                throw null;
            }
        } catch (IllegalArgumentException e10) {
            b("safeRelease ignore IllegalArgumentException: " + e10);
        } catch (Exception e11) {
            b("safeRelease release error: " + e11);
        }
    }

    @Override // W8.a
    public final void c() {
        b("cancelOtaUpgrade");
        e eVar = this.c;
        if (eVar != null) {
            eVar.cancelOTA();
        } else {
            h.n("realOtaManager");
            throw null;
        }
    }

    public final void d() {
        b("ota upgradeFail");
        a();
        this.f35668b.k(new a(this, 2));
    }

    @Override // W8.a
    public final void e(byte[] bArr) {
        e eVar = this.c;
        if (eVar != null) {
            eVar.onReceiveDeviceData(this.f35669d, bArr);
        } else {
            h.n("realOtaManager");
            throw null;
        }
    }

    @Override // W8.a
    public final void g(b bVar) {
        this.f35667a.getClass();
        this.f35671f = bVar;
    }
}
