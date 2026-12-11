package F8;

import Nb.AbstractC0241a;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.reactivex.rxjava3.internal.operators.observable.C1884s;
import io.reactivex.rxjava3.internal.operators.observable.C1889x;
import io.reactivex.rxjava3.internal.operators.observable.r;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1745a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1746b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1747d;

    public l(M8.j jVar, p115i8.b bVar, int i3) {
        this.c = jVar;
        this.f1747d = bVar;
        this.f1746b = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f1745a) {
            case 0:
                ((Number) obj).longValue();
                final o oVar = (o) this.f1747d;
                final AtomicInteger atomicInteger = (AtomicInteger) this.c;
                int i3 = atomicInteger.get();
                final int i10 = this.f1746b;
                if (i3 >= i10) {
                    return C1889x.f32992a;
                }
                int i11 = i10 - i3;
                int i12 = oVar.k;
                final int i13 = i11 > i12 ? i12 + i3 : i10;
                Object objB = oVar.c(s.a1(oVar.j.subList(i3, i13))).b(new io.reactivex.rxjava3.internal.operators.completable.c(new Ob.a() { // from class: F8.k
                    @Override // Ob.a
                    public final void run() {
                        int i14 = i13;
                        if (i14 == i10) {
                            oVar.j.clear();
                        }
                        atomicInteger.set(i14);
                    }
                }, 3));
                return objB instanceof Qb.a ? ((Qb.a) objB).a() : new O8.d(objB, 2);
            default:
                kotlin.m it = (kotlin.m) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o(((M8.j) this.c).f3443i);
                bVar.e("connectSuccess (Thread:%s)", Thread.currentThread().getName());
                M8.j jVar = (M8.j) this.c;
                int i14 = this.f1746b;
                synchronized (jVar) {
                    try {
                        if (i14 == jVar.f3453u) {
                            jVar.a(ConnectorState.PRE_CONNECTED);
                        } else {
                            bVar.o(jVar.f3443i);
                            bVar.l("connectSuccess connectId except:%d , but:%d", Integer.valueOf(i14), Integer.valueOf(jVar.f3453u));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                AbstractC0241a abstractC0241aB = io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                Iterator it2 = ((M8.j) this.c).f3444l.iterator();
                while (it2.hasNext()) {
                    abstractC0241aB = abstractC0241aB.b(((L8.b) it2.next()).a((M8.j) this.c, (p115i8.b) this.f1747d));
                }
                final int i15 = 0;
                io.reactivex.rxjava3.internal.operators.mixed.a aVar = new io.reactivex.rxjava3.internal.operators.mixed.a(0, abstractC0241aB, Nb.o.j((p115i8.b) this.f1747d));
                final M8.j jVar2 = (M8.j) this.c;
                Ob.a aVar2 = new Ob.a() { // from class: M8.c
                    @Override // Ob.a
                    public final void run() {
                        switch (i15) {
                            case 0:
                                Ne.b bVar2 = Ne.d.f3853a;
                                bVar2.o(jVar2.f3443i);
                                bVar2.l("preOperation disposable", new Object[0]);
                                break;
                            default:
                                Ne.b bVar3 = Ne.d.f3853a;
                                bVar3.o(jVar2.f3443i);
                                bVar3.l("preOperation terminate", new Object[0]);
                                break;
                        }
                    }
                };
                p183o6.a aVar3 = io.reactivex.rxjava3.internal.functions.c.f32733d;
                C1884s c1884s = new C1884s(aVar, aVar3, aVar2);
                final int i16 = 1;
                Ob.a aVar4 = new Ob.a() { // from class: M8.c
                    @Override // Ob.a
                    public final void run() {
                        switch (i16) {
                            case 0:
                                Ne.b bVar2 = Ne.d.f3853a;
                                bVar2.o(jVar2.f3443i);
                                bVar2.l("preOperation disposable", new Object[0]);
                                break;
                            default:
                                Ne.b bVar3 = Ne.d.f3853a;
                                bVar3.o(jVar2.f3443i);
                                bVar3.l("preOperation terminate", new Object[0]);
                                break;
                        }
                    }
                };
                return new r(c1884s, aVar3, new com.ugreen.unisdk.h6magic.utlis.f(aVar4, 13), aVar4);
        }
    }

    public l(AtomicInteger atomicInteger, int i3, o oVar) {
        this.c = atomicInteger;
        this.f1746b = i3;
        this.f1747d = oVar;
    }
}
