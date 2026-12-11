package M8;

import Nb.o;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f3430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L8.d f3431b;
    public final /* synthetic */ Ref$ObjectRef c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p019b6.d f3432d;

    public h(j jVar, L8.d dVar, Ref$ObjectRef ref$ObjectRef, p019b6.d dVar2) {
        this.f3430a = jVar;
        this.f3431b = dVar;
        this.c = ref$ObjectRef;
        this.f3432d = dVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, i8.b, java.lang.Object] */
    @Override // Ob.h
    public final Object apply(Object obj) throws InterruptedException {
        o it = (o) obj;
        kotlin.jvm.internal.h.g(it, "it");
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(this.f3430a.f3443i);
        bVar.e("rxPrepare create connection (Thread:%s)", Thread.currentThread().getName());
        this.f3431b.f3215e = it;
        p115i8.b bVar2 = (p115i8.b) this.c.element;
        if (bVar2 != null) {
            AtomicInteger atomicInteger = j.f3435z;
            bVar2.b(p195p6.a.d(this.f3432d));
        }
        p095h3.c cVar = this.f3430a.f3438d;
        ?? bVar3 = new p115i8.b((He.d) cVar.f30783b, (io.reactivex.rxjava3.subjects.f) cVar.c, this.f3431b);
        this.c.element = bVar3;
        return bVar3;
    }
}
