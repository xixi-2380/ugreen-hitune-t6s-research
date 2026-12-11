package U2;

import Nb.x;
import android.bluetooth.BluetoothGatt;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.P;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.vendor.sparkchain.A;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p074f6.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f5073g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5075b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5078f;

    public /* synthetic */ a(int i3, byte b10) {
        this.f5074a = i3;
    }

    public static a e() {
        if (f5073g == null) {
            a aVar = new a(8, (byte) 0);
            ze.a aVar2 = ze.a.f39645f;
            ze.h hVar = ze.h.f39649e;
            ze.a aVar3 = ze.a.f39643d;
            ze.a aVar4 = ze.a.f39644e;
            ze.h hVar2 = ze.h.f39648d;
            ze.g gVar = ze.g.c;
            aVar.f5075b = new ze.c(new ze.b[]{aVar2, hVar, aVar3, aVar4, gVar, hVar2});
            aVar.c = new ze.c(new ze.b[]{ze.m.c, aVar2, hVar, aVar3, aVar4, gVar, hVar2});
            ze.k kVar = ze.k.c;
            ze.l lVar = ze.l.c;
            aVar.f5076d = new ze.c(new ze.b[]{kVar, lVar, hVar, gVar, hVar2});
            aVar.f5077e = new ze.c(new ze.b[]{kVar, ze.n.c, lVar, hVar, hVar2});
            aVar.f5078f = new ze.c(new ze.b[]{lVar, hVar, hVar2});
            f5073g = aVar;
        }
        return f5073g;
    }

    public void a(coil.fetch.g gVar, Class cls) {
        ((ArrayList) this.f5077e).add(new Pair(gVar, cls));
    }

    public void b(p180o1.a aVar, Class cls) {
        ((ArrayList) this.c).add(new Pair(aVar, cls));
    }

    public void c() {
        com.ugreen.aiaudio.platform.android.k kVar;
        InterfaceC1473v interfaceC1473v;
        InterfaceC1473v interfaceC1473v2;
        if (((AtomicBoolean) this.f5078f).compareAndSet(false, true)) {
            synchronized (this.f5077e) {
                kVar = (com.ugreen.aiaudio.platform.android.k) this.f5076d;
                interfaceC1473v = null;
                this.f5076d = null;
            }
            G g3 = kVar != null ? kVar.g() : new F(kotlin.m.f33901a);
            G gA = kVar != null ? kVar.a() : new F(kotlin.m.f33901a);
            A a2 = (A) this.c;
            StringBuilder sbQ = androidx.media3.common.d.q("realtime_tts_session_closed,hadTrack=", ",stopSucceeded=", ",releaseSucceeded=", kVar != null, g3 instanceof F);
            sbQ.append(gA instanceof F);
            String string = sbQ.toString();
            E e10 = g3 instanceof E ? (E) g3 : null;
            if (e10 == null || (interfaceC1473v2 = e10.f26980a) == null) {
                E e11 = gA instanceof E ? (E) gA : null;
                if (e11 != null) {
                    interfaceC1473v = e11.f26980a;
                }
            } else {
                interfaceC1473v = interfaceC1473v2;
            }
            a2.invoke(string, interfaceC1473v);
        }
    }

    public void d(String str, com.ugreen.aiaudio.platform.android.k kVar, E e10) {
        boolean z10;
        ((A) this.c).invoke(str, e10.f26980a);
        synchronized (this.f5077e) {
            if (((com.ugreen.aiaudio.platform.android.k) this.f5076d) == kVar) {
                this.f5076d = null;
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            kVar.g();
            kVar.a();
        }
    }

    public ze.e f(Object obj) {
        ze.e eVar = (ze.e) ((ze.c) this.f5075b).b(obj == null ? null : obj.getClass());
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("No instant converter found for type: ".concat(obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : obj.getClass().getName()));
    }

    public ze.i g(Object obj) {
        ze.i iVar = (ze.i) ((ze.c) this.c).b(obj == null ? null : obj.getClass());
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException("No partial converter found for type: ".concat(obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : obj.getClass().getName()));
    }

    @Override // p123j1.a
    public Object get() {
        p045d6.A a2 = (p045d6.A) ((p123j1.a) this.f5075b).get();
        BluetoothGatt bluetoothGatt = (BluetoothGatt) ((p123j1.a) this.c).get();
        e6.c cVar = (e6.c) ((p123j1.a) this.f5076d).get();
        o oVar = (o) ((p056e1.h) this.f5077e).get();
        x xVar = (x) ((p123j1.a) this.f5078f).get();
        io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
        p289y3.a.n(dVar);
        return new p074f6.j(a2, bluetoothGatt, cVar, oVar, xVar, dVar);
    }

    public String toString() {
        switch (this.f5074a) {
            case 8:
                StringBuilder sb2 = new StringBuilder("ConverterManager[");
                sb2.append(((ze.b[]) ((ze.c) this.f5075b).f39646a).length);
                sb2.append(" instant,");
                sb2.append(((ze.b[]) ((ze.c) this.c).f39646a).length);
                sb2.append(" partial,");
                sb2.append(((ze.b[]) ((ze.c) this.f5076d).f39646a).length);
                sb2.append(" duration,");
                sb2.append(((ze.b[]) ((ze.c) this.f5077e).f39646a).length);
                sb2.append(" period,");
                return androidx.compose.foundation.text.o.p(sb2, ((ze.b[]) ((ze.c) this.f5078f).f39646a).length, " interval]");
            default:
                return super.toString();
        }
    }

    public a(D1.a aVar, D1.b bVar, D1.b bVar2, D1.b bVar3, D1.b bVar4) {
        this.f5074a = 1;
        this.f5075b = aVar;
        this.c = bVar;
        this.f5076d = bVar2;
        this.f5077e = bVar3;
        this.f5078f = bVar4;
    }

    public a(int i3) {
        this.f5074a = 0;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new k("FrescoIoBoundExecutor", 0));
        kotlin.jvm.internal.h.f(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        this.f5075b = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i3, new k("FrescoDecodeExecutor", 0));
        kotlin.jvm.internal.h.f(executorServiceNewFixedThreadPool2, "newFixedThreadPool(...)");
        this.c = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i3, new k("FrescoBackgroundExecutor", 0));
        kotlin.jvm.internal.h.f(executorServiceNewFixedThreadPool3, "newFixedThreadPool(...)");
        this.f5076d = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new k("FrescoLightWeightBackgroundExecutor", 0));
        kotlin.jvm.internal.h.f(executorServiceNewFixedThreadPool4, "newFixedThreadPool(...)");
        this.f5077e = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i3, new k("FrescoBackgroundExecutor", 0));
        kotlin.jvm.internal.h.f(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        this.f5078f = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public a(p123j1.a aVar, P p3, com.facebook.imagepipeline.cache.g gVar, p056e1.h hVar, p123j1.a aVar2, com.google.common.reflect.x xVar) {
        this.f5074a = 6;
        this.f5075b = aVar;
        this.c = p3;
        this.f5076d = gVar;
        this.f5077e = hVar;
        this.f5078f = aVar2;
    }

    public a(p266vc.a aVar, p266vc.e typeParameterResolver, Lazy lazy) {
        this.f5074a = 7;
        kotlin.jvm.internal.h.g(typeParameterResolver, "typeParameterResolver");
        this.f5075b = aVar;
        this.c = typeParameterResolver;
        this.f5076d = lazy;
        this.f5077e = lazy;
        kotlin.jvm.internal.h.g(typeParameterResolver, "typeParameterResolver");
        p082g1.c cVar = new p082g1.c();
        cVar.f30464a = this;
        cVar.f30465b = typeParameterResolver;
        cVar.c = new z(new p273wc.e());
        this.f5078f = cVar;
    }

    public a(coil.b bVar) {
        this.f5074a = 4;
        this.f5075b = s.g1(bVar.f14202a);
        this.c = s.g1(bVar.f14203b);
        this.f5076d = s.g1(bVar.c);
        this.f5077e = s.g1(bVar.f14204d);
        this.f5078f = s.g1(bVar.f14205e);
    }

    public a(Z5.i iVar, Z5.j jVar) {
        this.f5074a = 3;
        this.f5075b = iVar;
        this.c = jVar;
    }

    public a(D1.e audioRuntime, A a2) {
        this.f5074a = 5;
        kotlin.jvm.internal.h.g(audioRuntime, "audioRuntime");
        this.f5075b = audioRuntime;
        this.c = a2;
        this.f5077e = new Object();
        this.f5078f = new AtomicBoolean(false);
    }
}
