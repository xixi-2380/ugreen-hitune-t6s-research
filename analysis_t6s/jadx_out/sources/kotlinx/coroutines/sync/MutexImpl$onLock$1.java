package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class MutexImpl$onLock$1 extends FunctionReferenceImpl implements o {
    public static final MutexImpl$onLock$1 INSTANCE = new MutexImpl$onLock$1();

    public MutexImpl$onLock$1() {
        super(3, d.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public final void invoke(d dVar, kotlinx.coroutines.selects.f fVar, Object obj) {
        int andDecrement;
        if (obj != null) {
            dVar.getClass();
            while (Math.max(g.f35401g.get(dVar), 0) == 0) {
                Object obj2 = d.f35395h.get(dVar);
                if (obj2 != e.f35396a) {
                    if (obj2 != obj) {
                        break;
                    }
                    fVar.c(e.f35397b);
                    return;
                }
            }
        } else {
            dVar.getClass();
        }
        kotlin.jvm.internal.h.e(fVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
        c cVar = new c(dVar, (kotlinx.coroutines.selects.g) fVar, obj);
        do {
            dVar.getClass();
            do {
                andDecrement = g.f35401g.getAndDecrement(dVar);
            } while (andDecrement > dVar.f35402a);
            if (andDecrement > 0) {
                cVar.c(m.f33901a);
                return;
            }
        } while (!dVar.a(cVar));
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((d) obj, (kotlinx.coroutines.selects.f) obj2, obj3);
        return m.f33901a;
    }
}
