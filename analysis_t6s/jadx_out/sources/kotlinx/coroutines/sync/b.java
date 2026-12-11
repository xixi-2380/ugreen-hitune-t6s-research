package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.G0;
import kotlinx.coroutines.InterfaceC2121j;
import kotlinx.coroutines.internal.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements InterfaceC2121j, G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2122k f35391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f35392b;

    public b(d dVar, C2122k c2122k) {
        this.f35392b = dVar;
        this.f35391a = c2122k;
    }

    @Override // kotlinx.coroutines.G0
    public final void b(r rVar, int i3) {
        this.f35391a.b(rVar, i3);
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final com.ugreen.unisdk.h6magic.custom.ota.e e(Function1 function1, Object obj) {
        final d dVar = this.f35392b;
        Function1 function2 = new Function1() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                d dVar2 = dVar;
                b bVar = this;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f35395h;
                bVar.getClass();
                atomicReferenceFieldUpdater.set(dVar2, null);
                d dVar3 = dVar;
                this.getClass();
                dVar3.e(null);
            }
        };
        com.ugreen.unisdk.h6magic.custom.ota.e eVarE = this.f35391a.E(function2, (m) obj);
        if (eVarE != null) {
            d.f35395h.set(dVar, null);
        }
        return eVarE;
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return this.f35391a.f35324e;
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final boolean h(Throwable th) {
        return this.f35391a.h(th);
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final void p(Function1 function1, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f35395h;
        final d dVar = this.f35392b;
        atomicReferenceFieldUpdater.set(dVar, null);
        Function1 function2 = new Function1() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                d dVar2 = dVar;
                this.getClass();
                dVar2.e(null);
            }
        };
        this.f35391a.p(function2, (m) obj);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f35391a.resumeWith(obj);
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final void u(Object obj) {
        this.f35391a.u(obj);
    }
}
