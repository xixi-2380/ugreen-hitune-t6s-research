package kotlinx.coroutines.debug.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DebugProbesImpl$startWeakRefCleanerThread$1 extends Lambda implements p051dc.a {
    public static final DebugProbesImpl$startWeakRefCleanerThread$1 INSTANCE = new DebugProbesImpl$startWeakRefCleanerThread$1();

    public DebugProbesImpl$startWeakRefCleanerThread$1() {
        super(0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m726invoke() {
        e eVar = j.f35145b;
        ReferenceQueue referenceQueue = eVar.f35141a;
        if (referenceQueue == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true");
        }
        while (true) {
            try {
                Reference referenceRemove = referenceQueue.remove();
                kotlin.jvm.internal.h.e(referenceRemove, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                k kVar = (k) referenceRemove;
                b bVar = (b) e.c.get(eVar);
                bVar.getClass();
                int i3 = (kVar.f35146a * (-1640531527)) >>> bVar.f35132b;
                while (true) {
                    k kVar2 = (k) bVar.f35133d.get(i3);
                    if (kVar2 == null) {
                        break;
                    }
                    if (kVar2 == kVar) {
                        bVar.c(i3);
                        break;
                    } else {
                        if (i3 == 0) {
                            i3 = bVar.f35131a;
                        }
                        i3--;
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m726invoke();
        return kotlin.m.f33901a;
    }
}
