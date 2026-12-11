package p210q8;

import Z6.g;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.jieli.bluetooth_connect.tool.k;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.internal.h;
import p051dc.a;
import p127j7.b;
import p127j7.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f37464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f37465b;

    public q(Context context) {
        h.g(context, "context");
        if (b.f33468K == null) {
            synchronized (b.class) {
                try {
                    if (b.f33468K == null) {
                        b.f33468K = new b(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b bVar = b.f33468K;
        this.f37464a = bVar;
        this.f37465b = d.b(new a() { // from class: com.topstep.fitcloud.sdk.v2.dfu.f$b
            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g invoke() {
                g gVar = new g();
                gVar.f6701a = 0;
                gVar.f6707h = true;
                gVar.f6718u = true;
                int i3 = gVar.f6705f;
                gVar.f6691K = 1;
                gVar.f6705f = i3 & (-8);
                gVar.j = false;
                gVar.f6711n |= 3;
                try {
                    p289y3.a.d(gVar);
                    return gVar;
                } catch (Exception e10) {
                    Ne.d.f3853a.m(e10);
                    return gVar;
                }
            }
        });
        Oe.b bVar2 = bVar.f33483f;
        bVar.f33483f = bVar2;
        if (bVar2 == null) {
            F6.b.j("it's recommend to register a DfuAdapterCallback", bVar.f33480b);
        }
        bVar.h(258);
    }

    @Override // p210q8.r
    public final C1869c a(File file, BluetoothDevice device, boolean z10) {
        h.g(file, "file");
        h.g(device, "device");
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#DfuProcess8762C");
        bVar.e("execute1 thread:%s", Thread.currentThread());
        return new C1869c(new k(this, file, device, z10), 1);
    }

    @Override // p210q8.r
    public final void release() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#DfuProcess8762C");
        bVar.l("dfuAdapter release", new Object[0]);
        b bVar2 = this.f37464a;
        bVar2.f33483f = null;
        bVar2.d();
        F6.b.j("clean up DFU Adapter", bVar2.f33480b);
        bVar2.f33485h = 0;
        bVar2.f33486i = 0;
        bVar2.f33481d = null;
        bVar2.f33482e = 0;
        bVar2.f33483f = null;
        V6.a aVar = bVar2.f33489n;
        if (aVar != null) {
            aVar.g();
        }
        bVar2.f33495t = null;
        bVar2.f33496u = null;
        t6.d dVar = bVar2.f33494s;
        if (dVar != null) {
            com.realsil.sdk.core.bluetooth.connection.b bVar3 = bVar2.x;
            CopyOnWriteArrayList copyOnWriteArrayList = dVar.c;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(bVar3);
            }
        }
        t6.b bVar4 = bVar2.f33493r;
        if (bVar4 != null) {
            c cVar = bVar2.f33498y;
            CopyOnWriteArrayList copyOnWriteArrayList2 = bVar4.f37735d;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.remove(cVar);
            }
        }
        t6.c cVar2 = bVar2.f33499z;
        if (cVar2 != null) {
            cVar2.k(bVar2.f33496u, bVar2.f33478J);
        }
        Y6.c cVar3 = bVar2.f33470B;
        if (cVar3 != null) {
            cVar3.a();
        }
        b.f33468K = null;
    }
}
