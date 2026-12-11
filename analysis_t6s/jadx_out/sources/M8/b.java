package M8;

import F8.l;
import Nb.o;
import Z1.p;
import Z5.n;
import com.polidea.rxandroidble3.exceptions.BleAdapterDisabledException;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.topstep.wearkit.base.connector.AutoReconnectMode;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1888w;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.concurrent.TimeUnit;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f3418b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(j jVar, int i3, int i10) {
        this.f3417a = i10;
        this.f3418b = jVar;
        this.c = i3;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x023c  */
    /* JADX WARN: Code duplicated, block: B:87:0x023e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ob.h
    public final Object apply(Object obj) {
        j jVar;
        int i3;
        int i10;
        Object objF;
        com.bumptech.glide.e hVar;
        int i11;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        int i12 = 1;
        int i13 = 2;
        switch (this.f3417a) {
            case 0:
                p019b6.d it = (p019b6.d) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o(this.f3418b.f3443i);
                bVar.e("connectStart (Thread:%s)", Thread.currentThread().getName());
                j jVar2 = this.f3418b;
                int i14 = this.c;
                synchronized (jVar2) {
                    try {
                        if (i14 == jVar2.f3453u) {
                            jVar2.a(ConnectorState.CONNECTING);
                        } else {
                            bVar.o(jVar2.f3443i);
                            bVar.l("connectStart connectId except:%d , but:%d", Integer.valueOf(i14), Integer.valueOf(jVar2.f3453u));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f3418b.f3448p.get() != 0) {
                    K8.a aVar = this.f3418b.c;
                    String address = it.f13884a.getAddress();
                    kotlin.jvm.internal.h.f(address, "it.macAddress");
                    if (!((k) aVar).f3459e.contains(address)) {
                        jVar = this.f3418b;
                        i3 = 60;
                        n nVar = jVar.f3436a;
                        bVar.o(jVar.f3443i);
                        bVar.e("rxFoundConnect (Thread:%s)", Thread.currentThread().getName());
                        if (com.bumptech.glide.c.z(jVar.f3437b)) {
                            i10 = 2;
                        } else {
                            i10 = 0;
                        }
                        p126j6.d dVar = new p126j6.d(i10, 2, 0L, 1, 3, true, true);
                        boolean zA = nVar.j.a();
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        return new io.reactivex.rxjava3.internal.operators.mixed.a(i12, new io.reactivex.rxjava3.internal.operators.maybe.g(new io.reactivex.rxjava3.internal.operators.maybe.g(new C1888w(new C1891z(new C1869c(new Q8.d(nVar, dVar, new p126j6.a[0], i12), 2), new p(jVar, 2, it, zA), 0)).d(i3), new f(jVar, z10 ? 1 : 0), 2), new e(jVar, it, i12), 3), new f(jVar, i12));
                    }
                    return this.f3418b.d(it);
                }
                if (this.f3418b.x) {
                    K8.a aVar2 = this.f3418b.c;
                    String address2 = it.f13884a.getAddress();
                    kotlin.jvm.internal.h.f(address2, "it.macAddress");
                    if (!((k) aVar2).f3459e.contains(address2)) {
                        jVar = this.f3418b;
                        i3 = 7;
                        n nVar2 = jVar.f3436a;
                        bVar.o(jVar.f3443i);
                        bVar.e("rxFoundConnect (Thread:%s)", Thread.currentThread().getName());
                        if (com.bumptech.glide.c.z(jVar.f3437b)) {
                            i10 = 2;
                        } else {
                            i10 = 0;
                        }
                        p126j6.d dVar2 = new p126j6.d(i10, 2, 0L, 1, 3, true, true);
                        boolean zA2 = nVar2.j.a();
                        TimeUnit timeUnit2 = TimeUnit.SECONDS;
                        return new io.reactivex.rxjava3.internal.operators.mixed.a(i12, new io.reactivex.rxjava3.internal.operators.maybe.g(new io.reactivex.rxjava3.internal.operators.maybe.g(new C1888w(new C1891z(new C1869c(new Q8.d(nVar2, dVar2, new p126j6.a[0], i12), 2), new p(jVar, 2, it, zA2), 0)).d(i3), new f(jVar, z10 ? 1 : 0), 2), new e(jVar, it, i12), 3), new f(jVar, i12));
                    }
                }
                return this.f3418b.d(it);
            case 1:
                p115i8.b conn = (p115i8.b) obj;
                kotlin.jvm.internal.h.g(conn, "conn");
                j jVar3 = this.f3418b;
                io.reactivex.rxjava3.subjects.f fVar = jVar3.f3445m;
                m mVar = m.f33901a;
                fVar.getClass();
                return o.b(o.j(mVar), fVar).q(new l(jVar3, conn, this.c));
            case 2:
                Throwable throwable = (Throwable) obj;
                kotlin.jvm.internal.h.g(throwable, "throwable");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o(this.f3418b.f3443i);
                bVar2.n(throwable, "connectRetry (Thread:%s)", Thread.currentThread().getName());
                if (((k) this.f3418b.c).a() && !(throwable instanceof L8.j) && this.f3418b.j.canRetryContinue() && (throwable instanceof BleDisconnectedException) && ((BleDisconnectedException) throwable).state != 22) {
                    z10 = true;
                }
                j jVar4 = this.f3418b;
                int i15 = this.c;
                synchronized (jVar4) {
                    try {
                        if (i15 == jVar4.f3453u) {
                            jVar4.f3454v = null;
                            int andIncrement = jVar4.f3448p.getAndIncrement();
                            bVar2.o(jVar4.f3443i);
                            bVar2.l("retryNumber:%d", Integer.valueOf(andIncrement));
                            jVar4.f3447o.onNext(new L8.e(andIncrement, throwable, z10));
                            if (z10) {
                                if (com.bumptech.glide.c.z(jVar4.f3437b) || jVar4.j == AutoReconnectMode.LOW_LATENCY) {
                                    i11 = jVar4.k;
                                } else {
                                    if (andIncrement > 25) {
                                        jVar4.f3455y = true;
                                    }
                                    i11 = jVar4.k;
                                    int i16 = (andIncrement * andIncrement * 1000) + i11;
                                    if (i11 < i16) {
                                        i11 = i16;
                                    }
                                    if (300000 <= i11) {
                                        i11 = 300000;
                                    }
                                }
                                long j = i11;
                                jVar4.f3449q.set(System.currentTimeMillis() + j);
                                jVar4.a(ConnectorState.PRE_CONNECTING);
                                objF = o.s(j, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.f33111b);
                            } else {
                                jVar4.f3449q.set(0L);
                                if (throwable instanceof L8.j) {
                                    hVar = new L8.i((L8.j) throwable);
                                } else if ((throwable instanceof BleDisconnectedException) && (throwable.getCause() instanceof BleAdapterDisabledException)) {
                                    hVar = L8.g.f3221e;
                                } else {
                                    hVar = !jVar4.j.canRetryContinue() ? L8.g.f3220d : new L8.h(throwable);
                                }
                                jVar4.f3451s = hVar;
                                bVar2.o(jVar4.f3443i);
                                bVar2.l("retry abort _disconnectedCause:%s", jVar4.f3451s);
                                jVar4.a(ConnectorState.DISCONNECTED);
                            }
                        } else {
                            bVar2.o(jVar4.f3443i);
                            bVar2.l("connectRetry connectId except:%d , but:%d", Integer.valueOf(i15), Integer.valueOf(jVar4.f3453u));
                        }
                        objF = o.f(throwable);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return objF;
            default:
                o it2 = (o) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2.g(new b(this.f3418b, this.c, i13), Integer.MAX_VALUE);
        }
    }
}
