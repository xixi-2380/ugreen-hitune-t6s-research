package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends g implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35395h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public d() {
        super(1);
        this.owner$volatile = e.f35396a;
        new o() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1
            {
                super(3);
            }

            @Override // p051dc.o
            public final Function1 invoke(kotlinx.coroutines.selects.f fVar, final Object obj, Object obj2) {
                final d dVar = this.this$0;
                return new Function1() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Throwable) obj3);
                        return m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        dVar.e(obj);
                    }
                };
            }
        };
    }

    public final Object c(Continuation continuation) {
        boolean zD = d();
        m mVar = m.f33901a;
        if (!zD) {
            C2122k c2122kT = D.t(J.c.J(continuation));
            try {
                b bVar = new b(this, c2122kT);
                while (true) {
                    int andDecrement = g.f35401g.getAndDecrement(this);
                    if (andDecrement <= this.f35402a) {
                        if (andDecrement > 0) {
                            bVar.p(this.f35403b, mVar);
                            break;
                        }
                        if (a(bVar)) {
                            break;
                        }
                    }
                }
                Object objQ = c2122kT.q();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objQ != coroutineSingletons) {
                    objQ = mVar;
                }
                if (objQ == coroutineSingletons) {
                    return objQ;
                }
            } catch (Throwable th) {
                c2122kT.A();
                throw th;
            }
        }
        return mVar;
    }

    public final boolean d() {
        int i3;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g.f35401g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = this.f35402a;
            if (i10 > i11) {
                do {
                    i3 = atomicIntegerFieldUpdater.get(this);
                    if (i3 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, i11));
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    f35395h.set(this, null);
                    return true;
                }
            }
        }
    }

    public final void e(Object obj) {
        while (Math.max(g.f35401g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35395h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = e.f35396a;
            if (obj2 != eVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, eVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Mutex@");
        sb2.append(D.r(this));
        sb2.append("[isLocked=");
        sb2.append(Math.max(g.f35401g.get(this), 0) == 0);
        sb2.append(",owner=");
        sb2.append(f35395h.get(this));
        sb2.append(']');
        return sb2.toString();
    }
}
