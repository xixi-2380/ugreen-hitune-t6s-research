package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35278a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35279b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public d(r rVar) {
        this._prev$volatile = rVar;
    }

    public final void b() {
        f35279b.set(this, null);
    }

    public final d c() {
        Object obj = f35278a.get(this);
        if (obj == a.f35273b) {
            return null;
        }
        return (d) obj;
    }

    public abstract boolean d();

    public final void e() {
        d dVarC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35279b;
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            while (dVar != null && dVar.d()) {
                dVar = (d) atomicReferenceFieldUpdater.get(dVar);
            }
            d dVarC2 = c();
            kotlin.jvm.internal.h.d(dVarC2);
            while (dVarC2.d() && (dVarC = dVarC2.c()) != null) {
                dVarC2 = dVarC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(dVarC2);
                d dVar2 = ((d) obj) == null ? null : dVar;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(dVarC2, obj, dVar2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(dVarC2) != obj) {
                    }
                }
            }
            if (dVar != null) {
                f35278a.set(dVar, dVarC2);
            }
            if (!dVarC2.d() || dVarC2.c() == null) {
                if (dVar == null || !dVar.d()) {
                    return;
                }
            }
        }
    }
}
