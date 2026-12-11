package M8;

import C4.C0171f;
import Nb.o;
import Z5.n;
import Z5.t;
import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.content.IntentFilter;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.topstep.wearkit.base.connector.AutoReconnectMode;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.a0;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements L8.c {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final AtomicInteger f3435z = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K8.b f3437b;
    public final K8.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p095h3.c f3438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UUID f3439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final UUID f3440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final UUID f3441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3443i;
    public AutoReconnectMode j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.f f3445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.h f3446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.h f3447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicInteger f3448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicLong f3449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ConnectorState f3450r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile com.bumptech.glide.e f3451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p019b6.d f3452t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3453u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p115i8.b f3454v;
    public LambdaObserver w;
    public volatile boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile boolean f3455y;

    public j(L8.a aVar) {
        Application application = (Application) aVar.f3205b;
        this.f3436a = (n) aVar.c;
        K8.b bVar = (K8.b) aVar.f3206d;
        this.f3437b = bVar;
        K8.a aVar2 = (K8.a) aVar.f3207e;
        this.c = aVar2;
        this.f3438d = (p095h3.c) aVar.f3208f;
        UUID uuid = (UUID) aVar.f3209g;
        if (uuid == null) {
            kotlin.jvm.internal.h.n("mainServiceUUID");
            throw null;
        }
        this.f3439e = uuid;
        UUID uuid2 = (UUID) aVar.f3210h;
        if (uuid2 == null) {
            kotlin.jvm.internal.h.n("mainWriteUUID");
            throw null;
        }
        this.f3440f = uuid2;
        UUID uuid3 = (UUID) aVar.f3211i;
        if (uuid3 == null) {
            kotlin.jvm.internal.h.n("mainNotifyUUID");
            throw null;
        }
        this.f3441g = uuid3;
        this.f3442h = aVar.f3204a;
        String strConcat = ((String) aVar.j).concat("BaseConnector");
        this.f3443i = strConcat;
        this.j = AutoReconnectMode.BALANCED;
        this.k = 5000;
        C1875i c1875i = ((k) aVar2).c;
        G1.b bVar2 = new G1.b(this, 6);
        p192p2.d dVar = io.reactivex.rxjava3.internal.functions.c.f32734e;
        io.reactivex.rxjava3.internal.functions.a aVar3 = io.reactivex.rxjava3.internal.functions.c.c;
        c1875i.n(bVar2, dVar, aVar3);
        io.reactivex.rxjava3.subjects.f fVar = ((com.ugreen.fitcloudsdk.d) bVar).f28208a;
        fVar.getClass();
        new C1875i(fVar, 1).n(new G1.d(this, 10), dVar, aVar3);
        B6.a aVar4 = new B6.a(this, 6);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        application.registerReceiver(aVar4, intentFilter);
        Ne.b bVar3 = Ne.d.f3853a;
        bVar3.o(strConcat);
        bVar3.e("create %d", Integer.valueOf(hashCode()));
        this.f3444l = new ArrayList();
        this.f3445m = new io.reactivex.rxjava3.subjects.f();
        this.f3446n = new io.reactivex.rxjava3.subjects.f().u();
        this.f3447o = new io.reactivex.rxjava3.subjects.f().u();
        this.f3448p = new AtomicInteger(0);
        this.f3449q = new AtomicLong(0L);
        this.f3450r = ConnectorState.DISCONNECTED;
        this.f3451s = L8.g.f3222f;
    }

    public final synchronized void a(ConnectorState connectorState) {
        if (this.f3450r != connectorState) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(this.f3443i);
            bVar.e("notifyStateChange:%s", connectorState.toString());
            this.f3450r = connectorState;
            this.f3446n.onNext(connectorState);
        }
    }

    public final synchronized void b(boolean z10) {
        try {
            p019b6.d dVar = this.f3452t;
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(this.f3443i);
            bVar.e("performClose %s,%b (Thread:%s)", dVar != null ? dVar.f13884a.getAddress() : null, Boolean.valueOf(z10), Thread.currentThread().getName());
            if (dVar != null) {
                K8.a aVar = this.c;
                String address = dVar.f13884a.getAddress();
                kotlin.jvm.internal.h.f(address, "rxBleDevice.macAddress");
                k kVar = (k) aVar;
                kVar.getClass();
                if (!kVar.f3458d.remove(address)) {
                    if (this.f3442h) {
                        throw new IllegalStateException("the device is not hold");
                    }
                    bVar.o(this.f3443i);
                    bVar.l("the device is not hold", new Object[0]);
                }
            } else {
                if (this.f3442h) {
                    throw new IllegalStateException("performClose but device is null");
                }
                bVar.o(this.f3443i);
                bVar.l("performClose but device is null", new Object[0]);
            }
            LambdaObserver lambdaObserver = this.w;
            if (lambdaObserver != null) {
                lambdaObserver.dispose();
            }
            this.w = null;
            this.f3454v = null;
            this.f3453u = 0;
            this.f3452t = null;
            if (!z10) {
                a(ConnectorState.DISCONNECTED);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(p019b6.d dVar) {
        try {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(this.f3443i);
            bVar.e("performConnect %s (Thread:%s)", dVar.f13884a.getAddress(), Thread.currentThread().getName());
            if (this.f3452t != null) {
                if (this.f3442h) {
                    throw new IllegalStateException("performConnect but device not null");
                }
                bVar.o(this.f3443i);
                bVar.l("performConnect but device not null", new Object[0]);
            }
            K8.a aVar = this.c;
            String address = dVar.f13884a.getAddress();
            kotlin.jvm.internal.h.f(address, "rxBleDevice.macAddress");
            k kVar = (k) aVar;
            kVar.getClass();
            if (!kVar.f3458d.add(address)) {
                if (this.f3442h) {
                    throw new IllegalStateException("the device is already hold");
                }
                bVar.o(this.f3443i);
                bVar.l("the device is already hold", new Object[0]);
            }
            this.f3448p.set(0);
            this.f3449q.set(0L);
            this.f3455y = false;
            int iIncrementAndGet = f3435z.incrementAndGet();
            this.f3453u = iIncrementAndGet;
            this.f3452t = dVar;
            this.w = new a0(o.j(dVar).g(new b(this, iIncrementAndGet, 0), Integer.MAX_VALUE).g(new b(this, iIncrementAndGet, 1), Integer.MAX_VALUE), new b(this, iIncrementAndGet, 3)).n(new d(this, iIncrementAndGet, 0), new d(this, iIncrementAndGet, 1), io.reactivex.rxjava3.internal.functions.c.c);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final o d(p019b6.d dVar) {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(this.f3443i);
        bVar.e("rxDirectConnect (Thread:%s)", Thread.currentThread().getName());
        if (!((k) this.c).a()) {
            return o.f(BleDisconnectedException.adapterDisabled(dVar.f13884a.getAddress()));
        }
        boolean z10 = this.f3455y;
        dVar.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return new C1869c(new Q8.f(2, dVar, new C0171f(z10, new t(), 2)), 2).c(500L, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.f33111b).g(new e(this, dVar, 0), Integer.MAX_VALUE);
    }

    public final synchronized void e(p019b6.d dVar) {
        try {
            p019b6.d dVar2 = this.f3452t;
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(this.f3443i);
            bVar.e("setDevice old=%s new=%s", dVar2 != null ? dVar2.f13884a.getAddress() : null, dVar != null ? dVar.f13884a.getAddress() : null);
            if (dVar != null) {
                if (dVar2 != null) {
                    boolean zB = kotlin.jvm.internal.h.b(dVar2.f13884a.getAddress(), dVar.f13884a.getAddress());
                    if (zB) {
                        if (this.f3450r.compareTo(ConnectorState.PRE_CONNECTED) >= 0) {
                            bVar.o(this.f3443i);
                            bVar.e("device %s is %s", dVar.f13884a.getAddress(), this.f3450r.toString());
                            return;
                        }
                        if (!this.f3455y) {
                            ConnectorState connectorState = this.f3450r;
                            if (connectorState == ConnectorState.CONNECTING) {
                                bVar.o(this.f3443i);
                                bVar.e("device %s is %s", dVar.f13884a.getAddress(), this.f3450r.toString());
                                return;
                            } else if (connectorState == ConnectorState.PRE_CONNECTING) {
                                long jCurrentTimeMillis = this.f3449q.get() - System.currentTimeMillis();
                                if (1 <= jCurrentTimeMillis && jCurrentTimeMillis <= this.k) {
                                    bVar.o(this.f3443i);
                                    bVar.e("device %s is trying soon", dVar.f13884a.getAddress());
                                    return;
                                }
                            }
                        }
                    }
                    b(zB);
                }
                c(dVar);
            } else if (dVar2 == null) {
            } else {
                b(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(L8.f fVar) {
        try {
            p019b6.d dVar = this.f3452t;
            if (dVar == null) {
                return;
            }
            this.f3451s = fVar;
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(this.f3443i);
            bVar.e("disconnect %s,%s (Thread:%s)", dVar.f13884a.getAddress(), fVar, Thread.currentThread().getName());
            LambdaObserver lambdaObserver = this.w;
            if (lambdaObserver != null) {
                lambdaObserver.dispose();
            }
            this.w = null;
            this.f3454v = null;
            this.f3453u = 0;
            a(ConnectorState.DISCONNECTED);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void finalize() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(this.f3443i);
        bVar.e("finalize %d", Integer.valueOf(hashCode()));
    }

    public final synchronized BluetoothDevice g() {
        p019b6.d dVar;
        dVar = this.f3452t;
        return dVar != null ? dVar.f13884a : null;
    }

    public final synchronized ConnectorState h() {
        return this.f3450r;
    }
}
