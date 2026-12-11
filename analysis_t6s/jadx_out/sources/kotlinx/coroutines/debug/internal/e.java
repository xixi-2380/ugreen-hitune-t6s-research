package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends kotlin.collections.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35140b = AtomicIntegerFieldUpdater.newUpdater(e.class, "_size$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReferenceQueue f35141a;
    private volatile /* synthetic */ Object core$volatile = new b(this, 16);

    public e(boolean z10) {
        this.f35141a = z10 ? new ReferenceQueue() : null;
    }

    @Override // kotlin.collections.k
    public final Set a() {
        return new d(this, new Function2() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$entries$1
            @Override // kotlin.jvm.functions.Function2
            public final Map.Entry<Object, Object> invoke(Object obj, Object obj2) {
                return new c(obj, obj2);
            }
        });
    }

    @Override // kotlin.collections.k
    public final Set b() {
        return new d(this, new Function2() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$keys$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return obj;
            }
        });
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Iterator it = ((d) b()).iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // kotlin.collections.k
    public final int d() {
        return f35140b.get(this);
    }

    public final synchronized Object f(Object obj, Object obj2) {
        Object objA;
        b bVarB = (b) c.get(this);
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b.f35130g;
            objA = bVarB.a(obj, obj2, null);
            if (objA == f.f35142a) {
                bVarB = bVarB.b();
                c.set(this, bVarB);
            }
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        b bVar = (b) c.get(this);
        bVar.getClass();
        int iHashCode = (obj.hashCode() * (-1640531527)) >>> bVar.f35132b;
        while (true) {
            k kVar = (k) bVar.f35133d.get(iHashCode);
            if (kVar == null) {
                return null;
            }
            Object obj2 = kVar.get();
            if (obj.equals(obj2)) {
                Object obj3 = bVar.f35134e.get(iHashCode);
                return obj3 instanceof l ? ((l) obj3).f35147a : obj3;
            }
            if (obj2 == null) {
                bVar.c(iHashCode);
            }
            if (iHashCode == 0) {
                iHashCode = bVar.f35131a;
            }
            iHashCode--;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        b bVar = (b) c.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b.f35130g;
        Object objA = bVar.a(obj, obj2, null);
        if (objA == f.f35142a) {
            objA = f(obj, obj2);
        }
        if (objA == null) {
            f35140b.incrementAndGet(this);
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        b bVar = (b) c.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b.f35130g;
        Object objA = bVar.a(obj, null, null);
        if (objA == f.f35142a) {
            objA = f(obj, null);
        }
        if (objA != null) {
            f35140b.decrementAndGet(this);
        }
        return objA;
    }
}
