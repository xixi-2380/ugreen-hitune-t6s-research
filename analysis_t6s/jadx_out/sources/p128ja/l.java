package p128ja;

import D1.e;
import V8.b;
import W8.a;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import com.ugreen.common.l;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p095h3.c;
import p150la.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f33539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33540b;
    public final /* synthetic */ Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f33542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f33543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f33544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f33545h;

    public /* synthetic */ l(BluetoothDevice bluetoothDevice, int i3, Context context, String str, String str2, String str3, Function1 function1, Function1 function2) {
        this.f33539a = bluetoothDevice;
        this.f33540b = i3;
        this.c = context;
        this.f33541d = str;
        this.f33542e = str2;
        this.f33543f = str3;
        this.f33544g = function1;
        this.f33545h = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        a bVar;
        b connect = (b) obj;
        h.g(connect, "connect");
        if (p.f33568d != null) {
            p.f33568d = null;
        }
        p.f33567b = new c(26);
        p.f33568d = new e(this.f33539a, connect);
        p.f33569e = false;
        Context context = this.c;
        h.g(context, "context");
        c cVar = p.f33567b;
        e eVar = p.f33568d;
        Log.d("IOtaManager", "build: IOtaManager");
        int i3 = this.f33540b;
        if (i3 == 0) {
            h.d(eVar);
            h.d(cVar);
            bVar = new p175na.b(eVar, cVar);
        } else if (i3 == 1) {
            h.d(eVar);
            h.d(cVar);
            bVar = new d(context, eVar, cVar);
        } else if (i3 == 2) {
            h.d(eVar);
            h.d(cVar);
            bVar = new p139ka.e(eVar, cVar);
        } else if (i3 == 3) {
            h.d(eVar);
            h.d(cVar);
            bVar = new i(eVar, cVar);
        } else if (i3 != 4) {
            h.d(eVar);
            h.d(cVar);
            bVar = new d(context, eVar, cVar);
        } else {
            h.d(eVar);
            h.d(cVar);
            bVar = new X8.c(eVar, cVar);
        }
        p.c = bVar;
        connect.f5358d = bVar;
        final String md5 = this.f33542e;
        h.g(md5, "md5");
        c cVar2 = p.f33567b;
        if (cVar2 != null) {
            final Function1 function1 = this.f33544g;
            final Function1 function2 = this.f33545h;
            final String str = this.f33541d;
            final String str2 = this.f33543f;
            ((ThreadPoolExecutor) cVar2.c).execute(new Runnable() { // from class: ja.o
                @Override // java.lang.Runnable
                public final void run() {
                    if (p.f33569e) {
                        p.f33569e = false;
                        return;
                    }
                    e eVar2 = p.f33568d;
                    if (eVar2 != null) {
                        eVar2.f802d = null;
                        eVar2.f803e = null;
                        boolean z10 = l.f27667a;
                        com.tencent.mars.xlog.Log.i("OtaUtil", "clear otaImp callback");
                    }
                    e eVar3 = p.f33568d;
                    if (eVar3 != null) {
                        eVar3.f802d = function1;
                    }
                    if (eVar3 != null) {
                        eVar3.f803e = function2;
                    }
                    a aVar = p.c;
                    if (aVar != null) {
                        aVar.g(new W8.b(str, md5, str2));
                    }
                }
            });
        }
        return m.f33901a;
    }
}
